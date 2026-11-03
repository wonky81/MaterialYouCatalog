package wonky.product.materialyoucatalog.ui.screen.actions

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import wonky.product.materialyoucatalog.ui.screen.DemoSourceCode
import wonky.product.materialyoucatalog.ui.screen.MaterialContents
import wonky.product.materialyoucatalog.ui.screen.MaterialElementScreen
import wonky.product.materialyoucatalog.ui.screen.Overview

private data class DismissibleDemoItem(
    val id: String,
    val label: String,
    val color: Color,
    val contentColor: Color,
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SwipeToDismissScreen() {
    val colorScheme = MaterialTheme.colorScheme
    val items = remember(
        colorScheme.primaryContainer,
        colorScheme.onPrimaryContainer,
        colorScheme.secondaryContainer,
        colorScheme.onSecondaryContainer,
        colorScheme.tertiaryContainer,
        colorScheme.onTertiaryContainer,
    ) {
        mutableStateListOf(
            DismissibleDemoItem("inbox", "Inbox message", colorScheme.primaryContainer, colorScheme.onPrimaryContainer),
            DismissibleDemoItem("reminder", "Reminder", colorScheme.secondaryContainer, colorScheme.onSecondaryContainer),
            DismissibleDemoItem("saved", "Saved item", colorScheme.tertiaryContainer, colorScheme.onTertiaryContainer),
        )
    }
    val dismissedItems = remember { mutableStateListOf<Pair<Int, DismissibleDemoItem>>() }

    MaterialContents {
        Overview("Swipe an item to dismiss it from the list.")
        MaterialElementScreen(
            title = "Swipe to dismiss",
            hasSourceCode = true,
            sourceCodeContent = {
                DemoSourceCode(
                    """SwipeToDismissBox(
    state = dismissState,
    backgroundContent = { DismissBackground(item.color) },
) {
    ListItem(
        headlineContent = { Text(item.label) },
        colors = ListItemDefaults.colors(containerColor = item.color),
    )
}

val removedIndex = items.indexOf(item)
items.remove(item)
dismissedItems.add(removedIndex to item)

val (index, restoredItem) = dismissedItems.removeAt(dismissedItems.lastIndex)
items.add(index.coerceIn(0, items.size), restoredItem)"""
                )
            },
            componentContent = {
                if (items.isEmpty()) {
                    Text("All items dismissed.")
                } else {
                    Column {
                        items.toList().forEach { item ->
                            key(item.id) {
                                val dismissState = rememberSwipeToDismissBoxState(
                                    confirmValueChange = { value ->
                                        if (value == SwipeToDismissBoxValue.StartToEnd ||
                                            value == SwipeToDismissBoxValue.EndToStart
                                        ) {
                                            val removedIndex = items.indexOfFirst { it.id == item.id }
                                            if (removedIndex >= 0) {
                                                items.removeAt(removedIndex)
                                                dismissedItems.add(removedIndex to item)
                                            }
                                        }
                                        true
                                    }
                                )
                                SwipeToDismissBox(
                                    state = dismissState,
                                    backgroundContent = {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(item.color)
                                                .padding(20.dp),
                                            contentAlignment = Alignment.CenterEnd
                                        ) {
                                            Icon(
                                                imageVector = Icons.Default.Delete,
                                                contentDescription = "Dismiss item",
                                                tint = item.contentColor
                                            )
                                        }
                                    }
                                ) {
                                    ListItem(
                                        headlineContent = { Text(item.label, color = item.contentColor) },
                                        colors = ListItemDefaults.colors(containerColor = item.color)
                                    )
                                }
                            }
                        }
                    }
                }
            },
            controlContent = {
                OutlinedButton(
                    enabled = dismissedItems.isNotEmpty(),
                    onClick = {
                        val (index, item) = dismissedItems.removeAt(dismissedItems.lastIndex)
                        if (items.none { it.id == item.id }) {
                            items.add(index.coerceIn(0, items.size), item)
                        }
                    }
                ) {
                    Text("Recover")
                }
            }
        )
    }
}
