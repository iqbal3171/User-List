package com.example.userlist

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.userlist.data.model.User
import com.example.userlist.data.model.UserResponse
import com.example.userlist.data.remote.ApiConfig
import com.example.userlist.ui.adapter.UserAdapter
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var rvUser: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var userAdapter: UserAdapter
    private val listUser = ArrayList<User>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // init view
        rvUser = findViewById(R.id.rvUser)
        progressBar = findViewById(R.id.progressBar)

        // setup adapter + click
        userAdapter = UserAdapter(listUser) { user ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("name", "${user.firstName} ${user.lastName}")
            intent.putExtra("email", user.email)
            intent.putExtra("image", user.image)
            startActivity(intent)
        }


        rvUser.layoutManager = LinearLayoutManager(this)
        rvUser.adapter = userAdapter

        // call api
        getDataFromApi()
    }

    private fun getDataFromApi() {
        progressBar.visibility = View.VISIBLE

        val client = ApiConfig.getApiService().getListUsers()
        client.enqueue(object : Callback<UserResponse> {

            override fun onResponse(
                call: Call<UserResponse>,
                response: Response<UserResponse>
            ) {
                progressBar.visibility = View.GONE
                Log.d("API", "Response code: ${response.code()}")

                if (response.isSuccessful) {
                    response.body()?.let {
                        userAdapter.setData(it.users)
                    }
                } else {
                    Log.e("API", "Gagal: ${response.message()}")
                }
            }

            override fun onFailure(call: Call<UserResponse>, t: Throwable) {
                progressBar.visibility = View.GONE
                Toast.makeText(
                    this@MainActivity,
                    "Gagal koneksi: ${t.message}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}
