package id.zheandrizky.touchpower

import android.accessibilityservice.AccessibilityService
import android.content.ComponentName
import android.content.Intent
import android.service.quicksettings.TileService
import android.util.Log
import android.view.accessibility.AccessibilityEvent

class TouchPowerAccessibilityService : AccessibilityService() {

    override fun onServiceConnected() {
        super.onServiceConnected()
        instance = this
        notifyTileStateChanged()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // This service only performs a global action and needs no accessibility events.
    }

    override fun onInterrupt() {
        // No ongoing operation needs to be interrupted.
    }

    override fun onUnbind(intent: Intent?): Boolean {
        clearInstance()
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        clearInstance()
        super.onDestroy()
    }

    private fun performPowerMenuAction(): Boolean {
        val performed = performGlobalAction(GLOBAL_ACTION_POWER_DIALOG)
        if (!performed) {
            Log.w(TAG, "Unable to open the power menu")
        }
        return performed
    }

    private fun clearInstance() {
        if (instance === this) {
            instance = null
            notifyTileStateChanged()
        }
    }

    private fun notifyTileStateChanged() {
        TileService.requestListeningState(
            applicationContext,
            ComponentName(this, TouchPowerTileService::class.java)
        )
    }

    companion object {
        private const val TAG = "TouchPowerService"

        @Volatile
        private var instance: TouchPowerAccessibilityService? = null

        val isConnected: Boolean
            get() = instance != null

        fun requestPowerMenu(): Boolean = instance?.performPowerMenuAction() ?: false
    }
}
