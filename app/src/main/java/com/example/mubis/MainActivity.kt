package com.example.mubis

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth

class MainActivity : AppCompatActivity() {

    private lateinit var auth:FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        auth = Firebase.auth

    }


//MacyAss#
    fun login(view: View){
        val user = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.Pass)
        auth.signInWithEmailAndPassword(user.text.toString(), password.text.toString()).addOnCompleteListener { task ->
            if(task.isSuccessful){
                Toast.makeText(this, "login exitoso", Toast.LENGTH_LONG).show()
                startActivity(Intent(this, Home::class.java).putExtra("email", task.result.user?.email.toString()))
            } else {
                Toast.makeText(this,task.exception?.message.toString(), Toast.LENGTH_LONG).show()
            }
        }
    }




    override fun onStart() {
        super.onStart()

        val loggedUser = Firebase.auth.currentUser

        if (loggedUser != null){
            Toast.makeText(this, "Usuario verficado", Toast.LENGTH_LONG).show()
            val intent = Intent(this, Home::class.java)
            intent.putExtra("email", loggedUser.email)
            startActivity(intent)

            finish()
        }

    }
}