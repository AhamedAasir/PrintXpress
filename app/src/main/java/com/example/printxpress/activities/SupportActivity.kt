package com.example.printxpress.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.printxpress.databinding.ActivitySupportBinding

class SupportActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(ActivitySupportBinding.inflate(layoutInflater).root)
    }
}
