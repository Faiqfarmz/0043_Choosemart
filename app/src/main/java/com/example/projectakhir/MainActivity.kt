
package com.example.projectakhir

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.projectakhir.ui.screens.LoginAdminScreen
import com.example.projectakhir.ui.screens.KatalogScreen
import com.example.projectakhir.ui.theme.ProjectAkhirTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ProjectAkhirTheme {

                var isAdminLogin by remember {
                    mutableStateOf(false)
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    if (isAdminLogin) {
                        KatalogScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                    } else {
                        LoginAdminScreen(
                            modifier = Modifier.padding(innerPadding),
                            onLoginSuccess = {
                                isAdminLogin = true
                            }
                        )
                    }
                }
            }
        }
    }
}
