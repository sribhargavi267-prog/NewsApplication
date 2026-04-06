package com.example.retrofitnewsdemo

import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.retrofitnewsdemo.databinding.ViewHolderNewsBinding

class NewsViewHolder(val binding: ViewHolderNewsBinding):
RecyclerView.ViewHolder(binding.root){
    fun bind(news:NewsItem) {
        binding.tvTitle.text=news.title
        Glide.with(binding.ivNewsimage.context)
            .load(news.image)
            .into(binding.ivNewsimage)
    }
}