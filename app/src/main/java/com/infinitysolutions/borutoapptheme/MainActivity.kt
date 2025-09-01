package com.infinitysolutions.borutoapptheme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.infinitysolutions.borutoapptheme.navigation.SetupNavGraph
import com.infinitysolutions.borutoapptheme.ui.theme.BorutoAppThemeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private lateinit var navController: NavHostController
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BorutoAppThemeTheme {
                    navController = rememberNavController()
                    SetupNavGraph(navController = navController )
            }
        }
    }
}