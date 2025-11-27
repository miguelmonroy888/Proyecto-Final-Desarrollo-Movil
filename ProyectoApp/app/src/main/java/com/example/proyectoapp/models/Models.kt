package com.example.proyectoapp.models

import com.google.gson.annotations.SerializedName

// Lo que enviamos para registrar
data class RegisterRequest(
    val nombre: String,
    val edad: Int,
    val email: String,
    val password: String,
    @SerializedName("foto_perfil") val fotoPerfil: String // Base64
)

// Respuesta del registro
data class RegisterResponse(
    val message: String,
    val userId: Int
)

// Lo que enviamos para Login
data class LoginRequest(
    val email: String,
    val password: String
)

// Respuesta del Login (User objeto anidado)
data class LoginResponse(
    val message: String,
    val user: UserShort?
)

data class UserShort(
    val id: Int,
    val nombre: String
)

// Para ver el perfil completo
data class UserProfile(
    val id: Int,
    val nombre: String,
    val edad: Int,
    val email: String,
    @SerializedName("foto_perfil") val fotoPerfil: String?
)