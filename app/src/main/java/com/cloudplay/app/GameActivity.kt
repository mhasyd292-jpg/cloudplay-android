package com.cloudplay.app

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.MotionEvent
import android.webkit.WebView
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import java.net.HttpURLConnection
import java.net.URL

const val SERVER = "https://zany-space-rotary-phone-v6j7p95r65ppfwxpx-8000.app.github.dev"
const val SKIP = "X-Tunnel-Skip-AntiPhishing-Page"

class GameActivity : AppCompatActivity() {

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF141428.toInt())
        }

        // Shows the live video from your cloud server
        val web = WebView(this)
        web.setBackgroundColor(0xFF141428.toInt())
        web.settings.useWideViewPort = true
        web.settings.loadWithOverviewMode = true
        web.loadUrl("$SERVER/stream", mapOf(SKIP to "true"))
        root.addView(web, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f))

        // Row of 4 control buttons
        val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        row.addView(makeButton("◀", -1, 0))
        row.addView(makeButton("▲", 0, -1))
        row.addView(makeButton("▼", 0, 1))
        row.addView(makeButton("▶", 1, 0))
        root.addView(row, LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 260))

        setContentView(root)
    }

    // Button: starts moving when pressed, stops when released
    @SuppressLint("ClickableViewAccessibility")
    private fun makeButton(label: String, dx: Int, dy: Int): Button {
        return Button(this).apply {
            text = label
            textSize = 28f
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f)
            setOnTouchListener { _, ev ->
                when (ev.action) {
                    MotionEvent.ACTION_DOWN -> send(dx, dy)
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> send(0, 0)
                }
                true
            }
        }
    }

    // Sends the control to your server
    private fun send(dx: Int, dy: Int) {
        Thread {
            try {
                val c = URL("$SERVER/input?dx=$dx&dy=$dy").openConnection() as HttpURLConnection
                c.setRequestProperty(SKIP, "true")
                c.connectTimeout = 3000
                c.readTimeout = 3000
                c.inputStream.close()
                c.disconnect()
            } catch (e: Exception) {
            }
        }.start()
    }
}
