package com.example.a23_rpmy

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.a23_rpmy.ex.FirstExercise
import com.example.a23_rpmy.ex.SecondExercise

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(
        navController = navController,
        startDestination = SealedScreens.Main.route,
        modifier = modifier
    ){
        composable (route = SealedScreens.Main.route){
            MainScreen(navController = navController)
        }
        composable (route = SealedScreens.FirstExercise.route){
            FirstExercise(navController = navController)
        }
        composable (route = SealedScreens.SecondExercise.route){
            SecondExercise(navController = navController)
        }
    }
}