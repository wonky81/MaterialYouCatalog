package wonky.product.materialyoucatalog.ui.screen.selection

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerScreen() {
    val pickerState = rememberTimePickerState()
    val inputState = rememberTimePickerState()
    var showPickerDialog by remember { mutableStateOf(false) }
    var showInputDialog by remember { mutableStateOf(false) }

    MaterialContents {
        Overview("Time pickers let people select a time using a clock face or text input.")
        MaterialElementScreen(
            title = "Time picker and time input",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column {\n                    Text(\"TimePicker: \${formatTime(pickerState.hour, pickerState.minute)}\")\n                    Text(\"TimeInput: \${formatTime(inputState.hour, inputState.minute)}\")\n                }\n            }") },
            componentContent = {
                Column {
                    Text("TimePicker: ${formatTime(pickerState.hour, pickerState.minute)}")
                    Text("TimeInput: ${formatTime(inputState.hour, inputState.minute)}")
                }
            },
            controlContent = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Button(onClick = { showPickerDialog = true }) {
                        Text("Show TimePicker")
                    }
                    Button(
                        onClick = { showInputDialog = true },
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Text("Show TimeInput")
                    }
                }
            }
        )
    }

    if (showPickerDialog) {
        AlertDialog(
            onDismissRequest = { showPickerDialog = false },
            title = { Text("Select time") },
            text = { TimePicker(state = pickerState) },
            confirmButton = {
                TextButton(onClick = { showPickerDialog = false }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showPickerDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showInputDialog) {
        AlertDialog(
            onDismissRequest = { showInputDialog = false },
            title = { Text("Enter time") },
            text = { TimeInput(state = inputState) },
            confirmButton = {
                TextButton(onClick = { showInputDialog = false }) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { showInputDialog = false }) { Text("Cancel") }
            }
        )
    }
}

private fun formatTime(hour: Int, minute: Int): String =
    String.format(Locale.getDefault(), "%02d:%02d", hour, minute)
