package com.example.myapplication33.network // ⚠️ 这一行保留你自己的包名

import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST
import retrofit2.http.Query

// =================== 代码解析 ===================

// 1. 定义接口 (BaiduApiService)
//    这里定义了两个函数，对应百度AI的两个功能。
interface BaiduApiService {

    // 功能一：获取 Access Token
    // 每次请求前，都要先用 API Key 和 Secret Key 换一个临时通行证 (Token)。
    // @POST("oauth/2.0/token") -> 告诉 Retrofit 这是向这个地址发送 POST 请求。
    @POST("oauth/2.0/token")
    fun getAccessToken(
        @Query("grant_type") grantType: String = "client_credentials",
        @Query("client_id") clientId: String,     // 你的 API Key
        @Query("client_secret") clientSecret: String // 你的 Secret Key
    ): Call<TokenResponse> // 告诉 Retrofit，返回的数据格式是 TokenResponse

    // 功能二：发送图片进行识别
    // @FormUrlEncoded -> 表示请求体是表单格式。
    // @POST("rest/2.0/ocr/v1/general_basic") -> 识别文字的接口地址。
    @FormUrlEncoded
    @POST("rest/2.0/ocr/v1/general_basic")
    fun recognizeText(
        @Query("access_token") token: String, // 把上一步获取的 Token 传进去
        @Field("image") imageBase64: String   // 把图片转成 Base64 字符串传进去
    ): Call<OcrResponse> // 返回的数据格式是 OcrResponse
}

// 2. 定义数据类 (Data Class)
//    用来告诉 Gson (一个解析工具) 如何解析百度返回的 JSON 字符串。

// 用来接收 Token
data class TokenResponse(val access_token: String?)

// 用来接收识别结果
data class OcrResponse(val words_result: List<Word>?)
data class Word(val words: String)

// 3. 创建网络单例 (BaiduNetwork)
//    这是一个全局唯一的对象，用来创建和管理网络请求。
object BaiduNetwork {
    // 百度AI服务器的根地址
    private const val BASE_URL = "https://aip.baidubce.com/"

    // 使用 lazy 懒加载模式创建 Retrofit 实例
    val api: BaiduApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL) // 设置根地址
            .addConverterFactory(GsonConverterFactory.create()) // 设置用 Gson 解析 JSON
            .build()
            .create(BaiduApiService::class.java) // 创建我们上面定义的接口实例
    }
}