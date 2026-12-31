package com.lexigate.app

import android.accessibilityservice.AccessibilityService
import android.content.Intent
import android.os.SystemClock
import android.telecom.TelecomManager
import android.view.accessibility.AccessibilityEvent
import android.view.inputmethod.InputMethodManager

class GateKeeperService : AccessibilityService() {
    private var lastPackage = ""
    private var lastShown = 0L

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED) return
        val pkg = event.packageName?.toString() ?: return
        if (pkg == packageName || pkg == "com.android.systemui" || isKeyboard(pkg)) return
        if (pkg == lastPackage) return

        val home = Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME)
        if (packageManager.queryIntentActivities(home, 0).any { it.activityInfo.packageName == pkg }) {
            lastPackage = pkg
            return
        }
        // Only real launchable apps, not dialogs or system windows.
        if (packageManager.getLaunchIntentForPackage(pkg) == null) return
        lastPackage = pkg

        // Never block settings, calls or alarms.
        val dialer = getSystemService(TelecomManager::class.java)?.defaultDialerPackage
        if (pkg == dialer || pkg in SAFE_PACKAGES) return

        val now = SystemClock.elapsedRealtime()
        if (lastShown != 0L && now - lastShown < COOLDOWN_MS) return
        lastShown = now
        startActivity(
            Intent(this, QuizOverlayActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    private fun isKeyboard(pkg: String) =
        getSystemService(InputMethodManager::class.java)
            .enabledInputMethodList.any { it.packageName == pkg }

    override fun onInterrupt() = Unit

    companion object {
        private const val COOLDOWN_MS = 5 * 60 * 1000L
        private val SAFE_PACKAGES = setOf(
            "com.android.settings",
            "com.android.deskclock",
            "com.google.android.deskclock",
            "com.sec.android.app.clockpackage"
        )
    }
}
