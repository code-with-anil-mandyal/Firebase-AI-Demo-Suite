package com.firebaseaidemo.features.doc_scanner

import android.app.Activity
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.firebaseaidemo.core.camera.CameraScreen
import com.firebaseaidemo.core.permission.CameraPermission
import com.firebaseaidemo.presentation.navigation.ScreenRoutes
import com.google.mlkit.vision.documentscanner.GmsDocumentScanningResult

@Composable
fun DocCameraScreen(
    navController: NavController
) {

    val context = LocalContext.current
    val activity = context as ComponentActivity

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) {
        result ->
        if(result.resultCode == Activity.RESULT_OK){
            val resultData = GmsDocumentScanningResult
                .fromActivityResultIntent(
                    result.data
                )

            val imageUri = resultData?.pages?.first()?.imageUri

            navController.currentBackStackEntry
                ?.savedStateHandle
                ?.set("doc_uri", imageUri)

            navController.navigate(
                ScreenRoutes.DocResultScreen
                    .createRoute(imageUri.toString())
            ){
                popUpTo(ScreenRoutes.DocCameraScreen.route){
                    inclusive = true
                }
            }
        }
    }

    CameraPermission {
        LaunchedEffect(Unit) {
            startDocumentScanner(activity, launcher)
        }

    }


}