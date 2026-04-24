package com.monitor.aegis.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.monitor.aegis.data.local.entities.SensitiveKeywordEntity


@Dao
interface KeywordDao {
    @Insert
    suspend fun insertKeyword(keyword: SensitiveKeywordEntity)

    @Query("SELECT * FROM sensitive_keywords")
    fun getAllKeywords(): List<SensitiveKeywordEntity>

    @Delete
    suspend fun deleteKeyword(keyword: SensitiveKeywordEntity)
}