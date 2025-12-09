package com.example.proy_api_star_wars.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.proy_api_star_wars.ui.screens.*

object Routes {
    const val HOME = "home"
    const val PEOPLE = "people"
    const val PERSON_DETAIL = "person_detail/{id}"
    const val FILMS = "films"
    const val FILM_DETAIL = "film_detail/{id}"
    const val PLANETS = "planets"
    const val STARSHIPS = "starships"
    const val VEHICLES = "vehicles"
}

@Composable
fun AppNavHost(modifier: Modifier = Modifier, navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.HOME, modifier = modifier) {
        composable(Routes.HOME) { HomeScreen(onNavigate = { route -> navController.navigate(route) }) }
        composable(Routes.PEOPLE) { PeopleScreen(onNavigateToDetail = { id -> navController.navigate("person_detail/$id") }) }
        composable("person_detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 1
            PersonDetailScreen(personId = id)
        }
        composable(Routes.FILMS) { FilmsScreen(onNavigateToDetail = { id -> navController.navigate("film_detail/$id") }) }
        composable("film_detail/{id}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 1
            FilmDetailScreen(filmId = id)
        }
        composable(Routes.PLANETS) { PlanetsScreen() }
        composable(Routes.STARSHIPS) { StarshipsScreen() }
        composable(Routes.VEHICLES) { VehiclesScreen() }
    }
}
