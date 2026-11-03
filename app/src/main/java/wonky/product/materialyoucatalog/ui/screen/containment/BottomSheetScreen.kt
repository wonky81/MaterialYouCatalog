package wonky.product.materialyoucatalog.ui.screen.containment

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheetScreen() {
    var showSheet by remember { mutableStateOf(false) }

    MaterialContents {
        Overview("Bottom sheets show supplementary content anchored to the bottom edge of the screen.")
        MaterialElementScreen(
            title = "Modal bottom sheet",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = { Text(\"Open the sheet to see its content.\") }") },
            componentContent = { Text("Open the sheet to see its content.") },
            controlContent = {
                Button(onClick = { showSheet = true }) {
                    Text("Show bottom sheet")
                }
            }
        )
    }

    if (showSheet) {
        ModalBottomSheet(onDismissRequest = { showSheet = false }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text("Modal bottom sheet", style = MaterialTheme.typography.titleLarge)
                Text("This content is displayed in a Material 3 bottom sheet.")
                Button(
                    onClick = { showSheet = false },
                    modifier = Modifier.padding(vertical = 16.dp)
                ) {
                    Text("Close")
                }
            }
        }
    }
}
