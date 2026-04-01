package com.firebaseaidemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.firebaseaidemo.features.doc_scanner.DocCameraScreen
import com.firebaseaidemo.features.doc_scanner.DocResultScreen
import com.firebaseaidemo.features.expense.ui.ExpenseCameraScreen
import com.firebaseaidemo.features.expense.ui.ExpenseResultScreen
import com.firebaseaidemo.presentation.home.HomeScreen

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = ScreenRoutes.HomeScreen.route,
        modifier = modifier
    ){
        composable(ScreenRoutes.HomeScreen.route){
            HomeScreen{
                when(it){
                    1 -> navController.navigate(ScreenRoutes.ExpenseCameraScreen.route)
                    2 -> navController.navigate(ScreenRoutes.DocCameraScreen.route)
                }
            }
        }

        composable(ScreenRoutes.ExpenseCameraScreen.route){
            ExpenseCameraScreen(navController)
        }

        composable(ScreenRoutes.ExpenseResultScreen.route){
            ExpenseResultScreen(navController)
        }

        composable(ScreenRoutes.DocCameraScreen.route){
            DocCameraScreen(navController)
        }

        composable(
            ScreenRoutes.DocResultScreen.route,
            arguments = listOf(
                navArgument("uri"){
                    type = NavType.StringType
                    nullable = true
                }
            )
        ){
            DocResultScreen(navController)
        }
    }
}