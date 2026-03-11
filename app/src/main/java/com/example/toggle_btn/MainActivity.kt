package com.example.toggle_btn

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var toggle: ToggleButton
    lateinit var message: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        toggle = findViewById(R.id.toggleButton)
        message = findViewById(R.id.textMessage)

        toggle.setOnCheckedChangeListener { _, isChecked ->

            if (isChecked) {
                message.visibility = View.VISIBLE
            } else {
                message.visibility = View.GONE
            }
        }
    }
}