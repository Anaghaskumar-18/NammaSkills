package com.nammaskill.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nammaskill.R

class ReviewAdapter(
    private val reviews: List<Map<String, String>>
) : RecyclerView.Adapter<ReviewAdapter.ReviewViewHolder>() {

    inner class ReviewViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tv_reviewer_name)
        val tvComment: TextView = view.findViewById(R.id.tv_review_comment)
        val rbRating: RatingBar = view.findViewById(R.id.rb_review_rating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReviewViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_review, parent, false)
        return ReviewViewHolder(view)
    }

    override fun onBindViewHolder(holder: ReviewViewHolder, position: Int) {
        val review = reviews[position]
        holder.tvName.text = "👤 ${review["name"]}"
        holder.tvComment.text = review["comment"]
        holder.rbRating.rating = review["rating"]?.toFloat() ?: 0f
    }

    override fun getItemCount() = reviews.size
}