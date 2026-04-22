package com.example.opcoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.opcoes.ui.theme.OpcoesTheme


val HeaderTextStyle = TextStyle(
    fontSize = 28.sp,
    fontWeight = FontWeight.ExtraBold
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OpcoesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SettingsContainer(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SettingsContainer(modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {

        SettingsHeader()
        SettingsImage()
        SettingsCheckbox()
        SettingsSwitch()
        SettingsSlider()
        SettingsRadioButtons()
        SettingsAlertDialog()
    }
}

@Composable
fun SettingsHeader() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 14.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = stringResource(id = R.string.app_name), style = HeaderTextStyle)
        Spacer(modifier = Modifier.width(8.dp))
        Icon(imageVector = Icons.Default.Settings, contentDescription = stringResource(id = R.string.configuracoes_icone_descricao))
    }
}

@Composable
fun SettingsImage() {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(text = stringResource(id = R.string.settings_profile_image))
    }
}

@Composable
fun SettingsCheckbox() {
    var isChecked by remember { mutableStateOf(false) }
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = stringResource(id = R.string.settings_consent))
        Checkbox(checked = isChecked, onCheckedChange = { isChecked = it })
    }
}

@Composable
fun SettingsSwitch() {
    var isChecked by remember { mutableStateOf(false) }
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(text = stringResource(id = R.string.settings_mobile_data))
        Switch(checked = isChecked, onCheckedChange = { isChecked = it })
    }
}

@Composable
fun SettingsSlider() {
    var sliderValue by remember { mutableStateOf(0f) }
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Text(text = stringResource(id = R.string.settings_text_size))
        Slider(value = sliderValue, onValueChange = { sliderValue = it })
    }
}

@Composable
fun SettingsRadioButtons() {
    var selectedOption by remember { mutableStateOf("PayPal") }
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = stringResource(id = R.string.payment_method))
        listOf("PayPal", "Credit Card", "Bank Transfer").forEach { method ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = (selectedOption == method), onClick = { selectedOption = method })
                Text(text = method)
            }
        }
    }
}

@Composable
fun SettingsAlertDialog() {
    var showDialog by remember { mutableStateOf(false) }
    Button(onClick = { showDialog = true }) {
        Text(text = stringResource(id = R.string.sign_out))
    }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(text = stringResource(id = R.string.alert_title)) },
            text = { Text(text = stringResource(id = R.string.alert_message)) },
            confirmButton = { Button(onClick = { showDialog = false }) { Text(text = stringResource( R.string.ok)) } },
            dismissButton = { Button(onClick = { showDialog = false }) { Text(text = stringResource( R.string.cancel)) } }
        )
    }
}