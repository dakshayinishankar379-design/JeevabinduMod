package com.dakshayini.jeevabindu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ComingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_coming)

        val okBtn = findViewById<Button>(R.id.okBtn)

        okBtn.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    HealthTrackerActivity::class.java
                )
            )
        }
    }
}