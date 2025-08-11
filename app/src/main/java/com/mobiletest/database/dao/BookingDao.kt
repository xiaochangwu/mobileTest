package com.mobiletest.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.mobiletest.database.entity.BookingEntity

@Dao
interface BookingDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(booking: BookingEntity)

    @Query("SELECT * FROM bookings WHERE shipReference = :reference")
    suspend fun getBooking(reference: String): BookingEntity?

    @Query("DELETE FROM bookings WHERE shipReference = :reference")
    suspend fun deleteBooking(reference: String)
}