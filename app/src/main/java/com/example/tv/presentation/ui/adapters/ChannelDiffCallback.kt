package com.example.tv.presentation.ui.adapters

import androidx.recyclerview.widget.DiffUtil
import com.example.tv.domain.model.Channel

class ChannelDiffCallback : DiffUtil.ItemCallback<Channel>() {
    // Метод проверяет, одинаковы ли объекты по своему уникальному идентификатору
    override fun areItemsTheSame(oldItem: Channel, newItem: Channel): Boolean {
        return oldItem.id == newItem.id
    }

    // Метод проверяет, изменилось ли содержимое объекта
    override fun areContentsTheSame(oldItem: Channel, newItem: Channel): Boolean {
        return oldItem == newItem
    }
}