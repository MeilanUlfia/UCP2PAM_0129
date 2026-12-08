package com.example.ucp2pam.repositori

import com.example.ucp2pam.apiservice.ServiceApiAuth
import com.example.ucp2pam.modeldata.LoginRequest
import com.example.ucp2pam.modeldata.LoginResponse
import retrofit2.Response

interface RepositoryAuth {
    suspend fun login(email: String, password: String): Response<LoginResponse>
}

class JaringanRepositoryAuth(
    private val serviceApiAuth: ServiceApiAuth,
    private val sesiLogin: SesiLogin
) : RepositoryAuth {

    override suspend fun login(email: String, password: String): Response<LoginResponse> {
        val respon = serviceApiAuth.login(LoginRequest(email = email, password = password))

        // Simpan token jika login berhasil
        if (respon.isSuccessful) {
            sesiLogin.token = respon.body()?.token ?: ""
        }
        return respon
    }
}