package com.example.schedulemobile.data

import android.util.Log
import com.example.schedulemobile.data.model.Group
import com.example.schedulemobile.data.model.ScheduleItem
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ScheduleRepository {

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    private val client = HttpClient {
        install(ContentNegotiation) {
            json(json)
        }
    }

    private val baseUrl = "http://10.0.2.2:5000/api/schedule"

    suspend fun getGroups(): List<Group> {
        val response = client.get("$baseUrl/groups")
        val raw = response.bodyAsText()
        Log.d("API", "groups raw = $raw")
        return response.body()
    }

    suspend fun getSchedule(groupId: Int): List<ScheduleItem> {
        return client.get("$baseUrl/group/$groupId").body()
    }
}
