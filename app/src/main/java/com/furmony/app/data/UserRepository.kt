package com.furmony.app.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

/** User records are scoped to the authenticated Firebase UID. */
class UserRepository(private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()) {
    suspend fun saveDisplayName(uid: String, displayName: String) {
        require(uid.isNotBlank())
        firestore.collection("users").document(uid)
            .set(mapOf("displayName" to displayName.trim()), com.google.firebase.firestore.SetOptions.merge())
            .await()
    }

    suspend fun getProfile(uid: String): Map<String, Any>? =
        firestore.collection("users").document(uid).get().await().data
}
