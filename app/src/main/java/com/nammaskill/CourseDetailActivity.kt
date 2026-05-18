package com.nammaskill

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.firebase.database.*
import com.nammaskill.adapter.ReviewAdapter
import com.nammaskill.R

class CourseDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_course_detail)

        val courseId = intent.getStringExtra("courseId") ?: return
        val title = intent.getStringExtra("title") ?: ""
        val imageUrl = intent.getStringExtra("imageUrl") ?: ""
        val trade = intent.getStringExtra("trade") ?: ""
        val center = intent.getStringExtra("center") ?: ""
        val eligibility = intent.getStringExtra("eligibility") ?: ""
        val startDate = intent.getStringExtra("startDate") ?: ""
        val successStories = intent.getStringArrayListExtra("successStories") ?: arrayListOf()

        // Views
        val ivImage = findViewById<ImageView>(R.id.iv_detail_image)
        val tvTitle = findViewById<TextView>(R.id.tv_detail_title)
        val tvTrade = findViewById<TextView>(R.id.tv_detail_trade)
        val tvCenter = findViewById<TextView>(R.id.tv_detail_center)
        val tvEligibility = findViewById<TextView>(R.id.tv_detail_eligibility)
        val tvStartDate = findViewById<TextView>(R.id.tv_detail_start_date)
        val tvSuccessStories = findViewById<TextView>(R.id.tv_detail_success_stories)
        val tvRating = findViewById<TextView>(R.id.tv_detail_rating)
        val rvReviews = findViewById<RecyclerView>(R.id.rv_reviews)
        val etReview = findViewById<EditText>(R.id.et_review)
        val rbRating = findViewById<RatingBar>(R.id.rb_rating)
        val btnSubmit = findViewById<Button>(R.id.btn_submit_review)
        val btnBack = findViewById<ImageButton>(R.id.btn_back)
        val btnApply = findViewById<Button>(R.id.btn_open_course)

        // Set data
        Glide.with(this).load(imageUrl).into(ivImage)
        tvTitle.text = title
        tvTrade.text = "🔧 $trade"
        tvCenter.text = "🏛 $center"
        tvEligibility.text = "📋 $eligibility"
        tvStartDate.text = "📅 Starts: $startDate"
        tvSuccessStories.text = "🌟 " + successStories.joinToString("\n🌟 ")

        btnBack.setOnClickListener { finish() }

        // Apply button → go to MainActivity and open Apply tab
        btnApply.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra("openTab", 2) // 2 = Apply tab
            intent.putExtra("selectedCourse", title)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }

        // Load reviews from Firebase
        val reviewsList = mutableListOf<Map<String, String>>()
        val adapter = ReviewAdapter(reviewsList)
        rvReviews.layoutManager = LinearLayoutManager(this)
        rvReviews.adapter = adapter

        val reviewsRef = FirebaseDatabase
            .getInstance("https://nammaskill-36143-default-rtdb.asia-southeast1.firebasedatabase.app")
            .getReference("reviews").child(courseId)

        reviewsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                reviewsList.clear()
                var totalRating = 0f
                var count = 0
                for (child in snapshot.children) {
                    val review = mapOf(
                        "name" to (child.child("name").value?.toString() ?: ""),
                        "comment" to (child.child("comment").value?.toString() ?: ""),
                        "rating" to (child.child("rating").value?.toString() ?: "0")
                    )
                    reviewsList.add(review)
                    totalRating += review["rating"]?.toFloat() ?: 0f
                    count++
                }
                adapter.notifyDataSetChanged()
                if (count > 0) {
                    val avg = totalRating / count
                    tvRating.text = "⭐ %.1f / 5.0 ($count reviews)".format(avg)
                } else {
                    tvRating.text = "⭐ No reviews yet"
                }
            }
            override fun onCancelled(error: DatabaseError) {}
        })

        // Submit review
        btnSubmit.setOnClickListener {
            val comment = etReview.text.toString().trim()
            val rating = rbRating.rating
            val prefs = getSharedPreferences("NammaSkill", MODE_PRIVATE)
            val name = prefs.getString("name", "Anonymous") ?: "Anonymous"

            if (comment.isEmpty()) {
                Toast.makeText(this, "Please write a review", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val reviewId = reviewsRef.push().key ?: return@setOnClickListener
            val review = mapOf(
                "name" to name,
                "comment" to comment,
                "rating" to rating.toString()
            )
            reviewsRef.child(reviewId).setValue(review)
                .addOnSuccessListener {
                    etReview.text.clear()
                    rbRating.rating = 0f
                    Toast.makeText(this, "Review submitted!", Toast.LENGTH_SHORT).show()
                }
        }
    }
}