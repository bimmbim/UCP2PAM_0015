package com.example.ucp2pam.data.repository

import com.google.gson.Gson
import com.example.ucp2pam.data.local.TokenManager
import com.example.ucp2pam.data.model.*
import com.example.ucp2pam.data.remote.RetrofitClient
import retrofit2.Response
import java.io.IOException

sealed class ApiResult<out T> {
    data class Success<T>(val data: T) : ApiResult<T>()
    data class Error(val message: String, val unauthorized: Boolean = false) : ApiResult<Nothing>()
}

class TernakRepository(private val tokenManager: TokenManager) {

    private val api = RetrofitClient.create(tokenManager)
    private val gson = Gson()

    private suspend fun <T> safeCall(block: suspend () -> Response<T>): ApiResult<T> {
        return try {
            val response = block()
            if (response.isSuccessful) {
                val body = response.body()
                if (body != null) ApiResult.Success(body)
                else ApiResult.Error("Respons server kosong")
            } else {
                ApiResult.Error(
                    parseError(response),
                    unauthorized = response.code() == 401 || response.code() == 403
                )
            }
        } catch (e: IOException) {
            ApiResult.Error("Gagal: ${e.javaClass.simpleName} - ${e.message}")
        } catch (e: Exception) {
            ApiResult.Error(e.message ?: "Terjadi kesalahan tidak diketahui")
        }
    }

    private fun parseError(response: Response<*>): String {
        return try {
            val raw = response.errorBody()?.string()
            val err = gson.fromJson(raw, ErrorBody::class.java)
            val detail = err?.errors?.mapNotNull { it.msg }?.joinToString("\n")
            when {
                !detail.isNullOrBlank() -> detail
                !err?.message.isNullOrBlank() -> err?.message!!
                else -> "Error ${response.code()}"
            }
        } catch (e: Exception) {
            "Error ${response.code()}"
        }
    }

    suspend fun login(email: String, password: String): ApiResult<LoginResponse> {
        val result = safeCall { api.login(LoginRequest(email, password)) }
        if (result is ApiResult.Success) {
            val token = result.data.token
            if (token.isNullOrEmpty()) return ApiResult.Error("Token tidak diterima dari server")
            tokenManager.save(token, result.data.user?.username ?: "")
        }
        return result
    }

    suspend fun register(username: String, email: String, password: String) =
        safeCall { api.register(RegisterRequest(username, email, password)) }

    suspend fun getHewan(search: String?) = safeCall { api.getHewan(search) }

    suspend fun getHewanById(id: Int) = safeCall { api.getHewanById(id) }

    suspend fun createHewan(req: HewanRequest) = safeCall { api.createHewan(req) }

    suspend fun updateHewan(id: Int, req: HewanRequest) = safeCall { api.updateHewan(id, req) }

    suspend fun deleteHewan(id: Int) = safeCall { api.deleteHewan(id) }
}

