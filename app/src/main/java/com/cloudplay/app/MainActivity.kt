package com.cloudplay.app

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val games = listOf("Green Ball (cloud)")

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 96, 32, 32)
        }
        val title = TextView(this).apply {
            text = "CloudPlay"
            textSize = 28f
        }
        val list = ListView(this)
        list.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, games)
        list.setOnItemClickListener { _, _, _, _ ->
            startActivity(Intent(this, GameActivity::class.java))
        }

        layout.addView(title)
        layout.addView(list)
        setContentView(layout)
    }
}
