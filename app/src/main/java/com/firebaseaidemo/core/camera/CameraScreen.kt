package com.firebaseaidemo.core.camera

import android.graphics.Bitmap
import androidx.camera.core.ImageCapture
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.navigation.NavController
import com.firebaseaidemo.core.utils.captureImage
import com.firebaseaidemo.core.utils.detectText
import com.firebaseaidemo.core.utils.startCamera

@Composable
fun CameraScreen(
    onImageCaptured: (Bitmap) -> Unit
) {

    CameraPreview (
        onImageCaptured = onImageCaptured
    )
}

@Composable
fun CameraPreview(
    onImageCaptured: (Bitmap) -> Unit
) {

    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val previewView = remember {
        PreviewView(context)
    }

    var imageCapture: ImageCapture? by remember {
        mutableStateOf(null)
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        AndroidView(
            factory = { previewView },
            modifier = Modifier.fillMaxSize()
        )

        Button(
            onClick = {
                captureImage(
                    context,
                    imageCapture,
                    onImageCaptured
                )
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(20.dp)
        ) {
            Text("Capture")
        }
    }

    LaunchedEffect(Unit) {
        imageCapture = startCamera(
            context,
            lifecycleOwner,
            previewView
        )
    }
}