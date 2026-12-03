package com.mcgg.predictor

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 96, 48, 48)
        }

        val title = TextView(this).apply {
            text = "MCGG S8 Predictor"
            textSize = 22f
        }
        val desc = TextView(this).apply {
            text = "Izinkan overlay agar bulatan prediksi bisa melayang di atas game Magic Chess: Go Go."
            setPadding(0, 16, 0, 32)
        }
        val btnStart = Button(this).apply {
            text = "Aktifkan Bulatan Mengambang"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                    startActivity(intent)
                } else {
                    val svc = Intent(this@MainActivity, FloatingBubbleService::class.java)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        startForegroundService(svc)
                    } else {
                        startService(svc)
                    }
                    moveTaskToBack(true)
                }
            }
        }
        val btnStop = Button(this).apply {
            text = "Matikan Bulatan"
            setOnClickListener {
                stopService(Intent(this@MainActivity, FloatingBubbleService::class.java))
            }
        }

        layout.addView(title)
        layout.addView(desc)
        layout.addView(btnStart)
        layout.addView(btnStop)
        setContentView(layout)
    }
}
