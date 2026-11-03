package wonky.product.materialyoucatalog.ui.screen.selection

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import wonky.product.materialyoucatalog.ui.components.selection.MYSwitch
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun SwitchScreen() {
    var basicChecked by remember { mutableStateOf(false) }
    var iconChecked by remember { mutableStateOf(true) }

    MaterialContents {
        Overview("Switches let people choose between two states, usually on or off.")
        MaterialElementScreen(
            title = "Switches",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column {\n                    Row(\n                        modifier = Modifier.fillMaxWidth(),\n                        verticalAlignment = Alignment.CenterVertically\n                    ) {\n                        Text(\"Basic switch\", modifier = Modifier.weight(1f))\n                        androidx.compose.material3.Switch(\n                            checked = basicChecked,\n                            onCheckedChange = { basicChecked = it }\n                        )\n                    }\n                    Row(\n                        modifier = Modifier.fillMaxWidth(),\n                        verticalAlignment = Alignment.CenterVertically\n                    ) {\n                        Text(\"Switch with thumb icon\", modifier = Modifier.weight(1f))\n                        MYSwitch(\n                            enabled = true,\n                            checked = iconChecked,\n                            onCheckedChange = { iconChecked = it }\n                        ) {\n                            Icon(\n                                imageVector = if (iconChecked) Icons.Filled.Check else Icons.Filled.Close,\n                                contentDescription = null,\n                                modifier = Modifier.size(16.dp)\n                            )\n                        }\n                    }\n                }\n            }") },
            componentContent = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Basic switch", modifier = Modifier.weight(1f))
                        androidx.compose.material3.Switch(
                            checked = basicChecked,
                            onCheckedChange = { basicChecked = it }
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Switch with thumb icon", modifier = Modifier.weight(1f))
                        MYSwitch(
                            enabled = true,
                            checked = iconChecked,
                            onCheckedChange = { iconChecked = it }
                        ) {
                            Icon(
                                imageVector = if (iconChecked) Icons.Filled.Check else Icons.Filled.Close,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            },
            controlContent = {
                Text("Basic: ${if (basicChecked) "On" else "Off"}; icon switch: ${if (iconChecked) "On" else "Off"}")
            }
        )
    }
}
