package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TestDao {
    @Query("SELECT * FROM saved_tests ORDER BY generatedAt DESC")
    fun getAllTests(): Flow<List<SavedTestEntity>>

    @Query("SELECT * FROM saved_tests WHERE id = :id LIMIT 1")
    suspend fun getTestById(id: String): SavedTestEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTest(test: SavedTestEntity)

    @Query("DELETE FROM saved_tests WHERE id = :id")
    suspend fun deleteTestById(id: String)

    @Query("DELETE FROM saved_tests")
    suspend fun deleteAllTests()
}
