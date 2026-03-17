package com.example.mypassmarkapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtMark = findViewById<EditText>(R.id.edtMark)
        val txtDisplay = findViewById<TextView>(R.id.txtDisplay)
        val btnCompute = findViewById<Button>(R.id.btnCompute)
        val btnClear = findViewById<Button>(R.id.btnClear)



        btnCompute.setOnClickListener()
        {

            val mark = edtMark.text.toString().toInt()
            if(mark >= 50)
                txtDisplay.text = "Pass"
            else
                txtDisplay.text = "Fail"

        }

        btnClear.setOnClickListener()
        {

            edtMark.text.clear()
            txtDisplay.text = ""

        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}