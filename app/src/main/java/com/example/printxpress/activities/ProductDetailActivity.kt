package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.data.PrintXpressRepository
import com.example.printxpress.databinding.ActivityProductDetailBinding
import com.example.printxpress.utils.Constants
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class ProductDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductDetailBinding
    private var productId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        productId = intent.getStringExtra(Constants.EXTRA_PRODUCT_ID).orEmpty()
        val repository = PrintXpressRepository(this)
        lifecycleScope.launch {
            val product = repository.getProduct(productId) ?: return@launch
            binding.productName.text = product.name
            binding.productDescription.text = product.description
            binding.productSpecs.text = product.specifications
            binding.productPrice.text = "Starting at ${NumberFormat.getCurrencyInstance(Locale.US).format(product.basePrice)}"
        }
        binding.orderButton.setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java).putExtra(Constants.EXTRA_PRODUCT_ID, productId))
        }
    }
}
