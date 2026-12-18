package radio.ks3ckc.sstvaf.sstv

import com.k1af.ft8af.MainViewModel

/**
 * Keeps the app's own receiver out of the SSTV engine tests.
 *
 * Instrumented tests share one process. Once any test launches the app
 * (AppSmokeTest does), the [MainViewModel] singleton has started its
 * [SstvSignalListener]: a daemon decode thread fed by the microphone that
 * lives until the process ends. With RECORD_AUDIO granted it decodes the
 * emulator's mic input and can write [LastDecodedImage.frame] in the middle
 * of a test that drives its own listener, which then reads a stranger's
 * partial (dev run 50125165882: 16 rows where the test's Robot 36 had 240).
 *
 * Stopping that listener is enough: the tests build their own listeners and
 * nothing else writes the holder. A no-op when the app never ran.
 */
internal object AppReceiverIsolation {
    fun stopAppReceiver() {
        MainViewModel.peekInstance()?.sstvSignalListener?.stop()
    }
}
