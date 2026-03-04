package com.pm.expensetracker.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.pm.expensetracker.data.local.dao.TransactionDao
import com.pm.expensetracker.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
}