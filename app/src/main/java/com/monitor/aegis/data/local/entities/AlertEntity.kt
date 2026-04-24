package com.monitor.aegis.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "alerts")
data class AlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val alertMessage: String,
    val timestamp: Long,
    val wasSent: Boolean = false   // האם כבר דיווחנו להורה על זה?
)