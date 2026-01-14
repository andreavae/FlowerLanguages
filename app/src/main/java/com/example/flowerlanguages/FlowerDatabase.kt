package com.example.flowerlanguages

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Flower::class],
    version = 1
)
abstract class FlowerDatabase : RoomDatabase() {
    abstract fun flowerDAO(): FlowerDao
}
