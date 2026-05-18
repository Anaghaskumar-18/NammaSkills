package com.nammaskill.data

import com.nammaskill.model.Course
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

class CourseRepository {

    private val database = FirebaseDatabase
        .getInstance("https://nammaskill-36143-default-rtdb.asia-southeast1.firebasedatabase.app")
        .getReference("courses")

    fun getCourses(onResult: (List<Course>) -> Unit) {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val courses = mutableListOf<Course>()
                for (child in snapshot.children) {
                    val course = child.getValue(Course::class.java)
                    if (course != null) courses.add(course)
                }
                onResult(courses)
            }

            override fun onCancelled(error: DatabaseError) {
                onResult(emptyList())
            }
        })
    }
}