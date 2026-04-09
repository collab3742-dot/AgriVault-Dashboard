package com.example.agrivault.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface AgriculturalCategoryDao {
    @Insert
    suspend fun insertCategory(category: AgriculturalCategory)

    @Query("SELECT * FROM agricultural_categories")
    suspend fun getAllCategories(): List<AgriculturalCategory>
}
