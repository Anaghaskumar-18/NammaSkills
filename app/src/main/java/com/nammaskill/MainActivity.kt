package com.nammaskill

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.nammaskill.ui.CourseFinderFragment
import com.nammaskill.ui.CenterMapFragment
import com.nammaskill.ui.ApplyFragment

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Check if coming from CourseDetailActivity
        val openTab = intent.getIntExtra("openTab", 0)
        val selectedCourse = intent.getStringExtra("selectedCourse") ?: ""

        if (openTab == 2) {
            // Open Apply tab with selected course
            bottomNav.selectedItemId = R.id.nav_apply
            val applyFragment = ApplyFragment()
            val bundle = Bundle()
            bundle.putString("selectedCourse", selectedCourse)
            applyFragment.arguments = bundle
            loadFragment(applyFragment)
        } else {
            loadFragment(CourseFinderFragment())
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_courses -> loadFragment(CourseFinderFragment())
                R.id.nav_map -> loadFragment(CenterMapFragment())
                R.id.nav_apply -> loadFragment(ApplyFragment())
            }
            true
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}