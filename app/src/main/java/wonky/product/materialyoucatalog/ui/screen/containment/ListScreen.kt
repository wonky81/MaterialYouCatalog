package wonky.product.materialyoucatalog.ui.screen.containment

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun ListScreen() {
    MaterialContents {
        Overview("Lists organize related information and actions in a vertical sequence.")
        MaterialElementScreen(
            title = "List item layouts",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column {\n                    ListItem(headlineContent = { Text(\"One-line item\") })\n                    ListItem(\n                        headlineContent = { Text(\"Two-line item\") },\n                        supportingContent = { Text(\"Supporting text\") }\n                    )\n                    ListItem(\n                        headlineContent = { Text(\"Three-line item\") },\n                        supportingContent = { Text(\"Supporting text on the second line\") },\n                        overlineContent = {\n                            Text(\"OVERLINE\", style = MaterialTheme.typography.labelSmall)\n                        }\n                    )\n                }\n            }") },
            componentContent = {
                Column {
                    ListItem(headlineContent = { Text("One-line item") })
                    ListItem(
                        headlineContent = { Text("Two-line item") },
                        supportingContent = { Text("Supporting text") }
                    )
                    ListItem(
                        headlineContent = { Text("Three-line item") },
                        supportingContent = { Text("Supporting text on the second line") },
                        overlineContent = {
                            Text("OVERLINE", style = MaterialTheme.typography.labelSmall)
                        }
                    )
                }
            }
        )
    }
}
