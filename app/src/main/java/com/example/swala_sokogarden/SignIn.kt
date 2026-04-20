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

class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // find the views by id
        val username =findViewById<EditText>(R.id.username)
        val password=findViewById<EditText>(R.id.password)
        val signIn=findViewById<Button>(R.id.Sign_In)
        val account=findViewById<TextView>(R.id.account)

        //intent
        account.setOnClickListener {
            val intent= Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        //set a click listener for the button
        signIn.setOnClickListener {
            //api-endpoint
            val api="http://estherswala.alwaysdata.net/api/signin"
            //add the text from edittext to the request params ,username and the params
            val data= RequestParams()
            data.put("username",username.text.toString())
            data.put("password",password.text.toString())
            //access the api helper
            val apiHelper= ApiHelper(this)
            //send the api and the params (data) to the api helper
            apiHelper.post_login(api,data)

        }

    }
}