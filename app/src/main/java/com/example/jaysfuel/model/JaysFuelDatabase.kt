package com.example.jaysfuel.model

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/**
 * Room database that stores redeemed rewards and points refills.
 */
@Database(
    entities = [RedeemedRewardEntity::class, PointsUpdateEntity::class],
    version = 2,
    exportSchema = false
)
abstract class JaysFuelDatabase : RoomDatabase() {

    abstract fun rewardHistoryDao(): RewardHistoryDao
    abstract fun pointsUpdateDao(): PointsUpdateDao

    companion object {
        @Volatile
        private var INSTANCE: JaysFuelDatabase? = null

        fun getInstance(context: Context): JaysFuelDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    JaysFuelDatabase::class.java,
                    "jays_fuel.db"
                ).addMigrations(MIGRATION_1_2)
                    .build().also { INSTANCE = it }
            }
        }
    }
}

// Migration from version 1 to 2: create the points_updates table
private val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("""
            CREATE TABLE IF NOT EXISTS `points_updates` (
                `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                `pointsAdded` INTEGER NOT NULL,
                `timestamp` INTEGER NOT NULL DEFAULT (strftime('%s', 'now'))
            )
        """.trimIndent())
    }
}