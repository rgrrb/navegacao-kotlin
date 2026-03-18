package com.example.navegacaofluxodetelas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navegacaofluxodetelas.screens.LoginScreen
import com.example.navegacaofluxodetelas.screens.MenuScreen
import com.example.navegacaofluxodetelas.screens.PedidosScreen
import com.example.navegacaofluxodetelas.screens.PerfilScreen
import com.example.navegacaofluxodetelas.ui.theme.NavegacaoFluxoDeTelasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavegacaoFluxoDeTelasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()


                    NavHost(
                        navController = navController,
                        startDestination = "login",
                        exitTransition = {
                            slideOutOfContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(
                                    durationMillis = 800
                                )
                            )
                        },
                        enterTransition = {
                            slideIntoContainer(
                                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                                animationSpec = tween(
                                    800
                                )
                            )
                        }) {
                        composable(route = "login",
                            exitTransition = {
                                slideOutOfContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(500)
                                ) + fadeOut(animationSpec = tween(1000))
                            }) { LoginScreen(navController = navController) }

                        composable(route = "menu",
                            enterTransition = {
                                slideIntoContainer(
                                    towards = AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(
                                        800
                                    )
                                )  } ) { MenuScreen(navController = navController) }

                        composable(
                            route = "perfil/{nome}/{idade}",
                            arguments = listOf(navArgument(name = "nome") {
                                type = NavType.StringType
                            }, navArgument("idade") {
                                type = NavType.IntType
                            })) {
                            val nome = it.arguments?.getString("nome")
                            val idade = it.arguments?.getInt("idade")


                            PerfilScreen(
                                navController = navController, nome = nome!!, idade = idade!!
                            )
                        }

                        composable(
                            route = "pedidos?numeroPedido={numeroPedido}", arguments = listOf(
                                navArgument(name = "numeroPedido") {
                                    defaultValue = "Sem pedidos"
                                })
                        ) {
                            val numeroPedido = it.arguments?.getString("numeroPedido")
                            PedidosScreen(
                                navController = navController, numeroPedido = numeroPedido!!
                            )
                        }
                    }

                }
            }
        }
    }
}