package wonky.product.materialyoucatalog.ui.screen.selection

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.state.ToggleableState
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun CheckboxScreen() {
    var checked by remember { mutableStateOf(false) }
    var triState by remember { mutableStateOf(ToggleableState.Indeterminate) }

    MaterialContents {
        Overview("Checkboxes let people select one or more items from a set.")
        MaterialElementScreen(
            title = "Checkbox and TriStateCheckbox",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column {\n                    Row(\n                        modifier = Modifier.fillMaxWidth(),\n                        verticalAlignment = Alignment.CenterVertically\n                    ) {\n                        Checkbox(checked = checked, onCheckedChange = { checked = it })\n                        Text(if (checked) \"Checked\" else \"Unchecked\")\n                    }\n                    Row(\n                        modifier = Modifier.fillMaxWidth(),\n                        verticalAlignment = Alignment.CenterVertically\n                    ) {\n                        TriStateCheckbox(\n                            state = triState,\n                            onClick = {\n                                triState = when (triState) {\n                                    ToggleableState.Off -> ToggleableState.Indeterminate\n                                    ToggleableState.Indeterminate -> ToggleableState.On\n                                    ToggleableState.On -> ToggleableState.Off\n                                }\n                            }\n                        )\n                        Text(\"Tri-state: \${triState.name}\", style = MaterialTheme.typography.bodyLarge)\n                    }\n                }\n            }") },
            componentContent = {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(checked = checked, onCheckedChange = { checked = it })
                        Text(if (checked) "Checked" else "Unchecked")
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TriStateCheckbox(
                            state = triState,
                            onClick = {
                                triState = when (triState) {
                                    ToggleableState.Off -> ToggleableState.Indeterminate
                                    ToggleableState.Indeterminate -> ToggleableState.On
                                    ToggleableState.On -> ToggleableState.Off
                                }
                            }
                        )
                        Text("Tri-state: ${triState.name}", style = MaterialTheme.typography.bodyLarge)
                    }
                }
            }
        )
    }
}
