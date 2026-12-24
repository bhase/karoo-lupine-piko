package org.happycode.karoo.lupinepiko.ui.main

import io.kotest.core.spec.style.ShouldSpec
import io.kotest.matchers.shouldBe
import org.happycode.karoo.lupinepiko.domain.LightMode
import org.happycode.karoo.lupinepiko.domain.LightState
import org.happycode.karoo.lupinepiko.domain.LightTelemetry
import org.happycode.karoo.lupinepiko.domain.LupineModel

class CockpitHeaderModelTest : ShouldSpec({

    fun connectedState(model: LupineModel) = LightState(
        currentMode = LightMode.DIMMED,
        isConnected = true,
        telemetry = LightTelemetry(
            model = model,
            hardwareRevision = 1,
            softwareRevision = 1,
            isLampOff = false,
            batteryVoltage = 7.4,
            ledCurrentAmps = 1.0,
            maxCurrentAmps = 2.0,
            consumedAh = 0.0,
            temperatureCelsius = 20.0,
        ),
    )

    should("name a connected Nano AF and show only its battery voltage") {
        // when
        val model = CockpitHeaderModel.from(connectedState(LupineModel.NANO_AF))

        // then
        model.lamp shouldBe CockpitLamp.NANO_AF
        model.telemetry shouldBe CockpitTelemetry.VOLTAGE_ONLY
    }

    should("name a connected Piko and show its full telemetry") {
        // when
        val model = CockpitHeaderModel.from(connectedState(LupineModel.PIKO_R_2019))

        // then
        model.lamp shouldBe CockpitLamp.PIKO
        model.telemetry shouldBe CockpitTelemetry.FULL
    }

    should("name other Lupine lamps generically and show their full telemetry") {
        // when
        val model = CockpitHeaderModel.from(connectedState(LupineModel.BLIKA_2))

        // then
        model.lamp shouldBe CockpitLamp.OTHER
        model.telemetry shouldBe CockpitTelemetry.FULL
    }

    should("show no lamp and no telemetry while the lamp is not connected") {
        // when
        val model = CockpitHeaderModel.from(LightState())

        // then
        model.lamp shouldBe CockpitLamp.NONE
        model.telemetry shouldBe CockpitTelemetry.NONE
    }
})
