// SPDX-License-Identifier: GPL-3.0-or-later

package org.acordes.app

import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import org.acordes.chords.adapters.ChordsScreen
import org.acordes.chords.adapters.IdentifyChordScreen
import org.acordes.chords.adapters.chordsSectionIcon
import org.acordes.chords.adapters.chordsSectionLabel
import org.acordes.chords.adapters.identifySectionIcon
import org.acordes.chords.adapters.identifySectionLabel
import org.acordes.learning.adapters.LearningScreen
import org.acordes.learning.adapters.learningSectionIcon
import org.acordes.learning.adapters.learningSectionLabel
import org.acordes.settings.adapters.SettingsScreen
import org.acordes.settings.adapters.settingsSectionIcon
import org.acordes.settings.adapters.settingsSectionLabel
import org.acordes.settings.domain.Settings

/** The app's sections, in the order of the navigation bar (decision 0068). */
private enum class Section(
    val route: String,
) {
    CHORDS("chords"),
    IDENTIFY("identify"),
    LEARN("learn"),
    SETTINGS("settings"),
}

/**
 * The app's sections, reached through a navigation bar on compact windows and a navigation rail on wider ones.
 *
 * @param settings the current settings.
 * @param onSettingsChange called with the new settings each time one of them changes.
 * @param modifier the modifier applied to the navigation and the section shown.
 */
@Composable
internal fun MainNavigation(
    settings: Settings,
    onSettingsChange: (Settings) -> Unit,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.run { destination.route }
    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Section.entries.forEach { section ->
                item(
                    selected = section.route == currentRoute,
                    onClick = { navController.navigateTo(section) },
                    icon = { Icon(painter = section.icon(), contentDescription = null) },
                    label = { Text(section.label()) },
                )
            }
        },
        modifier = modifier,
    ) {
        NavHost(navController = navController, startDestination = Section.CHORDS.route) {
            composable(Section.CHORDS.route) { ChordsScreen() }
            composable(Section.IDENTIFY.route) { IdentifyChordScreen() }
            composable(Section.LEARN.route) { LearningScreen() }
            composable(Section.SETTINGS.route) {
                SettingsScreen(settings = settings, onSettingsChange = onSettingsChange)
            }
        }
    }
}

// Keeps a single section above Chords in the back stack, so the back button returns to Chords, and saves the state of
// each section for when the user comes back to it.
private fun NavHostController.navigateTo(section: Section) {
    navigate(section.route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun Section.label(): String =
    when (this) {
        Section.CHORDS -> chordsSectionLabel()
        Section.IDENTIFY -> identifySectionLabel()
        Section.LEARN -> learningSectionLabel()
        Section.SETTINGS -> settingsSectionLabel()
    }

@Composable
private fun Section.icon(): Painter =
    when (this) {
        Section.CHORDS -> chordsSectionIcon()
        Section.IDENTIFY -> identifySectionIcon()
        Section.LEARN -> learningSectionIcon()
        Section.SETTINGS -> settingsSectionIcon()
    }
