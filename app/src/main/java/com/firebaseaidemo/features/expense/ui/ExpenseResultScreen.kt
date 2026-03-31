package com.firebaseaidemo.features.expense.ui

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.asImageBitmap
import androidx.navigation.NavController
import com.firebaseaidemo.features.expense.parser.ExpenseParser

@Composable
fun ExpenseResultScreen(
    navController: NavController
) {

    val bitmap =
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<Bitmap>("bitmap")

    val text =
        navController.previousBackStackEntry
            ?.savedStateHandle
            ?.get<String>("text")

    val expense = ExpenseParser.parse(text ?: "")

    Column {

        bitmap?.let {
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = null
            )
        }

        Text("Store: ${expense.store}")
        Text("Amount: ${expense.amount}")
        Text("Date: ${expense.date}")
        Text("Category: ${expense.category}")
    }
}