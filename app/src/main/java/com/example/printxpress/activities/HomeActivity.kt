package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.printxpress.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.productsButton.setOnClickListener { startActivity(Intent(this, ProductListActivity::class.java)) }
        binding.ordersButton.setOnClickListener { startActivity(Intent(this, OrderTrackingActivity::class.java)) }
        binding.profileButton.setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java)) }
        binding.supportButton.setOnClickListener { startActivity(Intent(this, SupportActivity::class.java)) }
    }
}
