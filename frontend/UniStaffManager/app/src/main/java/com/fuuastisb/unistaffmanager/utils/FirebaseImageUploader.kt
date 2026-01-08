package com.fuuastisb.unistaffmanager.utils

import android.net.Uri
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await

object FirebaseImageUploader {

    private val storage = FirebaseStorage.getInstance()

    suspend fun uploadEmployeeImage(
        employeeId: String,
        imageUri: Uri
    ): String {
        val storageRef = storage.reference
            .child("employee_profiles/$employeeId.jpg")

        // Upload file
        storageRef.putFile(imageUri).await()

        // Get download URL
        return storageRef.downloadUrl.await().toString()
    }
}
