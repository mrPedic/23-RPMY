package com.example.a23_rpmy

import android.media.MediaRouter

sealed class SealedScreens(
    val route: String
) {
object Main: SealedScreens(route = "main")
    object FirstExercise: SealedScreens(route = "first")
    object SecondExercise: SealedScreens(route = "second")
}