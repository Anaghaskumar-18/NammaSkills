package com.nammaskill.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nammaskill.CourseDetailActivity
import com.nammaskill.R
import com.nammaskill.model.Course

class CourseAdapter(
    private val courses: List<Course>,
    private val onPingClick: (Course) -> Unit
) : RecyclerView.Adapter<CourseAdapter.CourseViewHolder>() {

    inner class CourseViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivCourseImage: ImageView = view.findViewById(R.id.iv_course_image)
        val tvTitle: TextView = view.findViewById(R.id.tv_course_title)
        val tvTrade: TextView = view.findViewById(R.id.tv_trade)
        val tvCenter: TextView = view.findViewById(R.id.tv_center)
        val tvLocation: TextView = view.findViewById(R.id.tv_location)
        val tvDuration: TextView = view.findViewById(R.id.tv_duration)
        val tvEligibility: TextView = view.findViewById(R.id.tv_eligibility)
        val tvStartDate: TextView = view.findViewById(R.id.tv_start_date)
        val tvJobGuarantee: TextView = view.findViewById(R.id.tv_job_guarantee)
        val tvSeats: TextView = view.findViewById(R.id.tv_seats)
        val tvSuccessStories: TextView = view.findViewById(R.id.tv_success_stories)
        val btnPing: Button = view.findViewById(R.id.btn_ping)
        val btnMoreInfo: Button = view.findViewById(R.id.btn_more_info)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CourseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_course_card, parent, false)
        return CourseViewHolder(view)
    }

    override fun onBindViewHolder(holder: CourseViewHolder, position: Int) {
        val course = courses[position]

        // Load image from URL
        if (course.imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context)
                .load(course.imageUrl)
                .circleCrop()
                .placeholder(R.drawable.circle_blue)
                .into(holder.ivCourseImage)
        }

        holder.tvTitle.text = course.title
        holder.tvTrade.text = "🔧 ${course.trade}"
        holder.tvCenter.text = "🏛 ${course.center}"
        holder.tvLocation.text = "📍 ${course.location}"
        holder.tvDuration.text = "⏱ ${course.duration}"
        holder.tvEligibility.text = "📋 Eligibility: ${course.eligibility}"
        holder.tvStartDate.text = "📅 Starts: ${course.startDate}"
        holder.tvSeats.text = "💺 ${course.availableSeats} seats available"

        if (course.hasJobGuarantee) {
            holder.tvJobGuarantee.text = "✅ Job Guarantee"
            holder.tvJobGuarantee.setTextColor(
                holder.itemView.context.getColor(R.color.green_available)
            )
        } else {
            holder.tvJobGuarantee.text = "📌 No Job Guarantee"
            holder.tvJobGuarantee.setTextColor(
                holder.itemView.context.getColor(R.color.text_secondary)
            )
        }

        if (course.successStories.isNotEmpty()) {
            holder.tvSuccessStories.text = "🌟 " + course.successStories.joinToString(" • ")
        } else {
            holder.tvSuccessStories.visibility = View.GONE
        }

        holder.btnPing.setOnClickListener { onPingClick(course) }

        // More Info button → open detail screen
        holder.btnMoreInfo.setOnClickListener {
            val intent = Intent(holder.itemView.context, CourseDetailActivity::class.java)
            intent.putExtra("courseId", course.id)
            intent.putExtra("title", course.title)
            intent.putExtra("imageUrl", course.imageUrl)
            intent.putExtra("trade", course.trade)
            intent.putExtra("center", course.center)
            intent.putExtra("eligibility", course.eligibility)
            intent.putExtra("startDate", course.startDate)
            intent.putStringArrayListExtra("successStories", ArrayList(course.successStories))
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount() = courses.size
}