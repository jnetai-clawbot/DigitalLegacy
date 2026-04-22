package com.jnetai.digitallegacy.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jnetai.digitallegacy.databinding.ItemAssetBinding
import com.jnetai.digitallegacy.model.DigitalAsset

class AssetAdapter(private val onClick: (DigitalAsset) -> Unit) : RecyclerView.Adapter<AssetAdapter.VH>() {
    var items: List<DigitalAsset> = emptyList()

    inner class VH(val binding: ItemAssetBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        VH(ItemAssetBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.binding.nameText.text = item.name
        holder.binding.categoryText.text = item.category.label
        holder.binding.priorityText.text = item.priority.label
        holder.binding.beneficiaryText.text = item.beneficiary.ifEmpty { "No beneficiary set" }
        holder.binding.root.setOnClickListener { onClick(item) }
    }
}