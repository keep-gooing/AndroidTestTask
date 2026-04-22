package com.youarelaunched.challenge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import com.youarelaunched.challenge.ui.screen.vendors.VendorsScreen
import com.youarelaunched.challenge.ui.screen.vendors.VendorsVM
import com.youarelaunched.challenge.ui.screen.vendors.VendorsVMFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val app = application as App
        setContent {
            MaterialTheme {
                Surface {
                    val vm: VendorsVM = viewModel(
                        factory = VendorsVMFactory(app.vendorsRepository)
                    )
                    VendorsScreen(viewModel = vm)
                }
            }
        }
    }
}
