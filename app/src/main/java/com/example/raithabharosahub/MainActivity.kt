
package com.example.raithabharosahub

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.raithabharosahub.ui.DashboardScreen
import com.example.raithabharosahub.viewmodel.FarmViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val farmViewModel: FarmViewModel = viewModel()

            DashboardScreen(farmViewModel)
        }
    }
}