package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import coil.compose.AsyncImage
import com.example.R
import com.example.auth.AuthResult
import com.example.auth.PhoneStartCallback
import com.example.auth.attemptAutoSignIn
import com.example.auth.createAccountWithEmail
import com.example.auth.findActivity
import com.example.auth.onGoogleSignInClicked
import com.example.auth.sendPasswordReset
import com.example.auth.signInWithEmail
import com.example.auth.startPhoneVerification
import com.example.auth.verifyPhoneCode
import com.example.ui.components.BrandMarkBadge
import com.example.ui.components.QuietErrorBanner
import com.google.firebase.auth.PhoneAuthProvider
import kotlinx.coroutines.launch

private enum class AuthMethod(val label: String, val testTag: String) {
    GOOGLE("Google", "auth_tab_google"),
    EMAIL("Email", "auth_tab_email"),
    PHONE("Phone", "auth_tab_phone")
}

@Composable
fun AuthScreen(
    onAuthSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var selectedMethod by remember { mutableStateOf(AuthMethod.GOOGLE) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var statusMessage by remember { mutableStateOf<String?>(null) }

    // Email state
    var isCreateAccount by remember { mutableStateOf(false) }
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }

    // Phone state
    var phoneInput by remember { mutableStateOf("") }
    var smsCode by remember { mutableStateOf("") }
    var verificationId by remember { mutableStateOf<String?>(null) }
    var resendToken by remember { mutableStateOf<PhoneAuthProvider.ForceResendingToken?>(null) }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = onAuthSuccess,
            onUnauthenticated = {},
            scope = scope
        )
    }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_mizan_hero_1798658724384)
    } else null

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        MaterialTheme.colorScheme.background
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 520.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.padding(top = 6.dp)
            ) {
                BrandMarkBadge(size = 40.dp)
                Text(
                    text = "Elwazn",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(Modifier.height(18.dp))

            Surface(
                shape = RoundedCornerShape(26.dp),
                tonalElevation = 2.dp,
                shadowElevation = 2.dp,
                color = MaterialTheme.colorScheme.surfaceContainerLowest
            ) {
                AsyncImage(
                    model = R.drawable.img_mizan_hero_1798658724384,
                    contentDescription = "Calm morning horizon representing daily balance",
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 8f)
                        .clip(RoundedCornerShape(26.dp))
                )
            }

            Spacer(Modifier.height(22.dp))

            Text(
                text = "Your complete daily\nQuranic checklist.",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "Track all 5 mandatory prayers, Must-Do obligations, and Must-Avoid boundaries synced across Android & web.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(20.dp))

            // Sign-In Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AuthMethod.entries.forEach { method ->
                            FilterChip(
                                selected = selectedMethod == method,
                                onClick = {
                                    selectedMethod = method
                                    errorMessage = null
                                    statusMessage = null
                                },
                                label = {
                                    Text(
                                        text = method.label,
                                        modifier = Modifier.fillMaxWidth(),
                                        textAlign = TextAlign.Center,
                                        fontWeight = if (selectedMethod == method) FontWeight.SemiBold else FontWeight.Medium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag(method.testTag)
                            )
                        }
                    }

                    if (errorMessage != null) {
                        QuietErrorBanner(
                            message = errorMessage.orEmpty(),
                            onDismiss = { errorMessage = null }
                        )
                    }

                    if (statusMessage != null) {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.CheckCircle,
                                    contentDescription = "Success",
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(
                                    text = statusMessage.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }

                    AnimatedContent(
                        targetState = selectedMethod,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "auth_method_content"
                    ) { method ->
                        when (method) {
                            AuthMethod.GOOGLE -> {
                                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                    FeatureRow(
                                        icon = Icons.Outlined.Schedule,
                                        title = "5 Prayers & Must-Do Checklist",
                                        subtitle = "Daily obligations with modern-life context."
                                    )
                                    FeatureRow(
                                        icon = Icons.Outlined.FavoriteBorder,
                                        title = "Must-Avoids & Reset Plans",
                                        subtitle = "Honest boundary tracking and calm recovery."
                                    )
                                    FeatureRow(
                                        icon = Icons.Outlined.AutoAwesome,
                                        title = "Real-time Android & Web sync",
                                        subtitle = "One account keeps every check-in aligned."
                                    )

                                    Spacer(Modifier.height(4.dp))

                                    Button(
                                        onClick = {
                                            isLoading = true
                                            errorMessage = null
                                            statusMessage = null
                                            onGoogleSignInClicked(
                                                context = context,
                                                credentialManager = credentialManager,
                                                onAuthSuccess = {
                                                    isLoading = false
                                                    onAuthSuccess()
                                                },
                                                onAuthError = { msg ->
                                                    isLoading = false
                                                    errorMessage = msg
                                                },
                                                scope = scope,
                                                onAuthCancelled = {
                                                    isLoading = false
                                                }
                                            )
                                        },
                                        enabled = !isLoading,
                                        shape = RoundedCornerShape(16.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = MaterialTheme.colorScheme.primary,
                                            contentColor = MaterialTheme.colorScheme.onPrimary
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .testTag("google_sign_in_button")
                                    ) {
                                        if (isLoading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(20.dp),
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                strokeWidth = 2.5.dp
                                            )
                                            Spacer(Modifier.width(10.dp))
                                            Text("Connecting...")
                                        } else {
                                            Text(
                                                text = "Sign in with Google",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                    }
                                }
                            }

                            AuthMethod.EMAIL -> {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    if (isCreateAccount) {
                                        OutlinedTextField(
                                            value = fullName,
                                            onValueChange = { fullName = it },
                                            label = { Text("Display name (optional)") },
                                            singleLine = true,
                                            shape = RoundedCornerShape(14.dp),
                                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("email_name_input")
                                        )
                                    }

                                    OutlinedTextField(
                                        value = email,
                                        onValueChange = { email = it },
                                        label = { Text("Email address") },
                                        leadingIcon = {
                                            Icon(Icons.Outlined.Email, contentDescription = null)
                                        },
                                        singleLine = true,
                                        shape = RoundedCornerShape(14.dp),
                                        keyboardOptions = KeyboardOptions(
                                            keyboardType = KeyboardType.Email,
                                            imeAction = ImeAction.Next
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("email_address_input")
                                    )

                                    OutlinedTextField(
                                        value = password,
                                        onValueChange = { password = it },
                                        label = { Text("Password") },
                                        singleLine = true,
                                        shape = RoundedCornerShape(14.dp),
                                        visualTransformation = if (passwordVisible) {
                                            VisualTransformation.None
                                        } else {
                                            PasswordVisualTransformation()
                                        },
                                        trailingIcon = {
                                            IconButton(
                                                onClick = { passwordVisible = !passwordVisible },
                                                modifier = Modifier.testTag("toggle_password_visibility")
                                            ) {
                                                Icon(
                                                    imageVector = if (passwordVisible) {
                                                        Icons.Outlined.VisibilityOff
                                                    } else {
                                                        Icons.Outlined.Visibility
                                                    },
                                                    contentDescription = if (passwordVisible) "Hide password" else "Show password"
                                                )
                                            }
                                        },
                                        keyboardOptions = KeyboardOptions(
                                            keyboardType = KeyboardType.Password,
                                            imeAction = ImeAction.Done
                                        ),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("email_password_input")
                                    )

                                    Button(
                                        onClick = {
                                            isLoading = true
                                            errorMessage = null
                                            statusMessage = null
                                            scope.launch {
                                                val result = if (isCreateAccount) {
                                                    createAccountWithEmail(fullName, email, password)
                                                } else {
                                                    signInWithEmail(email, password)
                                                }
                                                isLoading = false
                                                when (result) {
                                                    is AuthResult.Success -> onAuthSuccess()
                                                    is AuthResult.Error -> errorMessage = result.message
                                                }
                                            }
                                        },
                                        enabled = !isLoading,
                                        shape = RoundedCornerShape(16.dp),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .testTag("email_submit_button")
                                    ) {
                                        if (isLoading) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(20.dp),
                                                color = MaterialTheme.colorScheme.onPrimary,
                                                strokeWidth = 2.5.dp
                                            )
                                            Spacer(Modifier.width(10.dp))
                                            Text("Please wait...")
                                        } else {
                                            Text(
                                                text = if (isCreateAccount) "Create Account" else "Sign In",
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        TextButton(
                                            onClick = {
                                                isCreateAccount = !isCreateAccount
                                                errorMessage = null
                                                statusMessage = null
                                            },
                                            modifier = Modifier.testTag("email_mode_toggle")
                                        ) {
                                            Text(if (isCreateAccount) "Have an account?" else "Create account")
                                        }

                                        if (!isCreateAccount) {
                                            TextButton(
                                                onClick = {
                                                    isLoading = true
                                                    errorMessage = null
                                                    statusMessage = null
                                                    scope.launch {
                                                        val res = sendPasswordReset(email)
                                                        isLoading = false
                                                        when (res) {
                                                            is AuthResult.Success -> {
                                                                statusMessage = "Password reset link sent to your email."
                                                            }
                                                            is AuthResult.Error -> {
                                                                errorMessage = res.message
                                                            }
                                                        }
                                                    }
                                                },
                                                enabled = !isLoading,
                                                modifier = Modifier.testTag("forgot_password_button")
                                            ) {
                                                Text("Forgot password?")
                                            }
                                        }
                                    }
                                }
                            }

                            AuthMethod.PHONE -> {
                                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    if (verificationId == null) {
                                        OutlinedTextField(
                                            value = phoneInput,
                                            onValueChange = { phoneInput = it },
                                            label = { Text("Mobile number (e.g. +15551234567)") },
                                            leadingIcon = {
                                                Icon(Icons.Outlined.Phone, contentDescription = null)
                                            },
                                            singleLine = true,
                                            shape = RoundedCornerShape(14.dp),
                                            keyboardOptions = KeyboardOptions(
                                                keyboardType = KeyboardType.Phone,
                                                imeAction = ImeAction.Done
                                            ),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("phone_number_input")
                                        )

                                        Text(
                                            text = "Include your country code (+1, +44, +880, etc.). We'll text a 6-digit code.",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )

                                        Button(
                                            onClick = {
                                                val activity = context.findActivity()
                                                if (activity == null) {
                                                    errorMessage = "Unable to start phone verification right now."
                                                    return@Button
                                                }
                                                isLoading = true
                                                errorMessage = null
                                                statusMessage = null
                                                startPhoneVerification(
                                                    activity = activity,
                                                    rawPhone = phoneInput,
                                                    resendToken = resendToken
                                                ) { cb ->
                                                    isLoading = false
                                                    when (cb) {
                                                        is PhoneStartCallback.AutoVerified -> onAuthSuccess()
                                                        is PhoneStartCallback.CodeSent -> {
                                                            verificationId = cb.verificationId
                                                            resendToken = cb.resendToken
                                                            statusMessage = "Verification code sent via SMS."
                                                        }
                                                        is PhoneStartCallback.Failed -> {
                                                            errorMessage = cb.message
                                                        }
                                                    }
                                                }
                                            },
                                            enabled = !isLoading,
                                            shape = RoundedCornerShape(16.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(52.dp)
                                                .testTag("send_phone_code_button")
                                        ) {
                                            if (isLoading) {
                                                CircularProgressIndicator(
                                                    modifier = Modifier.size(20.dp),
                                                    color = MaterialTheme.colorScheme.onPrimary,
                                                    strokeWidth = 2.5.dp
                                                )
                                                Spacer(Modifier.width(10.dp))
                                                Text("Sending code...")
                                            } else {
                                                Text(
                                                    text = "Send verification code",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }
                                    } else {
                                        OutlinedTextField(
                                            value = smsCode,
                                            onValueChange = { value ->
                                                if (value.length <= 6 && value.all { it.isDigit() }) {
                                                    smsCode = value
                                                }
                                            },
                                            label = { Text("6-digit SMS code") },
                                            singleLine = true,
                                            shape = RoundedCornerShape(14.dp),
                                            keyboardOptions = KeyboardOptions(
                                                keyboardType = KeyboardType.NumberPassword,
                                                imeAction = ImeAction.Done
                                            ),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .testTag("phone_code_input")
                                        )

                                        Button(
                                            onClick = {
                                                val vid = verificationId ?: return@Button
                                                isLoading = true
                                                errorMessage = null
                                                statusMessage = null
                                                scope.launch {
                                                    val res = verifyPhoneCode(vid, smsCode)
                                                    isLoading = false
                                                    when (res) {
                                                        is AuthResult.Success -> onAuthSuccess()
                                                        is AuthResult.Error -> errorMessage = res.message
                                                    }
                                                }
                                            },
                                            enabled = !isLoading,
                                            shape = RoundedCornerShape(16.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(52.dp)
                                                .testTag("verify_phone_code_button")
                                        ) {
                                            if (isLoading) {
                                                CircularProgressIndicator(
                                                    modifier = Modifier.size(20.dp),
                                                    color = MaterialTheme.colorScheme.onPrimary,
                                                    strokeWidth = 2.5.dp
                                                )
                                                Spacer(Modifier.width(10.dp))
                                                Text("Verifying...")
                                            } else {
                                                Text(
                                                    text = "Verify & Sign In",
                                                    style = MaterialTheme.typography.titleMedium,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                            }
                                        }

                                        OutlinedButton(
                                            onClick = {
                                                verificationId = null
                                                smsCode = ""
                                                errorMessage = null
                                                statusMessage = null
                                            },
                                            enabled = !isLoading,
                                            shape = RoundedCornerShape(14.dp),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(48.dp)
                                                .testTag("change_phone_number_button")
                                        ) {
                                            Text("Use a different number")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(14.dp))

            Text(
                text = "Sign in with the same account on Android and web to stay synced.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
        }
    }
}

@Composable
private fun FeatureRow(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(19.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
