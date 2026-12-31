package com.example.auth

import android.app.Activity
import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.PhoneAuthCredential
import com.google.firebase.auth.PhoneAuthOptions
import com.google.firebase.auth.PhoneAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

private const val AUTH_TAG = "MultiAuthHelper"

sealed interface AuthResult {
    data object Success : AuthResult
    data class Error(val message: String) : AuthResult
}

sealed interface PhoneStartCallback {
    data object AutoVerified : PhoneStartCallback
    data class CodeSent(
        val verificationId: String,
        val resendToken: PhoneAuthProvider.ForceResendingToken
    ) : PhoneStartCallback
    data class Failed(val message: String) : PhoneStartCallback
}

fun isValidEmail(email: String): Boolean {
    val trimmed = email.trim()
    return trimmed.isNotEmpty() &&
        trimmed.length <= 254 &&
        android.util.Patterns.EMAIL_ADDRESS.matcher(trimmed).matches()
}

fun isValidE164Phone(phone: String): Boolean {
    val compact = phone.trim().replace(" ", "").replace("-", "")
    return Regex("^\\+[1-9]\\d{7,14}$").matches(compact)
}

fun normalizePhone(phone: String): String =
    phone.trim().replace(" ", "").replace("-", "")

suspend fun signInWithEmail(email: String, password: String): AuthResult {
    val cleanEmail = email.trim()
    if (!isValidEmail(cleanEmail)) return AuthResult.Error("Please enter a valid email address.")
    if (password.length < 6) return AuthResult.Error("Password must be at least 6 characters.")
    return try {
        Firebase.auth.signInWithEmailAndPassword(cleanEmail, password).await()
        AuthResult.Success
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.w(AUTH_TAG, "Email sign-in failed: ${e.javaClass.simpleName}")
        AuthResult.Error(describeAuthError(e))
    }
}

suspend fun createAccountWithEmail(
    name: String,
    email: String,
    password: String
): AuthResult {
    val cleanEmail = email.trim()
    val cleanName = name.trim().take(80)
    if (!isValidEmail(cleanEmail)) return AuthResult.Error("Please enter a valid email address.")
    if (password.length < 6) return AuthResult.Error("Password must be at least 6 characters.")
    return try {
        val result = Firebase.auth.createUserWithEmailAndPassword(cleanEmail, password).await()
        if (cleanName.isNotEmpty()) {
            try {
                result.user?.updateProfile(
                    userProfileChangeRequest { displayName = cleanName }
                )?.await()
            } catch (e: CancellationException) {
                throw e
            } catch (_: Exception) {
                // Non-fatal; fallback display name is derived from email.
            }
        }
        AuthResult.Success
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.w(AUTH_TAG, "Email account creation failed: ${e.javaClass.simpleName}")
        AuthResult.Error(describeAuthError(e))
    }
}

suspend fun sendPasswordReset(email: String): AuthResult {
    val cleanEmail = email.trim()
    if (!isValidEmail(cleanEmail)) return AuthResult.Error("Enter your email address first.")
    return try {
        Firebase.auth.sendPasswordResetEmail(cleanEmail).await()
        AuthResult.Success
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.w(AUTH_TAG, "Password reset failed: ${e.javaClass.simpleName}")
        AuthResult.Error(describeAuthError(e))
    }
}

fun startPhoneVerification(
    activity: Activity,
    rawPhone: String,
    resendToken: PhoneAuthProvider.ForceResendingToken? = null,
    onResult: (PhoneStartCallback) -> Unit
) {
    val phone = normalizePhone(rawPhone)
    if (!isValidE164Phone(phone)) {
        onResult(PhoneStartCallback.Failed("Use international format, e.g. +15551234567."))
        return
    }
    val callbacks = object : PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
        override fun onVerificationCompleted(credential: PhoneAuthCredential) {
            Firebase.auth.signInWithCredential(credential)
                .addOnSuccessListener { onResult(PhoneStartCallback.AutoVerified) }
                .addOnFailureListener { e ->
                    Log.w(AUTH_TAG, "Auto phone verification failed: ${e.javaClass.simpleName}")
                    onResult(PhoneStartCallback.Failed(describeAuthError(e)))
                }
        }

        override fun onVerificationFailed(e: com.google.firebase.FirebaseException) {
            Log.w(AUTH_TAG, "Phone verification failed: ${e.javaClass.simpleName}")
            onResult(PhoneStartCallback.Failed(describeAuthError(e)))
        }

        override fun onCodeSent(
            verificationId: String,
            token: PhoneAuthProvider.ForceResendingToken
        ) {
            onResult(PhoneStartCallback.CodeSent(verificationId, token))
        }
    }

    val builder = PhoneAuthOptions.newBuilder(Firebase.auth)
        .setPhoneNumber(phone)
        .setTimeout(60L, TimeUnit.SECONDS)
        .setActivity(activity)
        .setCallbacks(callbacks)
    if (resendToken != null) {
        builder.setForceResendingToken(resendToken)
    }
    PhoneAuthProvider.verifyPhoneNumber(builder.build())
}

suspend fun verifyPhoneCode(verificationId: String, code: String): AuthResult {
    val cleanCode = code.trim()
    if (cleanCode.length != 6 || !cleanCode.all { it.isDigit() }) {
        return AuthResult.Error("Enter the 6-digit verification code.")
    }
    return try {
        val credential = PhoneAuthProvider.getCredential(verificationId, cleanCode)
        Firebase.auth.signInWithCredential(credential).await()
        AuthResult.Success
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Log.w(AUTH_TAG, "Phone code verification failed: ${e.javaClass.simpleName}")
        AuthResult.Error(describeAuthError(e))
    }
}

fun describeAuthError(e: Exception): String {
    if (e is FirebaseAuthWeakPasswordException) {
        return "Choose a stronger password (at least 6 characters)."
    }
    if (e is FirebaseAuthUserCollisionException) {
        return "An account already exists with this email or phone. Try signing in instead."
    }
    if (e is FirebaseTooManyRequestsException) {
        return "Too many attempts. Please wait a moment and try again."
    }
    if (e is FirebaseAuthInvalidCredentialsException) {
        return when (e.errorCode) {
            "ERROR_INVALID_VERIFICATION_CODE" -> "That 6-digit code is incorrect. Please check and try again."
            "ERROR_INVALID_EMAIL" -> "Please enter a valid email address."
            "ERROR_INVALID_PHONE_NUMBER" -> "Use international format, e.g. +15551234567."
            else -> "Incorrect email, password, or verification code."
        }
    }
    val code = (e as? FirebaseAuthException)?.errorCode.orEmpty()
    return when (code) {
        "ERROR_OPERATION_NOT_ALLOWED" ->
            "This sign-in method isn't enabled yet in Firebase Console → Authentication → Sign-in method."
        "ERROR_USER_DISABLED" -> "This account has been disabled."
        "ERROR_USER_NOT_FOUND" -> "No account found. Switch to Create Account to get started."
        "ERROR_WRONG_PASSWORD" -> "Incorrect password. Try again or tap Forgot password."
        "ERROR_INVALID_CREDENTIAL" -> "Incorrect email or password."
        "ERROR_EMAIL_ALREADY_IN_USE" -> "An account already exists with this email. Try signing in instead."
        "ERROR_SESSION_EXPIRED" -> "Verification code expired. Please request a new code."
        else -> {
            val msg = e.localizedMessage.orEmpty()
            if (msg.contains("BILLING_NOT_ENABLED", ignoreCase = true)) {
                "Live SMS requires Firebase's Blaze plan or configured test phone numbers in Firebase Console."
            } else if (msg.contains("missing-client-identifier", ignoreCase = true) ||
                msg.contains("app-not-authorized", ignoreCase = true)
            ) {
                "Phone sign-in needs SHA-256 and Play Integrity configured for this app in Firebase Console."
            } else {
                msg.ifBlank { "Sign in failed. Please try again." }
            }
        }
    }
}
