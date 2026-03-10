package com.example.myinterface

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.textView)
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener {

            //Variable declarations
            val name = "John"
            val age = 20
            val height = 5.7
            val isStudent = true
            val grade = 'A'

            val result = """ 
                Name: $name
                Age: $age
                height: $height
                Student: $isStudent
                Grade: $grade
                """.trimIndent()

            textView.text = result
        }
    }
}
