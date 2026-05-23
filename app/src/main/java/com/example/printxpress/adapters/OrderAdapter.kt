package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemOrderBinding
import com.example.printxpress.models.Order
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrderAdapter(
    private val onOrderClick: (Order) -> Unit
) : RecyclerView.Adapter<OrderAdapter.OrderViewHolder>() {
    private val orders = mutableListOf<Order>()
    private val currency = NumberFormat.getCurrencyInstance(Locale.US)
    private val dateFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())

    fun submitList(items: List<Order>) {
        orders.clear()
        orders.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) = holder.bind(orders[position])
    override fun getItemCount(): Int = orders.size

    inner class OrderViewHolder(private val binding: ItemOrderBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(order: Order) {
            binding.orderTitle.text = order.productName
            binding.orderMeta.text = "${order.quantity} items • ${dateFormat.format(Date(order.createdAt))}"
            binding.orderStatus.text = order.status.name.replace('_', ' ')
            binding.orderTotal.text = currency.format(order.totalPrice)
            binding.root.setOnClickListener { onOrderClick(order) }
        }
    }
}
