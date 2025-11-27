package br.lucashcl.turismo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import br.lucashcl.turismo.core.services.AuthenticationService
import br.lucashcl.turismo.dependencies.androidActivity
import br.lucashcl.turismo.dependencies.modules
import br.lucashcl.turismo.ui.screens.auth.login.LoginScreen
import br.lucashcl.turismo.ui.screens.plan.PlanScreen
import cafe.adriel.voyager.navigator.Navigator
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.compose.koinInject
import org.koin.core.context.startKoin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startKoin {
            androidLogger()
            androidContext(this@MainActivity)
            androidActivity(this@MainActivity)
            modules(modules)
        }
        enableEdgeToEdge()
        setContent {
            val authManager = koinInject<AuthenticationService>()
            Navigator(
                if (authManager.isLoggedIn) PlanScreen() else LoginScreen()
//                PlanScreen()
            )
        }
    }
}