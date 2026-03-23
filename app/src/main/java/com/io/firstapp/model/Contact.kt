package com.io.firstapp.model

import kotlinx.serialization.Serializable

@Serializable
data class Contact(
    val id: Int?,
    val name: String?,
    val email: String?,
    val phone: String?,
    val address: String?
)