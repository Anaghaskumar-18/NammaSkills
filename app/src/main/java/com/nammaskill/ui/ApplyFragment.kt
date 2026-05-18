package com.nammaskill.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import com.google.firebase.database.FirebaseDatabase
import com.nammaskill.R

class ApplyFragment : Fragment() {

    private val database = FirebaseDatabase
        .getInstance("https://nammaskill-36143-default-rtdb.asia-southeast1.firebasedatabase.app")
        .getReference("applications")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_apply, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val etName = view.findViewById<EditText>(R.id.et_name)
        val etAge = view.findViewById<EditText>(R.id.et_age)
        val etPhone = view.findViewById<EditText>(R.id.et_phone)
        val etEducation = view.findViewById<EditText>(R.id.et_education)
        val spinnerCourse = view.findViewById<Spinner>(R.id.spinner_course)
        val btnApply = view.findViewById<Button>(R.id.btn_apply)
        val tvSummary = view.findViewById<TextView>(R.id.tv_summary)
        val cardSummary = view.findViewById<View>(R.id.card_summary)

        val courses = listOf(
            "Select Course",
            "Electrical Wiring & Repair",
            "Sewing & Garment Making",
            "Mobile Repair & Servicing",
            "Welding & Fabrication",
            "Web & App Development",
            "Plumbing & Pipe Fitting"
        )

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, courses)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCourse.adapter = adapter

        // Auto-select course if coming from detail screen
        val selectedCourse = arguments?.getString("selectedCourse") ?: ""
        if (selectedCourse.isNotEmpty()) {
            val index = courses.indexOf(selectedCourse)
            if (index >= 0) spinnerCourse.setSelection(index)
        }

        btnApply.setOnClickListener {
            val name = etName.text.toString().trim()
            val age = etAge.text.toString().trim()
            val phone = etPhone.text.toString().trim()
            val education = etEducation.text.toString().trim()
            val course = spinnerCourse.selectedItem.toString()

            if (name.isEmpty() || age.isEmpty() || phone.isEmpty() || education.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (course == "Select Course") {
                Toast.makeText(requireContext(), "Please select a course", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save to Firebase
            val applicationId = database.push().key ?: return@setOnClickListener
            val application = mapOf(
                "id" to applicationId,
                "name" to name,
                "age" to age,
                "phone" to phone,
                "education" to education,
                "course" to course,
                "timestamp" to System.currentTimeMillis()
            )

            database.child(applicationId).setValue(application)
                .addOnSuccessListener {
                    Toast.makeText(requireContext(), "Application submitted successfully!", Toast.LENGTH_LONG).show()
                }
                .addOnFailureListener {
                    Toast.makeText(requireContext(), "Failed to submit. Try again!", Toast.LENGTH_SHORT).show()
                }

            // Generate Candidate Summary
            val summary = """
                ╔══════════════════════════════╗
                       CANDIDATE SUMMARY        
                ╚══════════════════════════════╝
                
                👤 Name       : $name
                🎂 Age        : $age years
                📞 Phone      : $phone
                🎓 Education  : $education
                📚 Course     : $course
                
                ✅ Application submitted!
                The trainer will call you back
                within 24 hours.
                
                🏛 Namma-Skill | Govt. Program
            """.trimIndent()

            tvSummary.text = summary
            cardSummary.visibility = View.VISIBLE
        }
    }
}