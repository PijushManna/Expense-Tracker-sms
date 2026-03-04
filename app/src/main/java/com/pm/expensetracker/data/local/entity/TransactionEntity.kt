package com.pm.expensetracker.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class TransactionEntity(

    @PrimaryKey
    val id: String, // unique hash

    val amount: Double,
    val type: String,
    val merchant: String?,
    val category: String,
    val sender: String,
    val date: Long,
    val rawSms: String
)