package com.example.app_moviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

import androidx.compose.ui.graphics.Color

import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.app_moviles.ui.theme.AppmovilesTheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppmovilesTheme {
                var devices by remember { mutableStateOf(listOf<Device>()) }

                getDevices { result ->
                    devices = result
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main(
                        text = "Android",
                        modifier = Modifier.padding(innerPadding),
                        devices = devices
                        )


                }
            }
        }
    }

    private fun getDevices(onResult: (List<Device>) -> Unit){
        val retrofit = Retrofit.Builder()
            .baseUrl(Const.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
        val service = retrofit.create(DeviceService::class.java)

        lifecycleScope.launch {
            val result = service.getAllDevices()
            onResult(result)
        }
    }
}

