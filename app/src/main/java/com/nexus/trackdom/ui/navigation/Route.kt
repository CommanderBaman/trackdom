package com.nexus.trackdom.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Route {
    @Serializable
    object HomeScreen : Route()

    @Serializable
    object SettingsScreen : Route()

    @Serializable
    object TrackerScreen : Route()

    @Serializable
    object AddTrackerScreen : Route()

    @Serializable
    object SummarizeScreen : Route()
}