package com.example.flowerlanguages

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FlowerDao {

    @Insert
    fun insertAll(flower: Flower)

    @Delete
    fun delete(flower: Flower)

    @Query("SELECT * FROM Flower")
    fun getAll(): List<Flower>

    @Query("SELECT * FROM Flower where flowerID IN (:flowerIds)")
    fun getAllByIDs(flowerIds: IntArray): List<Flower>
}