package com.example.formulary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var tvName: TextView
    private lateinit var tvEmail: TextView
    private lateinit var tvStudentId: TextView

    private val formLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    )
    {
        result -> if (result.resultCode == RESULT_OK)
        {
            val data = result.data
            val name = data?.getStringExtra("EXTRA_NAME") ?: "Not provided"
            val email = data?.getStringExtra("EXTRA_EMAIL") ?: "Not provided"
            val studentId = data?.getStringExtra("EXTRA_STUDENT_ID") ?: "Not provided"

            tvName.text = "Name: $name"
            tvEmail.text = "Email: $email"
            tvStudentId.text = "Student ID: $studentId"
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnOpenForm = findViewById<Button>(R.id.btnOpenForm)
        tvName = findViewById(R.id.tvName)
        tvEmail = findViewById(R.id.tvEmail)
        tvStudentId = findViewById(R.id.tvStudentId)

        btnOpenForm.setOnClickListener {
            val intent = Intent(this, FormActivity::class.java)
            formLauncher.launch(intent)
        }
    }
}
