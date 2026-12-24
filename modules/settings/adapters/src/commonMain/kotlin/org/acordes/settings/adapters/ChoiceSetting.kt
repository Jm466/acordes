// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.settings.adapters

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import org.acordes.settings.adapters.resources.Res
import org.acordes.settings.adapters.resources.dialog_cancel
import org.jetbrains.compose.resources.stringResource

/**
 * A setting that shows its [title] and the [label] of the option selected in its [choice], and opens a dialog to
 * choose another option.
 */
@Composable
internal fun <T> ChoiceSetting(
    title: String,
    choice: Choice<T>,
    label: @Composable (T) -> String,
    onSelect: (T) -> Unit,
    modifier: Modifier = Modifier,
) {
    var isDialogOpen by rememberSaveable { mutableStateOf(false) }
    ListItem(
        onClick = { isDialogOpen = true },
        supportingContent = { Text(label(choice.selected)) },
        modifier = modifier,
    ) {
        Text(title)
    }
    if (isDialogOpen) {
        AlertDialog(
            onDismissRequest = { isDialogOpen = false },
            title = { Text(title) },
            text = {
                ChoiceList(
                    choice = choice,
                    label = label,
                    onSelect = { option ->
                        isDialogOpen = false
                        onSelect(option)
                    },
                )
            },
            confirmButton = {
                TextButton(onClick = { isDialogOpen = false }) {
                    Text(stringResource(Res.string.dialog_cancel))
                }
            },
        )
    }
}
