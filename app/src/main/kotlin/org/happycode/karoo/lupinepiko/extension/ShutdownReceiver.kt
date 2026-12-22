package org.happycode.karoo.lupinepiko.extension

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds

class ShutdownReceiver(
    private val scope: CoroutineScope,
    private val onShutdown: suspend () -> Unit,
    private val timeout: Duration = DEFAULT_TIMEOUT,
) : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Intent.ACTION_SHUTDOWN) return
        val pendingResult = goAsync()
        scope.launch {
            try {
                withTimeoutOrNull(timeout) { onShutdown() }
            } finally {
                pendingResult?.finish()
            }
        }
    }

    private companion object {
        val DEFAULT_TIMEOUT: Duration = 4.seconds
    }
}
