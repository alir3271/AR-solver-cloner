package com.arsolver.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.arsolver.app.navigation.ArSolverApp
import com.arsolver.app.ui.theme.ArSolverTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ArSolverTheme {
                ArSolverApp()
            }
        }
    }
}
