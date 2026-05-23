package com.example.printxpress.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.printxpress.databinding.ItemPromotionBinding
import com.example.printxpress.models.Promotion

class PromotionAdapter : RecyclerView.Adapter<PromotionAdapter.PromotionViewHolder>() {
    private val promotions = mutableListOf<Promotion>()

    fun submitList(items: List<Promotion>) {
        promotions.clear()
        promotions.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PromotionViewHolder {
        val binding = ItemPromotionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PromotionViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PromotionViewHolder, position: Int) = holder.bind(promotions[position])
    override fun getItemCount(): Int = promotions.size

    class PromotionViewHolder(private val binding: ItemPromotionBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(promotion: Promotion) {
            binding.promotionTitle.text = promotion.title
            binding.promotionMessage.text = promotion.message
            binding.promotionDiscount.text = "${promotion.discountPercent}%"
        }
    }
}
