package com.example.retrofitnewsdemo

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.retrofitnewsdemo.ApiClient.retrofit
import com.example.retrofitnewsdemo.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
    private lateinit var newsAdapter: NewsAdapter
    private val newsList = ArrayList<NewsItem>()
    private val apikey =
            "JKwK8RuZDT1MDgy3EgiFMkmVom9fOMCYd3zvuX0CpRq2pk3l"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.rvNews.layoutManager = LinearLayoutManager(this)
        newsAdapter = NewsAdapter(newsList)
        binding.rvNews.adapter = newsAdapter
        binding.btnSearch.setOnClickListener {
            fetchNewsFromServer()
        }
    }

    fun fetchNewsFromServer() {
        with(binding) {
            val keywords: String = etKeywords.text.toString().trim()
            if (keywords.isEmpty()) {
                Toast.makeText(
                    this@MainActivity,
                    "Please enter the text",
                    Toast.LENGTH_LONG
                ).show()
                return

            }
            val call: Call<NewsSearchResponse> = apiService.getNews(keywords, apikey)
            call.enqueue(object : Callback<NewsSearchResponse> {
                override fun onResponse(
                    call: Call<NewsSearchResponse>,
                    response: Response<NewsSearchResponse>
                ) {
                    if (!response.isSuccessful) {
                        val errorText=response.errorBody()?.string()
                        Toast.makeText(
                            this@MainActivity,
                            "Code: ${response.code()}",
                            Toast.LENGTH_LONG
                        ).show()
                        Log.e("API ERROR","Code: ${response.code()}")
                        Log.e("API ERROR", "Message: ${response.message()} ")
                        Log.e("API ERROR", "ErrorBody: $errorText")
                        return
                    }
                    val newsResponse: NewsSearchResponse? = response.body()
                    if (newsResponse==null || newsResponse.status != "ok") {
                        Toast.makeText(
                            this@MainActivity,
                            "Invalid response from the server",
                            Toast.LENGTH_LONG
                        ).show()
                        return

                    }
                    newsList.clear()
                    newsList.addAll(newsResponse.news)
                    newsAdapter.notifyDataSetChanged()
                    Toast.makeText(
                        this@MainActivity,
                        "News loaded successfully",
                        Toast.LENGTH_LONG
                    ).show()


                }

                override fun onFailure(call: Call<NewsSearchResponse>, t: Throwable) {
                    Toast.makeText(
                        this@MainActivity,
                        "Error is ${t.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
            })
        }

    }
}