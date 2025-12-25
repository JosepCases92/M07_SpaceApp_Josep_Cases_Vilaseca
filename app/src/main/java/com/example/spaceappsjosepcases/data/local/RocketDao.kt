package com.example.spaceappsjosepcases.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface RocketDao {

    @Query("SELECT * FROM rockets")
    suspend fun getAllRockets(): List<RocketEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(rockets: List<RocketEntity>)

    @Query("DELETE FROM rockets")
    suspend fun clearAll()
}
