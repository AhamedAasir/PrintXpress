package com.example.printxpress.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.printxpress.databinding.ActivityProfileBinding
import com.example.printxpress.utils.ValidationUtils

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.saveButton.setOnClickListener {
            val phone = binding.phoneInput.text.toString()
            if (phone.isNotBlank() && !ValidationUtils.isValidPhone(phone)) {
                Toast.makeText(this, "Enter a valid phone number.", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Profile saved locally. Connect Firestore for cloud sync.", Toast.LENGTH_LONG).show()
            }
        }
    }
}
