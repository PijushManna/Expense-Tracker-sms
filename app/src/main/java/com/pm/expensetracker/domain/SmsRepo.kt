package com.pm.expensetracker.domain

import com.pm.expensetracker.data.models.SmsMessage

interface SmsRepo {
    fun getAllSms(): List<SmsMessage>
}