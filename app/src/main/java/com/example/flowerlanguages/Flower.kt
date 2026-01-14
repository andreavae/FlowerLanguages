package com.example.flowerlanguages

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "flower")
data class Flower(

    @PrimaryKey(autoGenerate = true)
    val flowerID: Int,

    @ColumnInfo(name = "polish_name")
    val polishName: String?,

    @ColumnInfo(name = "english_name")
    val englishName: String?,

    @ColumnInfo(name = "italian_name")
    val italianName: String?
) {
    constructor(polishName: String?, englishName: String?, italianName: String?):
            this(0, polishName, englishName, italianName)
}
