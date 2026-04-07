package com.example.smarttasknotes.practice

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun exampleViewModel(modifier: Modifier = Modifier) {
    val data = remember { mutableStateOf("Hello") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = data.value,
            fontSize = 30.sp
        )

        Button(
            onClick = {

            }
        ) {
            Text("변경")
        }
    }
}

@Preview
@Composable
private fun exampleViewModelPreview() {
    exampleViewModel()
}