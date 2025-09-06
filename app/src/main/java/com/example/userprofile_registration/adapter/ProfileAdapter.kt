package com.example.userprofile_registration.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userprofile_registration.databinding.ItemProfileBinding
import com.example.userprofile_registration.model.Profile

class ProfileAdapter(
    private var items: List<Profile> = emptyList(),
    private val listener: Listener
) : RecyclerView.Adapter<ProfileAdapter.VH>() {

    interface Listener {
        fun onItemClicked(profile: Profile)
        fun onEditClicked(profile: Profile)
        fun onDeleteClicked(profile: Profile)
    }

    inner class VH(val binding: ItemProfileBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(p: Profile) {
            binding.tvName.text = p.name
            binding.tvEmail.text = p.email
            binding.tvMobile.text = p.mobile
            binding.tvDistrict.text = p.district
            binding.root.setOnClickListener { listener.onItemClicked(p) }
            binding.btnEdit.setOnClickListener { listener.onEditClicked(p) }
            binding.btnDelete.setOnClickListener { listener.onDeleteClicked(p) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemProfileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) = holder.bind(items[position])
    override fun getItemCount(): Int = items.size

    fun updateList(newItems: List<Profile>) {
        items = newItems
        notifyDataSetChanged()
    }
}