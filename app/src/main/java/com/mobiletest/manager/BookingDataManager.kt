package com.mobiletest.manager

import android.content.Context
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.google.gson.Gson
import com.mobiletest.database.AppDatabase
import com.mobiletest.database.entity.BookingEntity
import com.mobiletest.request.BookingService
import com.mobiletest.response.BookingResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.util.*

class BookingDataManager(
    private val context: Context,
    private val database: AppDatabase
) {
    private val dao = database.bookingDao()
    private val service = BookingService(context)
    private val gson = Gson()

    private val _bookingData = MutableLiveData<BookingResponse?>()
    val bookingData: LiveData<BookingResponse?> = _bookingData

    private val _loadingState = MutableLiveData<LoadingState>()
    val loadingState: LiveData<LoadingState> = _loadingState

    sealed class LoadingState {
        object Loading : LoadingState()
        object Success : LoadingState()
        data class Error(val message: String) : LoadingState()
    }

    // 获取数据（带缓存逻辑）
    fun loadBookingData(reference: String = "ABCDEF", forceRefresh: Boolean = false) {
        _loadingState.value = LoadingState.Loading

        CoroutineScope(Dispatchers.IO).launch {
            try {
                // 检查本地缓存
                val cachedData = dao.getBooking(reference)
                val currentTime = Date().time / 1000 // 当前时间戳（秒）

                // 使用缓存条件：非强制刷新且缓存未过期
                if (!forceRefresh && cachedData != null && currentTime < cachedData.expiryTime) {
                    val booking = gson.fromJson(cachedData.data, BookingResponse::class.java)
                    _bookingData.postValue(booking)
                    _loadingState.postValue(LoadingState.Success)
                    return@launch
                }

                // 从服务层获取新数据
                val newData = service.fetchBookingData()

                // 更新缓存
                val entity = BookingEntity(
                    shipReference = newData.shipReference,
                    data = gson.toJson(newData),
                    timestamp = System.currentTimeMillis(),
                    expiryTime = newData.expiryTime
                )
                dao.insert(entity)

                // 更新 LiveData
                _bookingData.postValue(newData)
                _loadingState.postValue(LoadingState.Success)
            } catch (e: Exception) {
                // 错误处理：尝试使用过期缓存
                val cachedData = dao.getBooking(reference)
                if (cachedData != null) {
                    val booking = gson.fromJson(cachedData.data, BookingResponse::class.java)
                    _bookingData.postValue(booking)
                    _loadingState.postValue(LoadingState.Success)
                } else {
                    _bookingData.postValue(null)
                    _loadingState.postValue(LoadingState.Error("加载失败: ${e.message}"))
                }
            }
        }
    }
}