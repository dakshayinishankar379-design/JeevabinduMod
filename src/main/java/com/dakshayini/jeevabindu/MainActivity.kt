package com.dakshayini.jeevabindu

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameEditText =
            findViewById<EditText>(R.id.nameEditText)

        val ageEditText =
            findViewById<EditText>(R.id.ageEditText)

        val locationEditText =
            findViewById<EditText>(R.id.locationEditText)

        val phoneEditText =
            findViewById<EditText>(R.id.phoneEditText)

        val bloodGroupSpinner =
            findViewById<Spinner>(R.id.bloodGroupSpinner)

        val registerBtn =
            findViewById<Button>(R.id.registerBtn)

        val bloodGroups = arrayOf(
            "Blood Group",
            "A+",
            "A-",
            "B+",
            "B-",
            "AB+",
            "AB-",
            "O+",
            "O-"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            bloodGroups
        )

        bloodGroupSpinner.adapter = adapter

        registerBtn.setOnClickListener {

            val name = nameEditText.text.toString()
            val age = ageEditText.text.toString()
            val location = locationEditText.text.toString()
            val phone = phoneEditText.text.toString()

            if (name.isEmpty() ||
                age.isEmpty() ||
                location.isEmpty() ||
                phone.isEmpty()
            ) {

                AlertDialog.Builder(this)
                    .setTitle("Missing Details")
                    .setMessage("Please fill all details")
                    .setPositiveButton("OK", null)
                    .show()

            } else {

                AlertDialog.Builder(this)
                    .setTitle("Success ❤️")
                    .setMessage("Donor Registered Successfully")
                    .setCancelable(false)
                    .setPositiveButton("Continue") { _, _ ->

                        val intent =
                            Intent(this, DonarListActivity::class.java)

                        startActivity(intent)
                    }
                    .show()
            }
        }
    }
}