package org.happycode.karoo.lupinepiko.ui.main

import org.happycode.karoo.lupinepiko.domain.LightMode
import org.happycode.karoo.lupinepiko.domain.LightState

enum class NanoControl(val mode: LightMode) {
    OFF(LightMode.OFF),
    LOW_BEAM(LightMode.DIMMED),
    HIGH_BEAM(LightMode.MAX),
    ;

    companion object {
        fun selectedFor(state: LightState): NanoControl = when {
            state.currentMode == LightMode.OFF -> OFF
            state.currentMode.isBright -> HIGH_BEAM
            else -> LOW_BEAM
        }
    }
}
