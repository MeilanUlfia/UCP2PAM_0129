package com.example.ucp2pam.apiservice

import com.example.ucp2pam.modeldata.LoginRequest
import com.example.ucp2pam.modeldata.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

// Endpoint autentikasi
interface ServiceApiAuth {

    // Login, menghasilkan token JWT
    @POST("auth/login")
    suspend fun login(@Body loginRequest: LoginRequest): Response<LoginResponse>
}