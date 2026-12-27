package id.zheandrizky.touchpower

import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class TouchPowerTileService : TileService() {

    override fun onTileAdded() {
        super.onTileAdded()
        updateTile()
    }

    override fun onTileRemoved() {
        super.onTileRemoved()
    }

    override fun onStartListening() {
        super.onStartListening()
        updateTile()
    }

    override fun onStopListening() {
        super.onStopListening()
    }

    override fun onClick() {
        super.onClick()
        if (TouchPowerAccessibilityService.requestPowerMenu()) {
            updateTile()
            return
        }
        updateTile()
        showUnavailableFeedback()
    }

    private fun updateTile() {
        val tile = qsTile ?: return
        val ready = isServiceReady()
        tile.state = if (ready) Tile.STATE_ACTIVE else Tile.STATE_UNAVAILABLE
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.subtitle = getString(
                if (ready) R.string.tile_subtitle_ready else R.string.tile_subtitle_unavailable
            )
        }
        tile.updateTile()
    }

    private fun isServiceReady(): Boolean {
        return AccessibilityServiceStatus.isEnabled(this) &&
            TouchPowerAccessibilityService.isConnected
    }

    private fun showUnavailableFeedback() {
        Toast.makeText(
            applicationContext,
            R.string.tile_service_unavailable,
            Toast.LENGTH_SHORT
        ).show()

        val intent = Intent(this, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            val pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
            startActivityAndCollapse(pendingIntent)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}
