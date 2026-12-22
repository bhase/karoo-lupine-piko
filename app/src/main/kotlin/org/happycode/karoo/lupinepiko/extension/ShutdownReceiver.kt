package org.happycode.karoo.lupinepiko.extension

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import timber.log.Timber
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
        Timber.tag(TAG).i("Shutdown announced, preparing the lamp")
        scope.launch {
            try {
                val finished = withTimeoutOrNull(timeout) { onShutdown() }
                Timber.tag(TAG).i(if (finished == null) "Shutdown handler timed out" else "Shutdown handler finished")
            } finally {
                pendingResult?.finish()
            }
        }
    }

    private companion object {
        const val TAG = "PIKO_SHUTDOWN"
        val DEFAULT_TIMEOUT: Duration = 4.seconds
    }
}
