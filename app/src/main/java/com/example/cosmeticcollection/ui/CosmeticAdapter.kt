package com.example.cosmeticcollection.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cosmeticcollection.R
import com.example.cosmeticcollection.data.CosmeticItem
import com.example.cosmeticcollection.databinding.ItemCosmeticBinding

class CosmeticAdapter(
    private val onItemClicked: (String) -> Unit,
    private val onFavoriteClicked: (CosmeticItem) -> Unit
) : ListAdapter<CosmeticItem, CosmeticAdapter.ViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCosmeticBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(private val binding: ItemCosmeticBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.root.setOnClickListener {
                onItemClicked(getItem(adapterPosition).id)
            }
            binding.buttonFavorite.setOnClickListener {
                onFavoriteClicked(getItem(adapterPosition))
            }
        }

        fun bind(item: CosmeticItem) {
            binding.textName.text = item.name
            binding.textBrand.text = "${item.brand} | ${item.type}"

            Glide.with(binding.root.context)
                .load(item.imageUrl)
                .placeholder(R.drawable.ic_add_white_24dp)
                .error(R.drawable.ic_favorite_border_24dp)
                .into(binding.imageView)

            binding.buttonFavorite.setImageResource(if (item.isFavorite) R.drawable.ic_favourite_yes else R.drawable.ic_favourite_no)
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<CosmeticItem>() {
            override fun areItemsTheSame(oldItem: CosmeticItem, newItem: CosmeticItem): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: CosmeticItem, newItem: CosmeticItem): Boolean {
                return oldItem == newItem
            }
        }
    }
}