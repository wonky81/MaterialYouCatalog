package wonky.product.materialyoucatalog.ui.screen.communication

import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

@Composable
fun SnackbarScreen() {
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var actionResult by remember { mutableStateOf("No action selected yet.") }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { contentPadding ->
        MaterialContents {
            Column(modifier = Modifier.padding(contentPadding)) {
                Overview("Snackbars provide brief messages about app processes at the bottom of the screen.")
                MaterialElementScreen(
                    title = "Snackbar with action",
            hasSourceCode = true,
            sourceCodeContent = { DemoSourceCode("componentContent = { Text(actionResult) }") },
                    componentContent = { Text(actionResult) },
                    controlContent = {
                        Button(
                            onClick = {
                                coroutineScope.launch {
                                    val result = snackbarHostState.showSnackbar(
                                        message = "A sample item was saved.",
                                        actionLabel = "UNDO",
                                        withDismissAction = true,
                                        duration = SnackbarDuration.Short
                                    )
                                    actionResult = if (result == androidx.compose.material3.SnackbarResult.ActionPerformed) {
                                        "Undo action selected."
                                    } else {
                                        "Snackbar dismissed."
                                    }
                                }
                            }
                        ) {
                            Text("Show Snackbar")
                        }
                    }
                )
            }
        }
    }
}
