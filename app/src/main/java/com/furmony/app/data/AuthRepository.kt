package com.furmony.app.data

import android.app.Activity
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.OAuthProvider
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

class AuthRepository(private val auth: FirebaseAuth) {
    suspend fun signInOrRegisterWithEmail(email: String, password: String, register: Boolean): AuthResult {
        return if (register) auth.createUserWithEmailAndPassword(email.trim(), password).await()
        else auth.signInWithEmailAndPassword(email.trim(), password).await()
    }

    suspend fun signInWithGoogleIdToken(idToken: String): AuthResult {
        val credential: AuthCredential = GoogleAuthProvider.getCredential(idToken, null)
        return auth.signInWithCredential(credential).await()
    }

    suspend fun signInWithApple(activity: Activity): AuthResult {
        val provider = OAuthProvider.newBuilder("apple.com").apply {
            scopes = listOf("email", "name")
        }
        return auth.startActivityForSignInWithProvider(activity, provider.build()).await()
    }

    fun signOut() = auth.signOut()
}
