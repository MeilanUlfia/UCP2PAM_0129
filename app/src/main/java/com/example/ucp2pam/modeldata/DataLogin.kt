package com.example.ucp2pam.modeldata

import kotlinx.serialization.Serializable

// Data yang dikirim saat login
@Serializable
data class LoginRequest(
    val email: String,
    val password: String
)

// Response login berhasil: { message, token, user }
@Serializable
data class LoginResponse(
    val message: String,
    val token: String = "",
    val user: DataUser? = null
)

// Data user yang login
@Serializable
data class DataUser(
    val id: String,
    val username: String
)

// Response error dari backend: { message }
@Serializable
data class PesanError(
    val message: String = ""
)