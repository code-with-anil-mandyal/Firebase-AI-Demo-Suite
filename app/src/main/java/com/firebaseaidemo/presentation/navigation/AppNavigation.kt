package com.firebaseaidemo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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
                }
            }
        }

        composable(ScreenRoutes.ExpenseCameraScreen.route){

            ExpenseCameraScreen(navController)

        }

        composable(ScreenRoutes.ExpenseResultScreen.route){
            ExpenseResultScreen(navController)
        }
    }
}