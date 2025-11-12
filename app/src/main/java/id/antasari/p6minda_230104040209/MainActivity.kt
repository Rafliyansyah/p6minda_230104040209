package id.antasari.p6minda_230104040209

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.antasari.p6minda_230104040209.ui.EditEntryScreen
import id.antasari.p6minda_230104040209.ui.HomeScreen
import id.antasari.p6minda_230104040209.ui.NoteDetailScreen
import id.antasari.p6minda_230104040209.MindaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MindaTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = "home"
                    ) {
                        // HOME LIST
                        composable("home") {
                            HomeScreen(
                                onOpenEntry = { id ->
                                    navController.navigate("detail/$id")
                                }
                            )
                        }

                        // DETAIL
                        composable(
                            route = "detail/{entryId}",
                            arguments = listOf(
                                navArgument("entryId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val entryId = backStackEntry.arguments?.getInt("entryId") ?: -1
                            NoteDetailScreen(
                                entryId = entryId,
                                onBack = {
                                    navController.popBackStack()
                                },
                                onDelete = {
                                    // Setelah delete, kembali ke home
                                    navController.popBackStack()
                                },
                                onEdit = { id ->
                                    navController.navigate("edit/$id")
                                }
                            )
                        }

                        // EDIT
                        composable(
                            route = "edit/{entryId}",
                            arguments = listOf(
                                navArgument("entryId") { type = NavType.IntType }
                            )
                        ) { backStackEntry ->
                            val id = backStackEntry.arguments?.getInt("entryId") ?: -1
                            EditEntryScreen(
                                entryId = id,
                                onBack = {
                                    navController.popBackStack()
                                },
                                onSaved = { savedId ->
                                    // Tutup edit, lalu buka ulang detail supaya data baru terlihat
                                    navController.popBackStack()
                                    navController.navigate("detail/$savedId") {
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
