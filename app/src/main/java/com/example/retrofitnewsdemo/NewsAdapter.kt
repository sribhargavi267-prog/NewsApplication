package com.example.retrofitnewsdemo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.retrofitnewsdemo.databinding.ViewHolderNewsBinding

class NewsAdapter(val news:List<NewsItem>):
RecyclerView.Adapter<NewsViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsViewHolder {
        val inflater= LayoutInflater.from(parent.context)
        val binding= ViewHolderNewsBinding.inflate(inflater,parent,false)
        return NewsViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        holder.bind(news[position])

    }

    override fun getItemCount()=news.size

}