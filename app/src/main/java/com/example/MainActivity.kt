package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ui.screens.LanguageDetailScreen
import com.example.ui.screens.LanguageListScreen
import com.example.ui.theme.MyApplicationTheme
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.CodeLearnViewModel
import com.example.ui.CodeLearnViewModelFactory
import com.example.ui.screens.ChallengeScreen

import com.example.ui.screens.PlaygroundScreen

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        CodeLearnApp()
      }
    }
  }
}

@Composable
fun CodeLearnApp() {
    val context = LocalContext.current
    val app = context.applicationContext as CodeLearnApplication
    val viewModel: CodeLearnViewModel = viewModel(
        factory = CodeLearnViewModelFactory(app.progressRepository)
    )
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            LanguageListScreen(
                viewModel = viewModel,
                onNavigateToDetail = { languageId ->
                    navController.navigate("detail/$languageId")
                }
            )
        }
        composable("detail/{languageId}") { backStackEntry ->
            val languageId = backStackEntry.arguments?.getString("languageId")
            if (languageId != null) {
                LanguageDetailScreen(
                    languageId = languageId,
                    viewModel = viewModel,
                    onNavigateToChallenge = { challengeId ->
                        navController.navigate("challenge/$challengeId")
                    },
                    onNavigateToPlayground = { langId ->
                        navController.navigate("playground/$langId")
                    },
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
        composable("playground/{languageId}") { backStackEntry ->
            val languageId = backStackEntry.arguments?.getString("languageId")
            if (languageId != null) {
                PlaygroundScreen(
                    languageId = languageId,
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
        composable("challenge/{challengeId}") { backStackEntry ->
            val challengeId = backStackEntry.arguments?.getString("challengeId")
            if (challengeId != null) {
                ChallengeScreen(
                    challengeId = challengeId,
                    viewModel = viewModel,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}
