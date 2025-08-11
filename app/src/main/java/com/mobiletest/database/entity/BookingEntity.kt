package com.mobiletest.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey val shipReference: String,
    val data: String, // 存储 JSON 字符串
    val timestamp: Long, // 最后更新时间
    val expiryTime: Long // 数据过期时间
)