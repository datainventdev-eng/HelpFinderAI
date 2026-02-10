package com.helpfinder.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.helpfinder.app.navigation.AppNavGraph
import com.helpfinder.app.ui.theme.HelpFinderTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HelpFinderTheme {
                AppNavGraph()
            }
        }
    }
}
