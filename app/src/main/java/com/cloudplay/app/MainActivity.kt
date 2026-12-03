package com.cloudplay.app

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val games = listOf("Game 1", "Game 2", "Game 3")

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
        list.setOnItemClickListener { _, _, position, _ ->
            Toast.makeText(this, "Starting ${games[position]}...", Toast.LENGTH_SHORT).show()
        }

        layout.addView(title)
        layout.addView(list)
        setContentView(layout)
    }
}
