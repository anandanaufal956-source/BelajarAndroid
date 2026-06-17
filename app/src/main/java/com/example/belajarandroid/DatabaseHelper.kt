package com.example.belajarandroid

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [User::class],
    version = 1,
    exportSchema = false
)
abstract class DatabaseHelper : RoomDatabase (){
    abstract fun userDao(): UserDao
    companion object{
        @Volatile
        private var INSTANCE: DatabaseHelper? = null
        fun getDatabase(context: Context): DatabaseHelper{
            return INSTANCE ?:synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseHelper::class.java,
                    "AplikasiLogin"

                ).build()
                INSTANCE = instance
                instance
            }

        }
    }
}