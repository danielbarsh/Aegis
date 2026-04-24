package com.monitor.aegis.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "captured_texts")
data class CapturedTextEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val textContent: String,
    val packageName: String,
    val timestamp: Long,
    val isSensitive: Boolean
)