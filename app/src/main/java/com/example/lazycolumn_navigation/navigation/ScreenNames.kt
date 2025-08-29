package com.example.lazycolumn_navigation.navigation

import android.net.Uri

sealed class ScreenNames(val route: String) {
    data object Home : ScreenNames("home")
    data object Details : ScreenNames("details/{id}") {
        fun createRoute(id: Int) = "details/$id"
    }
}