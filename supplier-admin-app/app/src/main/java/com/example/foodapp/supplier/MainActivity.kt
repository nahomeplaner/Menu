package com.example.foodapp.supplier

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.view.Gravity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "Supplier Admin App\nNo New Orders"
            textSize = 24f
            gravity = Gravity.CENTER
        }
        setContentView(tv)
    }
}
