package com.pm.expensetracker.data.models

data class Transaction(
    val amount: Double,
    val type: TransactionType,
    val merchant: String?,
    val sender: String,
    val date: Long,
    val rawSms: String
)