package com.example.ucp2pam.data.model

data class LoginRequest(val email: String, val password: String)

data class RegisterRequest(val username: String, val email: String, val password: String)

data class UserDto(val id: String? = null, val username: String? = null)

data class LoginResponse(val message: String?, val token: String?, val user: UserDto?)

data class RegisterResponse(val message: String?, val data: UserDto?)

data class Hewan(
    val id: Int,
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

data class HewanRequest(
    val nama: String,
    val jenis: String,
    val tanggal_lahir: String?,
    val harga: Int,
    val status: String
)

data class ApiResponse<T>(val success: Boolean?, val message: String?, val data: T?)

data class ValidationError(val msg: String?, val path: String?)

data class ErrorBody(val message: String?, val errors: List<ValidationError>?)

