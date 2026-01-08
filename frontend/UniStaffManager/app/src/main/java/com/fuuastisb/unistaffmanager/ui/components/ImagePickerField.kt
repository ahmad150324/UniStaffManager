package com.fuuastisb.unistaffmanager.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun ImagePickerField(
    imageUri: Uri? = null,
    onImagePicked: (Uri) -> Unit = {},
    enabled: Boolean = true
) {
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        uri?.let { onImagePicked(it) }
    }

    Button(
        onClick = { if (enabled) launcher.launch("image/*") },
        enabled = enabled
    ) {
        Text(if (imageUri == null) "Select Profile Image" else "Change Image")
    }
}
