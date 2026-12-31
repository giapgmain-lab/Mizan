package com.example.auth

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

private const val AUTH_TAG = "MultiAuthHelper"

sealed interface AuthResult {
    data object Success : AuthResult
    data class Error(val message: String) : AuthResult
}

fun isValidEmail(email: String): Boolean {
    val trimmed = email.trim()
    return trimmed.isNotEmpty() &&
        trimmed.length <= 254 &&
        android.util.Patterns.EMAIL_ADDRESS.matcher(trimmed).matches()
}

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

fun describeAuthError(e: Exception): String {
    if (e is FirebaseAuthWeakPasswordException) {
        return "Choose a stronger password (at least 6 characters)."
    }
    if (e is FirebaseAuthUserCollisionException) {
        return "An account already exists with this email. Try signing in instead."
    }
    if (e is FirebaseTooManyRequestsException) {
        return "Too many attempts. Please wait a moment and try again."
    }
    if (e is FirebaseAuthInvalidCredentialsException) {
        return when (e.errorCode) {
            "ERROR_INVALID_EMAIL" -> "Please enter a valid email address."
            else -> "Incorrect email or password."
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
        else -> e.localizedMessage.orEmpty().ifBlank { "Sign in failed. Please try again." }
    }
}
