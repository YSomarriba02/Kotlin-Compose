package com.example.app_moviles


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app_moviles.ui.theme.AppmovilesTheme

@Composable
fun DeviceView(device: Device){
    Row (modifier = Modifier.padding(top = 8.dp ), verticalAlignment = Alignment.CenterVertically){
        Icon(imageVector = Icons.Default.Phone, contentDescription = null)
        Column(verticalArrangement = Arrangement.Center) {
            Text(text = device.name, style = MaterialTheme.typography.headlineLarge)
            if(device.data !== null){
                Text(text = device.data.color ?: "-", style = MaterialTheme.typography.bodyMedium)
                Text(text = device.data.capacity ?: "", style = MaterialTheme.typography.bodyMedium)
            }
            HorizontalDivider()
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DeviceViewPreview(){
    AppmovilesTheme {
        Column {
            DeviceView(device = Device(1, "Samsung", Specs("Black", "128GB")))
            DeviceView(device = Device(1, "Samsung", Specs("Black", "128GB")))
            DeviceView(device = Device(1, "Samsung", data = null))
        }

    }
}