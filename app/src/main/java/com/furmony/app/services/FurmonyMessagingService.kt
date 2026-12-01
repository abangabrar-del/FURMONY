package com.furmony.app.services

import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/** FCM integration hook. Add a notification channel and user-visible notification policy before launch. */
class FurmonyMessagingService : FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // Upload the token to the signed-in user's protected Firestore profile when configured.
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        // Message handling is intentionally a no-op until notification UX and payload policy are defined.
    }
}
