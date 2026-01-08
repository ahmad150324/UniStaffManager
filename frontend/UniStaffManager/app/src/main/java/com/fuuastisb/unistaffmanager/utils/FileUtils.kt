package com.fuuastisb.unistaffmanager.utils

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

fun uriToMultipart(
    context: Context,
    uri: Uri
): MultipartBody.Part {

    val inputStream = context.contentResolver.openInputStream(uri)
        ?: throw IllegalArgumentException("Unable to read image")

    val file = File(context.cacheDir, "profile_${System.currentTimeMillis()}.jpg")

    file.outputStream().use { output ->
        inputStream.copyTo(output)
    }

    val requestBody = file
        .asRequestBody("image/*".toMediaType())

    return MultipartBody.Part.createFormData(
        name = "profileImage",
        filename = file.name,
        body = requestBody
    )
}
