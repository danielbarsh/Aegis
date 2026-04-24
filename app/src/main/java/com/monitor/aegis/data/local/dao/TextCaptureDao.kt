package com.monitor.aegis.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.monitor.aegis.data.local.entities.CapturedTextEntity

@Dao
interface TextCaptureDao {

    @Insert
    suspend fun insertCapturedText(textEvent: CapturedTextEntity)

    @Query("SELECT * FROM captured_texts ORDER BY timestamp DESC")
    fun getAllCapturedTexts(): List<CapturedTextEntity>

    @Query("DELETE FROM captured_texts WHERE timestamp < :threshold")
    suspend fun deleteOldLogs(threshold: Long)
}