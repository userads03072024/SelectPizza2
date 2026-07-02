package com.selectpizza.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.selectpizza.data.local.entity.PizzaEntity
import com.selectpizza.data.local.entity.VariantEntity

@Database(
    entities = [PizzaEntity::class, VariantEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class PizzaDatabase : RoomDatabase() {
    abstract fun pizzaDao(): PizzaDao

    companion object {
        fun create(context: Context): PizzaDatabase =
            Room.databaseBuilder(context, PizzaDatabase::class.java, "pizzas.db")
                .fallbackToDestructiveMigration()
                .build()
    }
}
