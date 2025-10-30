package com.tecsup.smartshopmobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.tecsup.smartshopmobile.ui.theme.SmartShopMobileTheme
import com.tecsup.smartshopmobile.ui.view.MainScreen
import com.tecsup.smartshopmobile.ui.viewmodel.CarritoViewModel

class MainActivity : ComponentActivity() {

    // ✅ ViewModel global compartido
    private val carritoViewModel: CarritoViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartShopMobileTheme {
                // ✅ Le pasas el ViewModel a MainScreen
                MainScreen(carritoViewModel = carritoViewModel)
            }
        }
    }
}
