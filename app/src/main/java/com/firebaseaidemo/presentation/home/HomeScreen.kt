package com.firebaseaidemo.presentation.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.firebaseaidemo.R
import com.firebaseaidemo.presentation.components.CommonHeader

@Composable
fun HomeScreen(onClick: (Int) -> Unit) {
    Column(modifier = Modifier.fillMaxSize()) {
        CommonHeader(
            title = stringResource(R.string.home)
        )
        HomeItem(
            title = "Expense Scanner",
            onClick = {
                onClick(1)
            }
        )

        HomeItem(
            title = "Doc Scanner",
            onClick = {
                onClick(2)
            }
        )

        HomeItem(
            title = "Smart Text Scanner",
            onClick = {
                onClick(3)
            }
        )
        HomeItem(
            title = "Barcode Scanner",
            onClick = {
                onClick(4)
            }
        )
        HomeItem(
            title = "Face Detection",
            onClick = {
                onClick(5)
            }
        )
        HomeItem(
            title = "ID Card Scanner",
            onClick = {
                onClick(6)
            }
        )
    }
}

@Composable
fun HomeItem(title : String, onClick: () -> Unit){
    Column(
        modifier = Modifier.fillMaxWidth().height(60.dp).clickable{
                onClick()
        }
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = Color.Blue,
                modifier = Modifier.weight(1.5f)
            )

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                tint = Color.Blue,
                modifier = Modifier.weight(0.5f)
            )
        }

        HorizontalDivider(
            thickness = 0.5.dp,
            color = Color.LightGray
        )
    }
}