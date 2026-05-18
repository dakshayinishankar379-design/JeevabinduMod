package com.dakshayini.jeevabindu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AlertActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alert)

        val viewDonorsBtn = findViewById<Button>(R.id.viewDonorsBtn)

        viewDonorsBtn.setOnClickListener {

            val intent = Intent(this, DonarListActivity::class.java)
            startActivity(intent)
        }
    }
}