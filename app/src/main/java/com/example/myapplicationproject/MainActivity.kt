package com.example.myapplicationproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplicationproject.data.GameDatabase
import com.example.myapplicationproject.data.GameRepository
import com.example.myapplicationproject.ui.AddEditGameScreen
import com.example.myapplicationproject.ui.GameListScreen
import com.example.myapplicationproject.ui.GameViewModel
import com.example.myapplicationproject.ui.GameViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = GameDatabase.getDatabase(this)
        val repository = GameRepository(database.gameDao())
        val factory = GameViewModelFactory(repository)

        setContent {
            MyApplicationTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    GameApp(factory)
                }
            }
        }
    }
}

@Composable
fun GameApp(factory: GameViewModelFactory) {
    val navController = rememberNavController()
    val viewModel: GameViewModel = viewModel(factory = factory)

    NavHost(navController = navController, startDestination = "game_list") {
        composable("game_list") {
            GameListScreen(
                viewModel = viewModel,
                onAddGame = { navController.navigate("add_edit_game") },
                onEditGame = { id -> navController.navigate("add_edit_game?gameId=$id") }
            )
        }
        composable(
            route = "add_edit_game?gameId={gameId}",
            arguments = listOf(
                navArgument("gameId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) { backStackEntry ->
            val gameId = backStackEntry.arguments?.getString("gameId")?.toIntOrNull()
            AddEditGameScreen(
                viewModel = viewModel,
                gameId = gameId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun MyApplicationTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = MaterialTheme.colorScheme,
        content = content
    )
}
