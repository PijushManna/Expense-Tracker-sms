package com.pm.expensetracker.data.models

data class SmsMessage(
    val address: String,
    val body: String,
    val date: Long
)