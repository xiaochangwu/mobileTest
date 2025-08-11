package com.mobiletest.request

import android.content.Context
import com.google.gson.Gson
import com.mobiletest.response.BookingResponse
import kotlinx.coroutines.delay
import java.io.InputStreamReader

class BookingService(private val context: Context) {

    // 模拟网络请求获取数据
    suspend fun fetchBookingData(): BookingResponse {
        // 模拟网络延迟
        delay(1000)

        // 从 assets 读取 JSON 文件
        val inputStream = context.assets.open("booking.json")
        val json = InputStreamReader(inputStream).readText()

        return Gson().fromJson(json, BookingResponse::class.java)
    }
}