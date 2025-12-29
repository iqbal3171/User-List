package com.example.userlist.data.remote

import com.example.userlist.data.model.UserResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("users")
    fun getListUsers(): Call<UserResponse>
}
