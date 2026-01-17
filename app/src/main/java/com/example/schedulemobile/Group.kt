package com.example.schedulemobile.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Group(
    @SerialName("id")
    val id: Int? = null,

    @SerialName("name")
    val name: String? = null
)
