package com.example.printxpress.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.ProductAdapter
import com.example.printxpress.data.PrintXpressRepository
import com.example.printxpress.databinding.ActivityProductListBinding
import com.example.printxpress.utils.Constants
import kotlinx.coroutines.launch

class ProductListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProductListBinding
    private lateinit var repository: PrintXpressRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductListBinding.inflate(layoutInflater)
        setContentView(binding.root)
        repository = PrintXpressRepository(this)
        val adapter = ProductAdapter { product ->
            startActivity(Intent(this, ProductDetailActivity::class.java).putExtra(Constants.EXTRA_PRODUCT_ID, product.id))
        }
        binding.productRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.productRecyclerView.adapter = adapter
        lifecycleScope.launch {
            repository.seedCatalog()
            repository.observeProducts().collect { adapter.submitList(it) }
        }
    }
}
