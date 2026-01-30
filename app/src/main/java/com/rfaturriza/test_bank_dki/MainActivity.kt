package com.rfaturriza.test_bank_dki

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.rfaturriza.test_bank_dki.presentation.navigation.NavGraph
import com.rfaturriza.test_bank_dki.ui.theme.TestbankdkiTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestbankdkiTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}