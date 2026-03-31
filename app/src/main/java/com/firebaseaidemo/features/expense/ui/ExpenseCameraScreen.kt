package com.firebaseaidemo.features.expense.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import com.firebaseaidemo.core.camera.CameraScreen
import com.firebaseaidemo.core.permission.CameraPermission
import com.firebaseaidemo.core.utils.detectText
import com.firebaseaidemo.presentation.navigation.ScreenRoutes

@Composable
fun ExpenseCameraScreen(
    navController: NavController,
) {
    CameraPermission {
        CameraScreen { bitmap ->
            detectText(bitmap) { text ->
                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("bitmap", bitmap)

                navController.currentBackStackEntry
                    ?.savedStateHandle
                    ?.set("text", text)

                navController.navigate(ScreenRoutes.ExpenseResultScreen.route)
            }
        }
    }
}