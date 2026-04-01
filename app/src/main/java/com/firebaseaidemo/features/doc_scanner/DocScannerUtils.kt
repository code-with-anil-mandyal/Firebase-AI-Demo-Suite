package com.firebaseaidemo.features.doc_scanner

import androidx.activity.ComponentActivity
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.ActivityResultRegistry
import androidx.activity.result.IntentSenderRequest
import com.google.mlkit.vision.documentscanner.GmsDocumentScanner
import com.google.mlkit.vision.documentscanner.GmsDocumentScannerOptions
import com.google.mlkit.vision.documentscanner.GmsDocumentScanning

fun startDocumentScanner(
    activity: ComponentActivity,
    launcher: ActivityResultLauncher<IntentSenderRequest>
){
    val option = GmsDocumentScannerOptions.Builder()
        .setScannerMode(GmsDocumentScannerOptions.SCANNER_MODE_FULL)
        .setResultFormats(
            GmsDocumentScannerOptions.RESULT_FORMAT_JPEG
        )
        .build()

    val scanner = GmsDocumentScanning.getClient(option)

    scanner.getStartScanIntent(activity)
        .addOnSuccessListener { intent ->
            launcher.launch(
                IntentSenderRequest.Builder(intent)
                    .build()
            )
         }
}