package com.example.myandroidapp

import android.os.Bundle
import android.graphics.Color
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val grayScreen = View(this)
        grayScreen.setBackgroundColor(Color.GRAY)

        setContentView(grayScreen)
    }
}
