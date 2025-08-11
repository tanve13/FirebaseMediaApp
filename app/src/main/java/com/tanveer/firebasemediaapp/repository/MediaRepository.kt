package com.tanveer.firebasemediaapp.repository

import android.net.Uri
import com.google.firebase.Firebase
import com.google.firebase.firestore.firestore
import com.google.firebase.storage.storage
import com.tanveer.firebasemediaapp.data.model.MediaItem
import kotlinx.coroutines.tasks.await
import java.util.UUID

class MediaRepository {
    private val storage = Firebase.storage.reference
    private val firestore = Firebase.firestore.collection("media")

    suspend fun uploadMedia(uri: Uri, date: String, time: String): Boolean {
        val fileName = UUID.randomUUID().toString()
        val mediaRef = storage.child("media/$fileName")
        return try {
            mediaRef.putFile(uri).await()
            val downloadUrl = mediaRef.downloadUrl.await().toString()
            val mediaItem = MediaItem(
                id = fileName,
                imageUrl = downloadUrl,
                date = date,
                time = time
            )
            firestore.document(fileName).set(mediaItem).await()
            true
        }catch (e:Exception){
            false
        }
    }
}