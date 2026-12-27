package com.example.jaysfuel

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.jaysfuel.model.UserManager
import com.example.jaysfuel.ui.JaysFuelApp

/**
 * Main activity using Jetpack Compose as the root UI.
 * It reads the ambient light sensor and passes the data
 * to the composable app.
 */
class MainActivity : ComponentActivity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private var lightSensor: Sensor? = null

    // Current light level in lux (observable state for Compose), -1 until the first reading
    private var luxState by mutableFloatStateOf(-1f)

    // Whether the app should use night mode (observable state for Compose)
    private var isNightModeState by mutableStateOf(false)

    // True once the user has pressed the toggle; the sensor then stops changing the theme
    private var isThemeManual = false

    // Threshold to switch between day and night.
    private val nightThreshold = 10f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Keep the user's theme choice when the screen rotates
        if (savedInstanceState != null) {
            isThemeManual = savedInstanceState.getBoolean(KEY_THEME_MANUAL)
            isNightModeState = savedInstanceState.getBoolean(KEY_NIGHT_MODE)
        }

        UserManager.init(this.applicationContext)

        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        lightSensor = sensorManager.getDefaultSensor(Sensor.TYPE_LIGHT)

        setContent {
            JaysFuelApp(
                lux = luxState,
                isNightMode = isNightModeState,
                onToggleTheme = {
                    isThemeManual = true
                    isNightModeState = !isNightModeState
                },
                onOpenGasStations = ::openGasStations,
                onOpenScanQr = ::openScanQr
            )
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean(KEY_THEME_MANUAL, isThemeManual)
        outState.putBoolean(KEY_NIGHT_MODE, isNightModeState)
    }

    override fun onResume() {
        super.onResume()
        sensorManager.registerListener(this, lightSensor, SensorManager.SENSOR_DELAY_NORMAL)
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_LIGHT) {
            luxState = event.values[0]
            if (!isThemeManual) {
                isNightModeState = luxState < nightThreshold
            }
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
        // Not used
    }

    /**
     * Open nearby gas stations in a map app or browser.
     * 1. Try geo: URI with any map app.
     * 2. If no map app, try Google Maps web in browser.
     * 3. If both fail, show a Toast.
     */
    private fun openGasStations() {
        // First try a geo: intent (any map app can handle this)
        val geoUri = Uri.parse("geo:0,0?q=petrol+station")
        val geoIntent = Intent(Intent.ACTION_VIEW, geoUri)

        try {
            startActivity(geoIntent)
            return
        } catch (e: ActivityNotFoundException) {
            // No map app found, try browser below
        }

        // Fallback: open Google Maps web in browser
        val webUri = Uri.parse("https://www.google.com/maps/search/?api=1&query=petrol+station")
        val webIntent = Intent(Intent.ACTION_VIEW, webUri)

        try {
            startActivity(webIntent)
        } catch (e: ActivityNotFoundException) {
            // No app can handle map or browser
            Toast.makeText(this, "No app found to open map.", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Open the scan screen when the user clicks the button.
     * It is a UI demo only: no camera is used and no code is read.
     */
    private fun openScanQr() {
        val intent = Intent(this, ScanQRActivity::class.java)
        startActivity(intent)
    }

    companion object {
        private const val KEY_THEME_MANUAL = "theme_manual"
        private const val KEY_NIGHT_MODE = "night_mode"
    }
}