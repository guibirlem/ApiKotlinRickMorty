package br.com.ulbra.apipersonagens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import br.com.ulbra.apipersonagens.ui.navigation.AppNavHost
import br.com.ulbra.apipersonagens.ui.theme.ApipersonagensTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ApipersonagensTheme {
                AppNavHost()
            }
        }
    }
}
