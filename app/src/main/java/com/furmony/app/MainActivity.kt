package com.furmony.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.furmony.app.data.AuthRepository
import com.furmony.app.ui.AuthScreen
import com.furmony.app.ui.FurmonyApp
import com.furmony.app.ui.theme.FurmonyTheme
import com.google.firebase.auth.FirebaseAuth

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val auth = FirebaseAuth.getInstance()
        val repository = AuthRepository(auth)
        setContent {
            var currentUser by remember { mutableStateOf(auth.currentUser) }
            DisposableEffect(auth) {
                val listener = FirebaseAuth.AuthStateListener { currentUser = it.currentUser }
                auth.addAuthStateListener(listener)
                onDispose { auth.removeAuthStateListener(listener) }
            }
            FurmonyTheme {
                if (currentUser == null) {
                    AuthScreen(
                        repository = repository,
                        onSignedIn = { currentUser = auth.currentUser },
                        activity = this
                    )
                } else {
                    FurmonyApp(user = currentUser!!, onSignOut = { repository.signOut() })
                }
            }
        }
    }
}
