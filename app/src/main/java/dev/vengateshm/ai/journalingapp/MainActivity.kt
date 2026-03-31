package dev.vengateshm.ai.journalingapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.vengateshm.ai.journalingapp.data.JournalDatabase
import dev.vengateshm.ai.journalingapp.data.JournalRepositoryImpl
import dev.vengateshm.ai.journalingapp.ui.ComposerScreen
import dev.vengateshm.ai.journalingapp.ui.HomeScreen
import dev.vengateshm.ai.journalingapp.ui.JournalViewModel
import dev.vengateshm.ai.journalingapp.ui.theme.JournalingAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val database = JournalDatabase.getDatabase(applicationContext)
            val repository = JournalRepositoryImpl(database.journalDao())
            val viewModel: JournalViewModel = viewModel(
                factory = JournalViewModel.Factory(repository)
            )

            JournalingAppTheme {
                JournalNavHost(viewModel = viewModel)
            }
        }
    }
}

@Composable
fun JournalNavHost(viewModel: JournalViewModel) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("home") {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToComposer = { navController.navigate("composer") }
            )
        }
        composable("composer") {
            ComposerScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
