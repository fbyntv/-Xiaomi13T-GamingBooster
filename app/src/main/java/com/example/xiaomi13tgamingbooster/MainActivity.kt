package com.example.xiaomi13tgamingbooster

import android.app.Activity
import android.os.BatteryManager
import android.os.Bundle
import android.content.Context
import android.content.Intent
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var batteryInfo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val scroll = ScrollView(this)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 44, 36, 36)
            setBackgroundColor(0xFF101820.toInt())
        }
        scroll.addView(root)
        setContentView(scroll)

        val title = TextView(this).apply {
            text = "XIAOMI 13T\nGAMING BOOSTER"
            textSize = 26f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())
        val subtitle = TextView(this).apply {
            text = "HyperOS • Tanpa root • Pendamping gaming"
            textSize = 14f
            setTextColor(0xFFB8C7D9.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 28)
        }
        root.addView(subtitle, matchWrap())

        batteryInfo = TextView(this).apply {
            textSize = 17f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(18, 22, 18, 22)
            setBackgroundColor(0xFF243447.toInt())
        }
        root.addView(batteryInfo, matchWrap())
        refreshBattery()

        addButton(root, "BUKA MOBILE LEGENDS") { openMl() }
        addButton(root, "PENGATURAN LAYAR / REFRESH RATE") {
            openSettings(Settings.ACTION_DISPLAY_SETTINGS)
        }
        addButton(root, "PENGATURAN BATERAI") {
            openSettings(Settings.ACTION_BATTERY_SAVER_SETTINGS)
        }
        addButton(root, "PENGATURAN APLIKASI") {
            openSettings(Settings.ACTION_APPLICATION_SETTINGS)
        }
        addButton(root, "SEGARKAN STATUS BATERAI") { refreshBattery() }

        val note = TextView(this).apply {
            text = "\nCatatan:\n• Aplikasi ini tidak memaksa FPS 120/144.\n• Suhu yang ditampilkan adalah suhu baterai, bukan CPU/GPU.\n• Gunakan Game Turbo bawaan Xiaomi untuk pengaturan game.\n• Hindari aplikasi booster/cleaner yang menjanjikan FPS ajaib."
            textSize = 14f
            setTextColor(0xFFB8C7D9.toInt())
            setPadding(4, 22, 4, 10)
        }
        root.addView(note, matchWrap())
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun addButton(root: LinearLayout, label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 14f
            isAllCaps = false
            setOnClickListener { action() }
        }
        val params = matchWrap()
        params.setMargins(0, 14, 0, 0)
        root.addView(button, params)
    }

    private fun refreshBattery() {
        val bm = getSystemService(Context.BATTERY_SERVICE) as BatteryManager
        val level = bm.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY)
        val tempIntent = registerReceiver(null, android.content.IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        val tenthsC = tempIntent?.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, -1) ?: -1
        val status = tempIntent?.getIntExtra(BatteryManager.EXTRA_STATUS, -1) ?: -1
        val charging = status == BatteryManager.BATTERY_STATUS_CHARGING ||
            status == BatteryManager.BATTERY_STATUS_FULL
        val temp = if (tenthsC >= 0) String.format(Locale.US, "%.1f°C", tenthsC / 10.0) else "Tidak tersedia"
        batteryInfo.text = "BATERAI: ${if (level >= 0) "$level%" else "Tidak tersedia"}\n" +
            "STATUS: ${if (charging) "Mengisi / penuh" else "Tidak mengisi"}\n" +
            "SUHU BATERAI: $temp"
    }

    private fun openMl() {
        val launch = packageManager.getLaunchIntentForPackage("com.mobile.legends")
        if (launch != null) startActivity(launch)
        else {
            android.widget.Toast.makeText(this, "Mobile Legends tidak ditemukan.", android.widget.Toast.LENGTH_LONG).show()
        }
    }

    private fun openSettings(action: String) {
        try { startActivity(Intent(action)) }
        catch (_: Exception) { startActivity(Intent(Settings.ACTION_SETTINGS)) }
    }
}
