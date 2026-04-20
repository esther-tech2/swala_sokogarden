package com.example.swala_sokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        //intense
        val signup=findViewById<TextView>(R.id.Sign_Up)

        signup.setOnClickListener {
            val intent = Intent(applicationContext, SignUp::class.java)
            startActivity(intent)
        }
        val signin=findViewById<Button>(R.id.Sign_In)
        signin.setOnClickListener{
            val intent= Intent(applicationContext, SignIn::class.java)
            startActivity(intent)
        }
        val aboutUs=findViewById<TextView>(R.id.text5)

        aboutUs.setOnClickListener {
            val intent= Intent(applicationContext, About_us::class.java)
            startActivity(intent)
        }
        //find the recycler view and the progressbar by their ids
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)
        //define url
        val url="https://malombeswala.alwaysdata.net/api/get_product_details"
        //access api helper
        val helper= ApiHelper(this)
        //we are going to use the load product function in API helper where we will be passing url(endpoint),progressbar anb recyclerview
        helper.loadProducts(url,recyclerView,progressBar)

    }
}