package com.example.database

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class MainActivity : AppCompatActivity() {

    lateinit var database : DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val signbutton = findViewById<Button>(R.id.btnSignUP)
        val etName = findViewById<TextInputEditText>(R.id.etName)
        val etMail = findViewById<TextInputEditText>(R.id.etMail)
        val userName = findViewById<TextInputEditText>(R.id.etUserName)
        val etPassword = findViewById<TextInputEditText>(R.id.etPassword)

        signbutton.setOnClickListener{

            val name = etName.text.toString()
            val mail = etMail.text.toString()
            val userId = userName.text.toString()
            val password = etPassword.text.toString()

            val user = userdata(name,mail,password,userId)
            database = FirebaseDatabase.getInstance().getReference("Users")
            database.child(userId).setValue(user).addOnSuccessListener {
                etName.text?.clear()
                etMail.text?.clear()
                userName.text?.clear()
                etPassword.text?.clear()
                Toast.makeText(this,"User Sign Up Successfully!!",Toast.LENGTH_SHORT).show()
            }.addOnFailureListener {
                Toast.makeText(this,"User Failed to Sign Up!!",Toast.LENGTH_SHORT).show()
            }
        }
        val signInIntent = findViewById<TextView>(R.id.tvSignIntent)
        signInIntent.setOnClickListener{
            val openSignInActivity = Intent(this,SignInActivity::class.java)
            startActivity(openSignInActivity)
        }
    }
}