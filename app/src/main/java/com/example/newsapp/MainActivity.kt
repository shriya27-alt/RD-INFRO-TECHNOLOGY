package com.example.newsapp

import android.widget.Toast
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.newsapp.adapter.NewsAdapter
import com.example.newsapp.api.RetrofitClient
import com.example.newsapp.model.NewsResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        fetchNews()
    }

    private fun fetchNews() {

        RetrofitClient.instance.getArticles()
            .enqueue(object : Callback<NewsResponse> {

                override fun onResponse(
                    call: Call<NewsResponse>,
                    response: Response<NewsResponse>
                ) {

                    println("Response Code: ${response.code()}")
                    println(response.errorBody()?.string())


                    if (response.isSuccessful) {

                        val newsList =
                            response.body()?.results ?: emptyList()

                        recyclerView.adapter =
                            NewsAdapter(newsList)
                        Toast.makeText(
                            this@MainActivity,
                            "News Loaded Successfully",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onFailure(
                    call: Call<NewsResponse>,
                    t: Throwable
                ) {
                    println("ERROR: ${t.message}")

                    Toast.makeText(
                        this@MainActivity,
                        "Failed to load news",
                        Toast.LENGTH_SHORT
                    ).show()

                    t.printStackTrace()
                }

                })
            }
        
    }

