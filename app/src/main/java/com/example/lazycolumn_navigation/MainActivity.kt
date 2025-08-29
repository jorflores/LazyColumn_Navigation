package com.example.lazycolumn_navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lazycolumn_navigation.model.getPokemons
import com.example.lazycolumn_navigation.navigation.ScreenNames
import com.example.lazycolumn_navigation.screens.DetailScreen
import com.example.lazycolumn_navigation.screens.HomeScreen
import com.example.lazycolumn_navigation.ui.theme.LazyColumn_NavigationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LazyColumn_NavigationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainNavigation(modifier: Modifier = Modifier) {
    val nav = rememberNavController()
    val pokemons = getPokemons()

    NavHost(
        navController = nav,
        startDestination = ScreenNames.Home.route,
        modifier = modifier
    ) {
        composable(ScreenNames.Home.route) {
            HomeScreen(
                pokemons = pokemons,
                onItemClick = { p -> nav.navigate(ScreenNames.Details.createRoute(p.id)) }
            )
        }

        composable(ScreenNames.Details.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id")
            val pokemon = pokemons.firstOrNull { it.id == id }
            DetailScreen(pokemon = pokemon)
        }
    }
}
