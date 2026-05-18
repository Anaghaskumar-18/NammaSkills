package com.nammaskill.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import com.nammaskill.R

class CenterMapFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_center_map, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Open Google Maps to find nearest skill center
        view.findViewById<Button>(R.id.btn_find_center).setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("geo:0,0?q=government+skill+development+center+near+me")
            }
            startActivity(intent)
        }

        view.findViewById<Button>(R.id.btn_rajajinagar).setOnClickListener {
            openMap("Govt Skill Center Rajajinagar Bangalore")
        }
        view.findViewById<Button>(R.id.btn_malleshwaram).setOnClickListener {
            openMap("Govt Skill Center Malleshwaram Bangalore")
        }
        view.findViewById<Button>(R.id.btn_koramangala).setOnClickListener {
            openMap("Govt Skill Center Koramangala Bangalore")
        }
        view.findViewById<Button>(R.id.btn_whitefield).setOnClickListener {
            openMap("Govt Skill Center Whitefield Bangalore")
        }
    }

    private fun openMap(query: String) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse("geo:0,0?q=${Uri.encode(query)}")
        }
        startActivity(intent)
    }
}
