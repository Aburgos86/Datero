
package com.datero.app
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
@Composable
fun DateroApp() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "welcome") {
        composable("welcome") { /* TODO */ }
        composable("category") { /* TODO */ }
    }
}
