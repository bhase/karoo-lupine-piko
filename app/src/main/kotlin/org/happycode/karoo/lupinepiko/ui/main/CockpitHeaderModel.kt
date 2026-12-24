package org.happycode.karoo.lupinepiko.ui.main

import org.happycode.karoo.lupinepiko.domain.LightState
import org.happycode.karoo.lupinepiko.domain.LupineModel

enum class CockpitLamp { NONE, PIKO, NANO_AF, OTHER }

enum class CockpitTelemetry { NONE, VOLTAGE_ONLY, FULL }

data class CockpitHeaderModel(
    val lamp: CockpitLamp,
    val telemetry: CockpitTelemetry,
) {
    companion object {
        fun from(state: LightState): CockpitHeaderModel {
            val model = state.telemetry?.model
                ?: return CockpitHeaderModel(CockpitLamp.NONE, CockpitTelemetry.NONE)
            return when (model) {
                LupineModel.NANO_AF -> CockpitHeaderModel(CockpitLamp.NANO_AF, CockpitTelemetry.VOLTAGE_ONLY)
                LupineModel.PIKO_R_2019,
                LupineModel.PIKO_CLASSIC,
                -> CockpitHeaderModel(CockpitLamp.PIKO, CockpitTelemetry.FULL)
                else -> CockpitHeaderModel(CockpitLamp.OTHER, CockpitTelemetry.FULL)
            }
        }
    }
}
