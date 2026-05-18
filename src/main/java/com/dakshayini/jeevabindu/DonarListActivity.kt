package com.dakshayini.jeevabindu

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class DonarListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_donar_list)

        val comingBtn = findViewById<Button>(R.id.comingBtn)

        comingBtn.setOnClickListener {

            val intent = Intent(this, ComingActivity::class.java)
            startActivity(intent)
        }
    }
}