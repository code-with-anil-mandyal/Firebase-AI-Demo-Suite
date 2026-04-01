package com.firebaseaidemo.features.doc_scanner

import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.firebaseaidemo.R
import com.firebaseaidemo.presentation.components.CommonHeader

@Composable
fun DocResultScreen(
    navController: NavController
) {

    val uri =
        navController.currentBackStackEntry
            ?.arguments
            ?.getString("uri")

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        CommonHeader(
            title = "Document Scanner"
        )

        Spacer(modifier = Modifier.height(12.dp))

        uri?.let {

            AsyncImage(
                model = it,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = {
                    navController.popBackStack()
                }
            ) {
                Text(stringResource(R.string.rescan))
            }

//            Button(
//                onClick = {
//                    // Save or Share later
//                }
//            ) {
//                Text(stringResource(R.string.save))
//            }
        }
    }
}