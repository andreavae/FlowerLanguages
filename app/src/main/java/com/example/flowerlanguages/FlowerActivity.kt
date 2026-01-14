package com.example.flowerlanguages

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.room.Room

class FlowerActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = buildFlowerDatabase()
        val flowerDAO = getFlowerDAO(db)

        addFlower("Tulipan", "Tulip", "Tulipano", flowerDAO)
        addFlower("Slonecznik", "Sunflower", "Girasole", flowerDAO)
        addFlower("Fiolek", "Violet", "Violetta", flowerDAO)


    }

    private fun addFlower(
        polishName: String?,
        englishName: String?,
        italianName: String?,
        flowerDAO: FlowerDao
    ) {
        val flower = Flower(
            polishName = polishName,
            englishName = englishName,
            italianName = italianName
        )
        flowerDAO.insertAll(flower)
        listAllFlowers(flowerDAO)
    }

    private fun listAllFlowers(flowerDAO: FlowerDao) {
        val flowers: List<Flower> = flowerDAO.getAll()
        for (flower in flowers) {
            Log.i(
                "FlowerApp",
                flower.toString()
            )
        }
    }

    private fun getFlowerDAO(db: FlowerDatabase): FlowerDao {
        val flowerDAO = db.flowerDAO()
        return flowerDAO
    }

    private fun buildFlowerDatabase(): FlowerDatabase {
        val db = Room.databaseBuilder(
            applicationContext, FlowerDatabase::class.java, "flowers"
        )
            .allowMainThreadQueries()
            .build()
        return db
    }
}
