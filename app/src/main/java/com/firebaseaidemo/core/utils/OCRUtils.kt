package com.firebaseaidemo.core.utils

import android.graphics.Bitmap
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions

fun detectText(
    bitmap: Bitmap,
    onResult: (String) -> Unit
) {

    val image = InputImage.fromBitmap(bitmap, 0)

    val recognizer =
        TextRecognition.getClient(
            TextRecognizerOptions.DEFAULT_OPTIONS
        )

    recognizer.process(image)
        .addOnSuccessListener {

            val text = it.text

            onResult(text)
        }
        .addOnFailureListener {
            it.printStackTrace()
        }
}