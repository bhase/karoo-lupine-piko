package org.happycode.karoo.lupinepiko.ui.main

import io.kotest.core.spec.style.ShouldSpec
import io.kotest.matchers.shouldBe
import org.happycode.karoo.lupinepiko.domain.LightMode
import org.happycode.karoo.lupinepiko.domain.LightState

class NanoControlsTest : ShouldSpec({

    should("mark the control that matches the lamp state") {
        // given
        val off = LightState(currentMode = LightMode.OFF, isConnected = true)
        val low = LightState(currentMode = LightMode.DIMMED, isConnected = true)
        val high = LightState(currentMode = LightMode.MAX, isConnected = true)

        // when / then
        NanoControl.selectedFor(off) shouldBe NanoControl.OFF
        NanoControl.selectedFor(low) shouldBe NanoControl.LOW_BEAM
        NanoControl.selectedFor(high) shouldBe NanoControl.HIGH_BEAM
    }

    should("send the light mode that belongs to each control") {
        NanoControl.OFF.mode shouldBe LightMode.OFF
        NanoControl.LOW_BEAM.mode shouldBe LightMode.DIMMED
        NanoControl.HIGH_BEAM.mode shouldBe LightMode.MAX
    }

    should("list the controls from off to high beam") {
        NanoControl.entries shouldBe listOf(NanoControl.OFF, NanoControl.LOW_BEAM, NanoControl.HIGH_BEAM)
    }
})
