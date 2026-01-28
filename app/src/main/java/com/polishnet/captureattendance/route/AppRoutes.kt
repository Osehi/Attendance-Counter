package com.polishnet.captureattendance.route

import kotlinx.serialization.Serializable

object AppRoutes {

    object Route {
        const val COUNTERSCREEN = "counterScreen"
        const val MALEFEMALECOUNTERSCREEN = "maleFemaleCounterScreen"
    }
    @Serializable
    sealed class Screen(val route: String) {
        @Serializable
        object CounterScreen: Screen(Route.COUNTERSCREEN)
        @Serializable
        object MaleFemaleCounterScreen: Screen(Route.MALEFEMALECOUNTERSCREEN)
    }
}