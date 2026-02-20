package com.example.lab4

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import kotlinx.serialization.json.Json
import okhttp3.Headers

private const val TAG = "MainActivity"
private val CAMPGROUND_URL = "https://developer.nps.gov/api/v1/campgrounds?api_key=${BuildConfig.PARKS_API_KEY}"

class MainActivity : AppCompatActivity() {
    private lateinit var campgroundRecyclerView: RecyclerView
    private val campgrounds = mutableListOf<Campground>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        campgroundRecyclerView = findViewById(R.id.campground_recycler_view)
        val adapter = CampgroundAdapter(campgrounds) { campground ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("CAMPGROUND_EXTRA", campground)
            startActivity(intent)
        }
        campgroundRecyclerView.adapter = adapter
        campgroundRecyclerView.layoutManager = LinearLayoutManager(this)

        val client = AsyncHttpClient()
        client.get(CAMPGROUND_URL, object : JsonHttpResponseHandler() {
            override fun onFailure(
                statusCode: Int,
                headers: Headers?,
                response: String?,
                throwable: Throwable?
            ) {
                Log.e(TAG, "Failed to fetch campgrounds: $statusCode")
            }

            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                Log.i(TAG, "Successfully fetched campgrounds")
                try {
                    val parsedJson = Json { ignoreUnknownKeys = true }.decodeFromString(
                        CampgroundResponse.serializer(),
                        json.jsonObject.toString()
                    )
                    parsedJson.campgrounds?.let {
                        campgrounds.addAll(it)
                        adapter.notifyDataSetChanged()
                    }
                } catch (e: Exception) {
                    Log.e(TAG, "Exception parsing JSON", e)
                }
            }
        })
    }
}