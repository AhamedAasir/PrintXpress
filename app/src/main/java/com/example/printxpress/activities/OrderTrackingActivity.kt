package com.example.printxpress.activities

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.OrderAdapter
import com.example.printxpress.data.PrintXpressRepository
import com.example.printxpress.databinding.ActivityOrderTrackingBinding
import com.example.printxpress.models.OrderStatus
import kotlinx.coroutines.launch

class OrderTrackingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityOrderTrackingBinding
    private lateinit var repository: PrintXpressRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderTrackingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        repository = PrintXpressRepository(this)
        val adapter = OrderAdapter { order ->
            if (order.status == OrderStatus.PROCESSING) {
                lifecycleScope.launch {
                    repository.cancelOrder(order.id)
                    Toast.makeText(this@OrderTrackingActivity, "Order cancelled.", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Only Processing orders can be cancelled.", Toast.LENGTH_SHORT).show()
            }
        }
        binding.orderRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.orderRecyclerView.adapter = adapter
        lifecycleScope.launch {
            repository.observeOrders(repository.currentUserId()).collect { adapter.submitList(it) }
        }
    }
}
