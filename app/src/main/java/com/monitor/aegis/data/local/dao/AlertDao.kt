package com.monitor.aegis.data.local.dao
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.monitor.aegis.data.local.entities.AlertEntity

@Dao
interface AlertDao {
    @Insert
    suspend fun insertAlert(alert: AlertEntity)

    @Query("SELECT * FROM alerts WHERE wasSent = 0")
    fun getPendingAlerts(): List<AlertEntity>

    @Update
    suspend fun updateAlert(alert: AlertEntity)
}