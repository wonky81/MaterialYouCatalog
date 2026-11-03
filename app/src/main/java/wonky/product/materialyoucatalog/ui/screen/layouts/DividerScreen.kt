package wonky.product.materialyoucatalog.ui.screen.layouts

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun DividerScreen() {
    MaterialContents {
        Overview("Dividers organize content into distinct groups.")
        MaterialElementScreen(
            title = "Horizontal and vertical dividers",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = {\n                Column {\n                    Text(\"Content above\")\n                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))\n                    Text(\"Content below\")\n                    Row(\n                        verticalAlignment = Alignment.CenterVertically,\n                        modifier = Modifier.padding(top = 20.dp)\n                    ) {\n                        Text(\"Leading content\")\n                        VerticalDivider(\n                            modifier = Modifier\n                                .height(40.dp)\n                                .padding(horizontal = 16.dp)\n                        )\n                        Text(\"Trailing content\")\n                    }\n                }\n            }") },
            componentContent = {
                Column {
                    Text("Content above")
                    HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
                    Text("Content below")
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(top = 20.dp)
                    ) {
                        Text("Leading content")
                        VerticalDivider(
                            modifier = Modifier
                                .height(40.dp)
                                .padding(horizontal = 16.dp)
                        )
                        Text("Trailing content")
                    }
                }
            }
        )
    }
}
