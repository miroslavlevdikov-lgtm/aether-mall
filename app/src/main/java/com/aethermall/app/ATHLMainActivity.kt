package com.aethermall.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import com.aethermall.app.ui.composable.approot.AppRoot
import com.aethermall.app.ui.theme.DeepIndigo
import com.aethermall.app.ui.theme.ATHLAppGRDSHTheme

class ATHLMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(DeepIndigo.toArgb()))
        setContent {
            ATHLAppGRDSHTheme {
                AppRoot()
            }
        }
    }
}