package com.example

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.ui.ResidentVolumeScreen
import com.example.ui.theme.AppThemeMode
import com.example.ui.theme.MyApplicationTheme
import com.example.widget.ResidentVolumeWidgetProvider

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val prefs = getSharedPreferences(ResidentVolumeWidgetProvider.PREFS_NAME, Context.MODE_PRIVATE)
        val initialThemeKey = prefs.getString(ResidentVolumeWidgetProvider.KEY_THEME, AppThemeMode.MONOCHROME.id)
        val initialTheme = AppThemeMode.entries.find { it.id == initialThemeKey } ?: AppThemeMode.MONOCHROME

        setContent {
            var currentTheme by remember { mutableStateOf(initialTheme) }

            MyApplicationTheme(themeMode = currentTheme) {
                ResidentVolumeScreen(
                    currentTheme = currentTheme,
                    onThemeSelected = { newTheme ->
                        currentTheme = newTheme
                        prefs.edit().putString(ResidentVolumeWidgetProvider.KEY_THEME, newTheme.id).apply()
                        ResidentVolumeWidgetProvider.refreshAllWidgets(this@MainActivity)
                    }
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        ResidentVolumeWidgetProvider.refreshAllWidgets(this)
    }
}
