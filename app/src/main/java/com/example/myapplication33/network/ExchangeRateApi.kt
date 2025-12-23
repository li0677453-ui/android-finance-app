package com.example.myapplication33.network // ⚠️ 保留你的包名

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

// 1. 定义接口地址
// 我们使用免费的 API：https://api.exchangerate-api.com/v4/latest/CNY
interface RateService {
    @GET("v4/latest/CNY")
    suspend fun getRates(): RateResponse
}

// 2. 定义返回的数据结构
data class RateResponse(
    val date: String,
    val rates: Map<String, Double> // 比如 {"USD": 0.14, "EUR": 0.13}
)

// 3. 创建 Retrofit 单例
object NetworkClient {
    private const val BASE_URL = "https://api.exchangerate-api.com/"

    val api: RateService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(RateService::class.java)
    }
}