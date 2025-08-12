package com.example.contactapp.ui.screen.nav

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.contactapp.ui.screen.AddContact
import com.example.contactapp.ui.screen.HomeScreen

@Composable
fun NavApp() {
    val navController = rememberNavController()

    NavHost(
        navController=navController,
        startDestination = Routes.Home
    ) {
        composable<Routes.Home> {
            HomeScreen(navController = navController)
        }
        composable<Routes.AddContact> {
            val data=it.toRoute<Routes.AddContact>()
            AddContact(navController = navController,
                name = data.name,
                phoneNumber = data.phoneNumber,
                email = data.email,
                id = data.id
            )
        }
    }

}