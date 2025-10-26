package mx.edu.utng.mdp.security01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen

import androidx.navigation.compose.rememberNavController
import mx.edu.utng.mdp.security01.navigation.NavigationGraph
import mx.edu.utng.mdp.security01.navigation.Screen
import mx.edu.utng.mdp.security01.ui.screens.LoginScreen
import mx.edu.utng.mdp.security01.ui.theme.Security01Theme
import mx.edu.utng.mdp.security01.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {

    // ViewModel compartido en toda la app
    private val authViewModel: AuthViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
// Instalamos el splash screen del sistema
        installSplashScreen()
        super.onCreate(savedInstanceState)
        /**
         * setContent {} es donde &quot;arranca&quot; Compose
         *
         * IMPORTANTE: Todo lo que esté dentro de setContent
         * será UI declarativa con Compose.
         */
        setContent {
            Security01Theme {
// Surface es el contenedor base
                Surface(
                    modifier = Modifier.fillMaxSize(),

                    color = MaterialTheme.colorScheme.background
                ) {
                    SecurityApp()
                }
            }
        }
    }
}

@Composable
fun SecurityApp() {
    val navController = rememberNavController()

    NavigationGraph(
        navController = navController,
        startDestination = Screen.Splash.route
    )
}