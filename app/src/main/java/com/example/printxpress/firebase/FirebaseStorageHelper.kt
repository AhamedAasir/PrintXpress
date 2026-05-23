package com.example.printxpress.firebase

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

class FirebaseStorageHelper(
    private val storage: FirebaseStorage = FirebaseStorage.getInstance()
) {
    suspend fun uploadArtwork(userId: String, orderId: String, fileUri: Uri): String {
        val ref = storage.reference.child("artwork/$userId/$orderId/${fileUri.lastPathSegment}")
        ref.putFile(fileUri).await()
        return ref.downloadUrl.await().toString()
    }
}
