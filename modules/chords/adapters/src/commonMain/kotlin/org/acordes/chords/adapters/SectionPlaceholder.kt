// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.chords.adapters

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

/** A section that is not built yet: its [title] in the top bar and a [description] of what it will hold. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
internal fun SectionPlaceholder(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(title) }) },
        modifier = modifier,
    ) { padding ->
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp)) {
            Text(
                text = description,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}
