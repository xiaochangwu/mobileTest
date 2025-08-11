package com.mobiletest.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mobiletest.manager.BookingDataManager
import kotlinx.coroutines.launch

class BookingViewModel(
    private val dataManager: BookingDataManager
) : ViewModel() {

    val bookingData = dataManager.bookingData
    val loadingState = dataManager.loadingState

    fun loadData(forceRefresh: Boolean = false) {
        viewModelScope.launch {
            dataManager.loadBookingData(forceRefresh = forceRefresh)
        }
    }
}