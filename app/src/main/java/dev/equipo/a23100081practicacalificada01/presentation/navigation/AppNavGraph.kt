package dev.equipo.a23100081practicacalificada01.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.equipo.a23100081practicacalificada01.presentation.auth.LoginScreen
import dev.equipo.a23100081practicacalificada01.presentation.auth.RegisterScreen

import dev.equipo.a23100081practicacalificada01.presentation.home.HomeScreen
import dev.equipo.a23100081practicacalificada01.presentation.permissions.GalleryPermissionScreen

@Composable
fun AppNavGraph (){
    val navController = rememberNavController()
    NavHost(navController=navController, startDestination="register")

    {
        composable ("register"){RegisterScreen(navController)}
        composable ("login"){ LoginScreen(navController)  }

        composable ("home"){
            DrawerScaffold(navController){
                HomeScreen()
            }
        }
        composable ("premissions"){
            DrawerScaffold(navController) {
                GalleryPermissionScreen()
            }
        }
        composable("favorites") {
            DrawerScaffold(navController) {
                Text("Proximamente")
            }
        }
    }
}