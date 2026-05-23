package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.databinding.ActivityLoginBinding
import com.example.printxpress.firebase.FirebaseAuthHelper
import com.example.printxpress.utils.ValidationUtils
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private val auth = FirebaseAuthHelper()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.loginButton.setOnClickListener {
            val email = binding.emailInput.text.toString()
            val password = binding.passwordInput.text.toString()
            if (!ValidationUtils.isValidEmail(email) || password.isBlank()) {
                Toast.makeText(this, "Enter a valid email and password.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            lifecycleScope.launch {
                runCatching { auth.loginWithEmail(email, password) }
                    .onSuccess { openHome() }
                    .onFailure { Toast.makeText(this@LoginActivity, it.localizedMessage, Toast.LENGTH_LONG).show() }
            }
        }
        binding.registerLink.setOnClickListener { startActivity(Intent(this, RegisterActivity::class.java)) }
    }

    private fun openHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
