package com.example.userlist.data.model

data class UserResponse(
    val users: List<User>
)

data class User(
    val id: Int,
    val email: String,
    val firstName: String,
    val lastName: String,
    val image: String
)

