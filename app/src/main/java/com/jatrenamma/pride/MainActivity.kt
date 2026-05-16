package com.jatrenamma.pride

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSchedule = findViewById<Button>(R.id.btnSchedule)
        val btnLost = findViewById<Button>(R.id.btnLost)
        val btnParking = findViewById<Button>(R.id.btnParking)
        val btnStory = findViewById<Button>(R.id.btnStory)

        btnSchedule.setOnClickListener {
            startActivity(Intent(this, ScheduleActivity::class.java))
        }

        btnLost.setOnClickListener {
            startActivity(Intent(this, LostFoundActivity::class.java))
        }

        btnParking.setOnClickListener {
            startActivity(Intent(this, ParkingSafetyActivity::class.java))
        }

        btnStory.setOnClickListener {
            startActivity(Intent(this, StoryActivity::class.java))
        }
    }
}