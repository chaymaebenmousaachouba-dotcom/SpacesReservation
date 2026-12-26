package com.example.spacebooking.model

data class Booking(
    val id: Int,
    val spaceId: Int,
    val spaceName: String,
    val hour: String,
    val userName: String,
    val attendees: Int
)