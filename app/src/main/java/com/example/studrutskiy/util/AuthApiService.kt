package com.example.studrutskiy.util

import kotlinx.serialization.Serializable
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import kotlinx.serialization.SerialName
import okhttp3.MediaType.Companion.toMediaType

@Serializable
data class LoginRequest(
    @SerialName("college_id") val collegeId: String,
    @SerialName("student_id") val studentId: String
)

@Serializable
data class LoginResponse(
    @SerialName("college_id") val collegeId: String? = null,
    @SerialName("student_id") val studentId: String? = null,
    val firstname: String? = null,
    val lastname: String? = null,
    val avatar: String? = null
)

interface AuthApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}

object NetworkModule {
    private const val BASE_URL = "https://d5dnjgh3l77bbls255e1.laqt4bj7.apigw.yandexcloud.net/"

    private val json = Json { ignoreUnknownKeys = true }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    val apiService: AuthApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(AuthApiService::class.java)
    }
}
