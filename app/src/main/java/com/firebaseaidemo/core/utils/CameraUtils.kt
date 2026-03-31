package com.firebaseaidemo.core.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageFormat
import android.graphics.Rect
import android.graphics.YuvImage
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.lifecycle.LifecycleOwner
import java.io.ByteArrayOutputStream

fun startCamera(
    context: Context,
    lifecycleOwner: LifecycleOwner,
    previewView: PreviewView
): ImageCapture{

    val cameraProvideFuture = ProcessCameraProvider.getInstance(context)

    val imageCapture = ImageCapture.Builder().build()

    cameraProvideFuture.addListener({
        val cameraProvider = cameraProvideFuture.get()
        val preview = Preview.Builder().build().also {
            it.setSurfaceProvider(
                previewView.surfaceProvider
            )
        }

        val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

        cameraProvider.unbindAll()

        cameraProvider.bindToLifecycle(
            lifecycleOwner,
            cameraSelector,
            preview,
            imageCapture
        )
    }, ContextCompat.getMainExecutor(context))

    return imageCapture

}

fun captureImage(
    context: Context,
    imageCapture: ImageCapture?,
    onImageCaptured: (Bitmap) -> Unit
) {

    val executor = ContextCompat.getMainExecutor(context)

    imageCapture?.takePicture(
        executor,
        object : ImageCapture.OnImageCapturedCallback() {

            override fun onCaptureSuccess(image: ImageProxy) {

                val bitmap = image.toBitmap()

                onImageCaptured(bitmap)

                image.close()
            }

            override fun onError(exception: ImageCaptureException) {
                exception.printStackTrace()
            }
        }
    )
}

fun imageProxyToBitmap(
    image : ImageProxy
): Bitmap{
    val buffer = image.planes[0].buffer

    val bytes = ByteArray(buffer.remaining())

    buffer.get(bytes)

    return BitmapFactory.decodeByteArray(bytes,
        0, bytes.size)
}




fun ImageProxy.toBitmap(): Bitmap {

    val yBuffer = planes[0].buffer
    val uBuffer = planes[1].buffer
    val vBuffer = planes[2].buffer

    val ySize = yBuffer.remaining()
    val uSize = uBuffer.remaining()
    val vSize = vBuffer.remaining()

    val nv21 = ByteArray(ySize + uSize + vSize)

    yBuffer.get(nv21, 0, ySize)
    vBuffer.get(nv21, ySize, vSize)
    uBuffer.get(nv21, ySize + vSize, uSize)

    val yuvImage = YuvImage(
        nv21,
        ImageFormat.NV21,
        width,
        height,
        null
    )

    val out = ByteArrayOutputStream()

    yuvImage.compressToJpeg(
        Rect(0, 0, width, height),
        100,
        out
    )

    val imageBytes = out.toByteArray()

    return BitmapFactory.decodeByteArray(
        imageBytes,
        0,
        imageBytes.size
    )
}

