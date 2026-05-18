package com.nammaskill.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.chip.ChipGroup
import com.nammaskill.R
import com.nammaskill.adapter.CourseAdapter
import com.nammaskill.data.CourseRepository
import com.nammaskill.model.Course

class CourseFinderFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var chipGroupTrade: ChipGroup
    private lateinit var chipGroupDuration: ChipGroup
    private lateinit var tvEmpty: TextView
    private val repository = CourseRepository()
    private var allCourses: List<Course> = emptyList()
    private var selectedTrade = "All"
    private var selectedDuration = "All"

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_course_finder, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.recycler_courses)
        chipGroupTrade = view.findViewById(R.id.chip_group_trade)
        chipGroupDuration = view.findViewById(R.id.chip_group_duration)
        tvEmpty = view.findViewById(R.id.tv_empty)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        // Load courses from Firebase
        repository.getCourses { courses ->
            requireActivity().runOnUiThread {
                allCourses = courses
                displayCourses(allCourses)
            }
        }

        chipGroupTrade.setOnCheckedStateChangeListener { _, checkedIds ->
            selectedTrade = when {
                checkedIds.contains(R.id.chip_electrician) -> "Electrician"
                checkedIds.contains(R.id.chip_sewing) -> "Sewing"
                checkedIds.contains(R.id.chip_coding) -> "Coding"
                checkedIds.contains(R.id.chip_welding) -> "Welding"
                checkedIds.contains(R.id.chip_plumbing) -> "Plumbing"
                else -> "All"
            }
            filterCourses()
        }

        chipGroupDuration.setOnCheckedStateChangeListener { _, checkedIds ->
            selectedDuration = when {
                checkedIds.contains(R.id.chip_short) -> "Short Term"
                checkedIds.contains(R.id.chip_long) -> "Long Term"
                else -> "All"
            }
            filterCourses()
        }
    }

    private fun filterCourses() {
        var filtered = allCourses
        if (selectedTrade != "All") {
            filtered = filtered.filter { it.trade.equals(selectedTrade, ignoreCase = true) }
        }
        if (selectedDuration != "All") {
            filtered = filtered.filter { it.duration.equals(selectedDuration, ignoreCase = true) }
        }
        displayCourses(filtered)
    }

    private fun displayCourses(courses: List<Course>) {
        if (courses.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            tvEmpty.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
            recyclerView.adapter = CourseAdapter(courses) { course ->
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${course.trainerPhone}")
                }
                startActivity(intent)
            }
        }
    }
}