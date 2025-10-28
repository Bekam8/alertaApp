package com.example.seguridadapp

import android.R.id.home
import android.net.wifi.hotspot2.pps.HomeSp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.seguridadapp.ui.theme.SeguridadAppTheme
import com.example.seguridadapp.vistas.LoginScreen
import com.example.seguridadapp.vistas.RegisterScreen
import com.example.seguridadapp.vistas.HomeScreen
import com.example.seguridadapp.vistas.HistorialScreen


import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth



class MainActivity : ComponentActivity() {

    private lateinit var auth: FirebaseAuth;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //inicializacion de firebase
        auth = FirebaseAuth.getInstance()

        setContent {
            SeguridadAppTheme {
                val navController = rememberNavController()

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding( paddingValues = innerPadding)) {
                        NavHost(
                            navController = navController,
                            startDestination = "login"
                        ) {
                            composable( route = "login"){ LoginScreen(navController, auth) }
                            composable ( route = "register") { RegisterScreen(navController, auth) }
                            composable ( route = "home" ) {HomeScreen(navController)}
                            composable(route = "Historial") { HistorialScreen(navController) }
                            }
                        }
                    }
                }
            }
        }
    }

