package com.example.data_tasks.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Query("SELECT * FROM tasks")
    fun observeAll(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks")
    suspend fun getAllOnce(): List<TaskEntity>

    @Upsert
    suspend fun upsertAll(items: List<TaskEntity>)

    @Query("DELETE FROM tasks")
    suspend fun clear()

    @Transaction
    suspend fun replaceAll(items: List<TaskEntity>) {
        clear()
        if (items.isNotEmpty()) upsertAll(items)
    }
}
