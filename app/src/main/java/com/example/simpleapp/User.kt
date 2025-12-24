package com.example.simpleapp

data class User(
    val id: Int = 0,
    val email: String,
    val username: String,
    val passwordHash: String
)
