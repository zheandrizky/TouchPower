package id.zheandrizky.touchpower

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.content.res.ColorStateList
import android.os.Bundle
import android.provider.Settings
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var statusDot: View
    private lateinit var serviceStatusText: TextView
    private lateinit var serviceStatusDetail: TextView
    private lateinit var openPowerMenuButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusDot = findViewById(R.id.viewStatusDot)
        serviceStatusText = findViewById(R.id.tvServiceStatus)
        serviceStatusDetail = findViewById(R.id.tvServiceStatusDetail)
        openPowerMenuButton = findViewById(R.id.btnOpenPowerMenu)

        findViewById<Button>(R.id.btnOpenAccessibilitySettings).setOnClickListener {
            openAccessibilitySettings()
        }
        openPowerMenuButton.setOnClickListener {
            openPowerMenu()
        }

        findViewById<TextView>(R.id.tvVersion).text =
            getString(R.string.version_format, packageVersionName())
    }

    override fun onResume() {
        super.onResume()
        updateServiceStatus()
    }

    private fun updateServiceStatus() {
        val enabled = AccessibilityServiceStatus.isEnabled(this)
        val connected = TouchPowerAccessibilityService.isConnected
        val statusColor = getColor(
            if (enabled) R.color.color_status_enabled else R.color.color_status_disabled
        )

        serviceStatusText.text = getString(
            if (enabled) R.string.status_enabled else R.string.status_disabled
        )
        serviceStatusText.setTextColor(statusColor)
        statusDot.backgroundTintList = ColorStateList.valueOf(statusColor)
        serviceStatusDetail.setText(
            when {
                !enabled -> R.string.service_status_disabled_detail
                connected -> R.string.service_status_enabled_detail
                else -> R.string.service_status_enabled_not_connected_detail
            }
        )

        openPowerMenuButton.isEnabled = enabled && connected
    }

    private fun openPowerMenu() {
        if (TouchPowerAccessibilityService.requestPowerMenu()) {
            return
        }
        Toast.makeText(this, R.string.power_menu_failed, Toast.LENGTH_LONG).show()
        updateServiceStatus()
    }

    private fun openAccessibilitySettings() {
        val intent = Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)
        try {
            startActivity(intent)
        } catch (error: ActivityNotFoundException) {
            try {
                startActivity(Intent(Settings.ACTION_SETTINGS))
            } catch (fallbackError: ActivityNotFoundException) {
                Toast.makeText(
                    this,
                    R.string.accessibility_settings_unavailable,
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    private fun packageVersionName(): String {
        return try {
            @Suppress("DEPRECATION")
            val packageInfo = packageManager.getPackageInfo(packageName, 0)
            packageInfo.versionName ?: getString(R.string.unknown_version)
        } catch (error: PackageManager.NameNotFoundException) {
            getString(R.string.unknown_version)
        }
    }
}
