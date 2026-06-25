package com.example.greentasty.core.common.util

import android.util.Base64
import android.net.Uri
import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File


suspend fun uriToBase64(context: Context, uri: Uri): String? {
    return withContext(Dispatchers.IO) {
        runCatching {
            context.contentResolver.openInputStream(uri)?.use { inputStream ->
                val bytes = inputStream.readBytes()
                Base64.encodeToString(bytes, Base64.NO_WRAP)
            }
        }.getOrNull()
    }
}

suspend fun base64ToUri(context: Context, base64String: String, fileName: String = "temp_file"): Uri? {
    return withContext(Dispatchers.IO) {
        runCatching {
            val bytes = Base64.decode(base64String, Base64.NO_WRAP)
            val tempFile = File(context.cacheDir, fileName)
            tempFile.writeBytes(bytes)
            Uri.fromFile(tempFile)
        }.getOrNull()
    }
}