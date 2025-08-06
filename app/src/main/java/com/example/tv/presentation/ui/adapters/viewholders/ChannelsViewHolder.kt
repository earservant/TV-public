package com.example.tv.presentation.ui.adapters.viewholders

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tv.databinding.ChannelItemBinding
import com.example.tv.domain.model.Channel

class ChannelsViewHolder(val binding: ChannelItemBinding) : RecyclerView.ViewHolder(binding.root) {
    fun bind(channel: Channel) {
        binding.tvChannelName.text = channel.name
        binding.tvCurrentProgram.text = channel.currentProgram
        binding.tvRemainingTime.text = channel.remainingTime
        binding.progressTimeline.progress = channel.progress

        Glide.with(binding.imageLogo.context)
            .load(channel.image)
            .into(binding.imageLogo)
    }
}