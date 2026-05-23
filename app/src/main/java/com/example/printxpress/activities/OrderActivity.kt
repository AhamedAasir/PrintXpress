package com.example.printxpress.activities

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.printxpress.data.PrintXpressRepository
import com.example.printxpress.databinding.ActivityOrderBinding
import com.example.printxpress.models.Order
import com.example.printxpress.utils.Constants
import com.example.printxpress.utils.FileUtils
import com.example.printxpress.utils.ValidationUtils
import kotlinx.coroutines.launch
import java.util.UUID

class OrderActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderBinding
    private lateinit var repository: PrintXpressRepository
    private var selectedArtwork: Uri? = null
    private var productId: String = ""
    private var productName: String = ""
    private var basePrice = 0.0

    private val filePicker = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            selectedArtwork = result.data?.data
            selectedArtwork?.let { binding.fileNameText.text = FileUtils.displayName(this, it) }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)
        repository = PrintXpressRepository(this)
        productId = intent.getStringExtra(Constants.EXTRA_PRODUCT_ID).orEmpty()

        lifecycleScope.launch {
            val product = repository.getProduct(productId) ?: return@launch
            productName = product.name
            basePrice = product.basePrice
            binding.orderProductName.text = "Order ${product.name}"
        }

        binding.uploadButton.setOnClickListener {
            filePicker.launch(Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                addCategory(Intent.CATEGORY_OPENABLE)
                type = "*/*"
            })
        }

        binding.placeOrderButton.setOnClickListener { placeOrder() }
    }

    private fun placeOrder() {
        val quantityText = binding.quantityInput.text.toString()
        if (!ValidationUtils.isPositiveQuantity(quantityText)) {
            Toast.makeText(this, "Enter a valid quantity.", Toast.LENGTH_SHORT).show()
            return
        }
        val quantity = quantityText.toInt()
        val orderId = UUID.randomUUID().toString()
        val fulfillment = if (binding.deliveryOption.isChecked) "Delivery" else "Pickup"
        val order = Order(
            id = orderId,
            userId = repository.currentUserId(),
            productId = productId,
            productName = productName.ifBlank { "Custom Print" },
            quantity = quantity,
            material = binding.materialInput.text.toString(),
            size = binding.sizeInput.text.toString(),
            paperType = binding.paperTypeInput.text.toString(),
            fulfillmentType = fulfillment,
            customText = binding.customTextInput.text.toString(),
            artworkUrl = null,
            deliveryAddress = binding.addressInput.text.toString().takeIf { fulfillment == "Delivery" },
            totalPrice = basePrice * quantity
        )
        lifecycleScope.launch {
            runCatching { repository.createOrder(order, selectedArtwork) }
                .onSuccess {
                    Toast.makeText(this@OrderActivity, "Order placed.", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@OrderActivity, OrderTrackingActivity::class.java))
                    finish()
                }.onFailure {
                    Toast.makeText(this@OrderActivity, it.localizedMessage, Toast.LENGTH_LONG).show()
                }
        }
    }
}
