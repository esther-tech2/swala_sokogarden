package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class SignUp : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val username=findViewById<EditText>(R.id.User_name)
        val password=findViewById<EditText>(R.id.Pass_word)
        val email=findViewById<EditText>(R.id.email)
        val account=findViewById<TextView>(R.id.account)
        val signup =findViewById<Button>(R.id.Sign_Up)
        val phone=findViewById<EditText>(R.id.phone)
        //intent
       account.setOnClickListener {
           val intent= Intent(applicationContext,account::class.java)
       }
        // on click listener
        signup.setOnClickListener{
           val intent= Intent(applicationContext, SignUp::class.java)
            //api-endpoint
            val api="http://estherswala.alwaysdata.net/api/signin"
            //add the text from edittext to the request params ,username and the params
            val data= RequestParams()
            data.put("username",username.text.toString())
            data.put("password",password.text.toString())
            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            //access the api helper
            val apiHelper= ApiHelper(this)
            //send the api and the params (data) to the api helper
            apiHelper.post_login(api,data)

        }
    }
}