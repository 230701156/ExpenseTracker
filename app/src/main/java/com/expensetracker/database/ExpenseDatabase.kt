package com.expensetracker.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.expensetracker.model.ExpenseEntity

/**
 * ExpenseDatabase is the main Room database class.
 *
 * It acts as the main access point to the persisted data.
 * We use the Singleton pattern so only ONE instance exists throughout the app.
 *
 * @Database annotation lists all entities (tables) and the database version.
 * Increment version when you change the schema.
 */
@Database(
    entities = [ExpenseEntity::class],
    version = 1,
    exportSchema = false  // Set to true in production to export schema for migrations
)
abstract class ExpenseDatabase : RoomDatabase() {

    /** Returns the DAO for expense operations. */
    abstract fun expenseDao(): ExpenseDao

    companion object {

        // @Volatile ensures the INSTANCE value is always up-to-date across all threads.
        @Volatile
        private var INSTANCE: ExpenseDatabase? = null

        /**
         * Returns the singleton instance of ExpenseDatabase.
         * Creates it if it doesn't exist yet (thread-safe).
         *
         * @param context Application context (use applicationContext to avoid memory leaks)
         */
        fun getDatabase(context: Context): ExpenseDatabase {
            // If INSTANCE is not null, return it. Otherwise, create a new database.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ExpenseDatabase::class.java,
                    "expense_tracker_database"   // Database file name
                )
                    .fallbackToDestructiveMigration() // Clears DB on version upgrade (dev only)
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
