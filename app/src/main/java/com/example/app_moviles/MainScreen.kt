package com.example.app_moviles

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app_moviles.ui.theme.AppmovilesTheme
import com.example.app_moviles.ui.theme.Typography

@Composable
fun Main(text: String, modifier: Modifier, devices: List<Device>){
    Column(modifier) {
        Text(text = text, modifier = Modifier.fillMaxWidth(), style = Typography.displayMedium, textAlign = TextAlign.Center)

        LazyColumn {
            items(count = devices.size) { index ->
                DeviceView(device = devices[index])
            }
        }
        }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    AppmovilesTheme {
        Main(text= "Comprar", modifier = Modifier.padding(top = 24.dp), devices = listOf(
            Device(1, "Samsung", Specs("Black", "128GB")),
            Device(2, "Xiaomi", Specs("Blue", "64GB")),
            Device(3, "Apple", Specs("White", "256GB"))
            )
        )
    }
}