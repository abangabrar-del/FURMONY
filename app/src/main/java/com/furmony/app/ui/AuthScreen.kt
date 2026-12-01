package com.furmony.app.ui

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import com.furmony.app.R
import com.furmony.app.data.AuthRepository
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import kotlinx.coroutines.launch

@Composable
fun AuthScreen(repository: AuthRepository, onSignedIn: () -> Unit, activity: Activity) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var register by remember { mutableStateOf(false) }
    var busy by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    fun launchAuth(block: suspend () -> Unit) {
        scope.launch {
            busy = true
            message = ""
            try {
                block()
                onSignedIn()
            } catch (error: Exception) {
                message = error.localizedMessage ?: "Sign-in failed. Check your connection and Firebase setup."
            } finally { busy = false }
        }
    }

    Column(Modifier.fillMaxSize().padding(horizontal = 28.dp), verticalArrangement = Arrangement.Center) {
        Text("FURMONY", style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.primary)
        Text("COMMUNITY · CONNECT · CREATE", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
        Spacer(Modifier.height(8.dp))
        Text("Welcome to your community", style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(28.dp))
        OutlinedTextField(email, { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(password, { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() || password.length < 6) {
                    message = "Enter a valid email and a password of at least 6 characters."
                } else launchAuth { repository.signInOrRegisterWithEmail(email, password, register) }
            }, modifier = Modifier.fillMaxWidth(), enabled = !busy
        ) { Text(if (register) "Create account" else "Sign in with email") }
        TextButton(onClick = { register = !register; message = "" }, modifier = Modifier.fillMaxWidth()) {
            Text(if (register) "Already registered? Sign in" else "New here? Create an account")
        }
        OutlinedButton(onClick = {
            launchAuth {
                val option = GetGoogleIdOption.Builder()
                    .setServerClientId(context.getString(R.string.google_web_client_id))
                    .setFilterByAuthorizedAccounts(false)
                    .build()
                val request = GetCredentialRequest.Builder().addCredentialOption(option).build()
                val result = credentialManager.getCredential(context, request)
                val credential = result.credential
                if (credential is CustomCredential && credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                    val token = GoogleIdTokenCredential.createFrom(credential.data).idToken
                    repository.signInWithGoogleIdToken(token)
                } else error("Google credential was not recognized.")
            }
        }, modifier = Modifier.fillMaxWidth(), enabled = !busy) { Text("Continue with Google") }
        Spacer(Modifier.height(8.dp))
        OutlinedButton(onClick = { launchAuth { repository.signInWithApple(activity) } }, modifier = Modifier.fillMaxWidth(), enabled = !busy) {
            Text("Continue with Apple")
        }
        if (busy) { Spacer(Modifier.height(16.dp)); CircularProgressIndicator() }
        if (message.isNotBlank()) { Spacer(Modifier.height(12.dp)); Text(message, color = MaterialTheme.colorScheme.secondary) }
    }
}
