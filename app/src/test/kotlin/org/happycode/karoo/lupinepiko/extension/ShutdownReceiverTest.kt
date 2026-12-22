package org.happycode.karoo.lupinepiko.extension

import android.content.Context
import android.content.Intent
import io.kotest.core.spec.style.ShouldSpec
import io.kotest.matchers.shouldBe
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.runTest

@OptIn(ExperimentalCoroutinesApi::class)
class ShutdownReceiverTest : ShouldSpec({

    fun intentWithAction(action: String?): Intent = mockk {
        every { this@mockk.action } returns action
    }

    should("run the shutdown handler when the system announces a shutdown") {
        runTest(UnconfinedTestDispatcher()) {
            // given
            var handlerCalls = 0
            val receiver = ShutdownReceiver(scope = backgroundScope, onShutdown = { handlerCalls++ })

            // when
            receiver.onReceive(mockk<Context>(relaxed = true), intentWithAction(Intent.ACTION_SHUTDOWN))

            // then
            handlerCalls shouldBe 1
        }
    }

    should("ignore broadcasts with another action") {
        runTest(UnconfinedTestDispatcher()) {
            // given
            var handlerCalls = 0
            val receiver = ShutdownReceiver(scope = backgroundScope, onShutdown = { handlerCalls++ })

            // when
            receiver.onReceive(mockk<Context>(relaxed = true), intentWithAction(Intent.ACTION_BOOT_COMPLETED))

            // then
            handlerCalls shouldBe 0
        }
    }
})
