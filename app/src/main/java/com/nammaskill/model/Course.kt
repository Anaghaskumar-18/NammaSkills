package com.nammaskill.model

data class Course(
    val id: String = "",
    val title: String = "",
    val trade: String = "",
    val center: String = "",
    val location: String = "",
    val duration: String = "",
    val isShortTerm: Boolean = true,
    val eligibility: String = "",
    val startDate: String = "",
    val hasJobGuarantee: Boolean = false,
    val trainerPhone: String = "",
    val successStories: List<String> = emptyList(),
    val availableSeats: Int = 20,
    val imageUrl: String = ""
)