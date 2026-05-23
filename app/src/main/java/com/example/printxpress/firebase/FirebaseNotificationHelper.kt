package com.example.printxpress.firebase

import com.google.firebase.messaging.FirebaseMessaging
import kotlinx.coroutines.tasks.await

class FirebaseNotificationHelper {
    suspend fun subscribeToPromotions() {
        FirebaseMessaging.getInstance().subscribeToTopic("promotions").await()
    }

    suspend fun fetchDeviceToken(): String = FirebaseMessaging.getInstance().token.await()
}
