// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.learning.adapters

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
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import org.acordes.learning.adapters.resources.Res
import org.acordes.learning.adapters.resources.ic_school
import org.acordes.learning.adapters.resources.learning_placeholder
import org.acordes.learning.adapters.resources.learning_title
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/** The learning section, which explains the musical concepts the app uses (decision 0065). It has no pages yet. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
public fun LearningScreen(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = { TopAppBar(title = { Text(learningSectionLabel()) }) },
        modifier = modifier,
    ) { padding ->
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp)) {
            Text(
                text = stringResource(Res.string.learning_placeholder),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
            )
        }
    }
}

/** The name of the learning section in the navigation bar. */
@Composable
public fun learningSectionLabel(): String = stringResource(Res.string.learning_title)

/** The icon of the learning section in the navigation bar. */
@Composable
public fun learningSectionIcon(): Painter = painterResource(Res.drawable.ic_school)
