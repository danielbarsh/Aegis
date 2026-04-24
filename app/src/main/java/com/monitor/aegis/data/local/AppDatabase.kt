package com.monitor.aegis.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.monitor.aegis.data.local.dao.TextCaptureDao
import com.monitor.aegis.data.local.dao.KeywordDao
import com.monitor.aegis.data.local.dao.AlertDao
import com.monitor.aegis.data.local.entities.CapturedTextEntity
import com.monitor.aegis.data.local.entities.SensitiveKeywordEntity
import com.monitor.aegis.data.local.entities.AlertEntity

@Database(
    entities = [
        CapturedTextEntity::class,
        SensitiveKeywordEntity::class,
        AlertEntity::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun textCaptureDao(): TextCaptureDao
    abstract fun keywordDao(): KeywordDao
    abstract fun alertDao(): AlertDao
}