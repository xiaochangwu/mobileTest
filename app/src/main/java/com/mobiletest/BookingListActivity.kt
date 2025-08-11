package com.mobiletest

import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mobiletest.adapter.BookingAdapter
import com.mobiletest.database.AppDatabase
import com.mobiletest.manager.BookingDataManager
import com.mobiletest.viewmodel.BookingViewModel

class BookingListActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val adapter = BookingAdapter()

    private val viewModel: BookingViewModel by viewModels {
        val database = AppDatabase.getInstance(applicationContext)
        BookingViewModelFactory(BookingDataManager(applicationContext, database))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_list)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        setupObservers()
    }

    override fun onResume() {
        super.onResume()
        // 每次页面出现时加载数据
        viewModel.loadData()
    }

    private fun setupObservers() {
        viewModel.bookingData.observe(this) { booking ->
            booking?.let {
                // 打印数据到控制台
                Log.d("BookingData", "Received booking data: $it")
                adapter
                adapter.submitList(it.segments)
            }
        }

        viewModel.loadingState.observe(this) { state ->
            when (state) {
                is BookingDataManager.LoadingState.Error -> {
                    Log.e("BookingData", "Error: ${state.message}")
                    // 处理错误状态
                }
                else -> { /* 处理其他状态 */ }
            }
        }
    }
}

// ViewModel 工厂
class BookingViewModelFactory(
    private val dataManager: BookingDataManager
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return BookingViewModel(dataManager) as T
    }
}