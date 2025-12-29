package com.example.userlist

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val imgAvatar = findViewById<ImageView>(R.id.imgAvatarDetail)
        val tvName = findViewById<TextView>(R.id.tvNameDetail)
        val tvEmail = findViewById<TextView>(R.id.tvEmailDetail)

        val name = intent.getStringExtra("name")
        val email = intent.getStringExtra("email")
        val image = intent.getStringExtra("image")

        tvName.text = name
        tvEmail.text = email

        Glide.with(this)
            .load(image)
            .into(imgAvatar)
    }
}
