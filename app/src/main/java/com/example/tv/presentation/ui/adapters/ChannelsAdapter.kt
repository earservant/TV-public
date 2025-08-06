package com.example.tv.presentation.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.tv.databinding.ChannelItemBinding
import com.example.tv.domain.model.Channel
import com.example.tv.presentation.ui.adapters.viewholders.ChannelsViewHolder

class ChannelsAdapter(private val onChannelClick: (Channel) -> Unit) :
    ListAdapter<Channel, ChannelsViewHolder>(ChannelDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChannelsViewHolder {
        val binding = ChannelItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ChannelsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ChannelsViewHolder, position: Int) {
        val channel = getItem(position) // Получаем элемент с помощью метода ListAdapter
        holder.bind(channel)
        // Устанавливаем обработчик клика, передаем канал в onChannelClick
        holder.itemView.setOnClickListener {
            onChannelClick(channel)
        }
    }
}
