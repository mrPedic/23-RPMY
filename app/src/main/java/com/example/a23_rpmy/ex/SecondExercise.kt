package com.example.a23_rpmy.ex

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun SecondExercise(navController: NavController){
    Row(
        modifier = Modifier.fillMaxSize().padding(vertical = 100.dp)
    ) {
        Button(
            modifier = Modifier.fillMaxWidth(0.33f),
            onClick = {}
        ) { }

        Button(
            modifier = Modifier.fillMaxWidth(0.5f).padding(vertical = 145.dp),
            onClick = {}
        ) { }

        Button(
            modifier = Modifier.fillMaxWidth(1f),
            onClick = {}
        ) { }
    }
}

@Composable
@Preview(showBackground = true)
fun SecondExercisePreview(){
    SecondExercise(navController = rememberNavController())
}