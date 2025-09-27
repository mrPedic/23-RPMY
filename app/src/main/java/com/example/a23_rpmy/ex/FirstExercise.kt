package com.example.a23_rpmy.ex

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
fun FirstExercise(navController: NavController){
    val context = LocalContext.current
    var email by remember{ mutableStateOf("") }
    var theme by remember{ mutableStateOf("") }
    var message by remember{ mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 10.dp, start = 15.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Кому: ", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(
                value = email,
                onValueChange = {email = it},
                label ={ Text(text = "Введите email адрес") }
            )
        }

        OutlinedTextField(
            value = theme,
            onValueChange = {theme = it},
            label ={ Text(text = "Тема") }
        )

        OutlinedTextField(
            value = message,
            onValueChange = {message = it},
            label ={ Text(text = "Сообщение") }
        )

        Row(
            modifier = Modifier.fillMaxWidth().padding(end = 15.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    navController.popBackStack()
                    Toast.makeText(context, "приложение сделал номер 3", Toast.LENGTH_LONG)
                }
            ) { Text(text = "отправить") }
        }
    }
}

@Composable
@Preview(showBackground = true)
fun FirstExercisePreview(){
    FirstExercise(navController = rememberNavController())
}