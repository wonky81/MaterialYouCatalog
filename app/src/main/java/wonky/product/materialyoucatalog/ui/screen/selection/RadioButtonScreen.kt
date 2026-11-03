package wonky.product.materialyoucatalog.ui.screen.selection

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun RadioButtonScreen() {
    val options = listOf("Option one", "Option two", "Option three")
    var selectedOption by remember { mutableStateOf(options.first()) }

    MaterialContents {
        Overview("Radio buttons let people select one option from a mutually exclusive set.")
        MaterialElementScreen(
            title = "Radio button group",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column(Modifier.selectableGroup()) {\n                    options.forEach { option ->\n                        Row(\n                            modifier = Modifier\n                                .fillMaxWidth()\n                                .selectable(\n                                    selected = selectedOption == option,\n                                    onClick = { selectedOption = option },\n                                    role = Role.RadioButton\n                                ),\n                            verticalAlignment = Alignment.CenterVertically\n                        ) {\n                            RadioButton(selected = selectedOption == option, onClick = null)\n                            Text(option)\n                        }\n                    }\n                }\n            }") },
            componentContent = {
                Column(Modifier.selectableGroup()) {
                    options.forEach { option ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = selectedOption == option,
                                    onClick = { selectedOption = option },
                                    role = Role.RadioButton
                                ),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(selected = selectedOption == option, onClick = null)
                            Text(option)
                        }
                    }
                }
            },
            controlContent = { Text("Selected: $selectedOption") }
        )
    }
}
