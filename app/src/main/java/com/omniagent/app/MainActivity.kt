package com.omniagent.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.statusText)
        val overlayBtn = findViewById<Button>(R.id.overlayBtn)
        val startServiceBtn = findViewById<Button>(R.id.startServiceBtn)
        val accessibilityBtn = findViewById<Button>(R.id.accessibilityBtn)
        val notificationBtn = findViewById<Button>(R.id.notificationBtn)

        overlayBtn.setOnClickListener {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }

        startServiceBtn.setOnClickListener {
            if (Settings.canDrawOverlays(this)) {
                val intent = Intent(this, FloatingAgentService::class.java)
                startForegroundService(intent)
                statusText.text = getString(R.string.status_running)
            } else {
                statusText.text = getString(R.string.status_need_overlay)
            }
        }

        accessibilityBtn.setOnClickListener {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
        }

        notificationBtn.setOnClickListener {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }
    }
}
