package com.firebaseaidemo.presentation.navigation

sealed class ScreenRoutes(val route: String){
    object HomeScreen : ScreenRoutes("home_screen")
    object ExpenseCameraScreen : ScreenRoutes("expense_camera_screen")
    object ExpenseResultScreen : ScreenRoutes("expense_result_screen")
    object DocCameraScreen : ScreenRoutes("doc_camera_screen")
    object DocResultScreen : ScreenRoutes("doc_result_screen?uri={uri}"){
        fun createRoute(uri : String) = "doc_result_screen?uri=$uri"
    }
}