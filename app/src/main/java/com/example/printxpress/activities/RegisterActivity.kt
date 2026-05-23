package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.databinding.ActivityRegisterBinding
import com.example.printxpress.firebase.FirebaseAuthHelper
import com.example.printxpress.firebase.FirebaseNotificationHelper
import com.example.printxpress.utils.ValidationUtils
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private val auth = FirebaseAuthHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.registerButton.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val phone = binding.phoneInput.text.toString()
            val password = binding.passwordInput.text.toString()
            if (!ValidationUtils.isValidEmail(email) || !ValidationUtils.isValidPhone(phone) || !ValidationUtils.isStrongPassword(password)) {
                Toast.makeText(this, "Check email, phone, and 8+ character password.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                runCatching {
                    auth.registerWithEmail(email, password)
                    FirebaseNotificationHelper().subscribeToPromotions()
                }.onSuccess {
                    startActivity(Intent(this@RegisterActivity, HomeActivity::class.java))
                    finish()
                }.onFailure {
                    Toast.makeText(this@RegisterActivity, it.localizedMessage, Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}
