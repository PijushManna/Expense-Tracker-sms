package com.pm.expensetracker.data.impl

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Telephony
import android.util.Log
import androidx.core.content.ContextCompat
import com.pm.expensetracker.data.models.SmsMessage
import com.pm.expensetracker.domain.SmsRepo

class SmsRepoImpl(private val context: Context) : SmsRepo {
    override fun getAllSms(): List<SmsMessage> {
        val smsList = mutableListOf<SmsMessage>()

        val cursor = context.contentResolver.query(
            Telephony.Sms.CONTENT_URI,
            null,
            null,
            null,
            "${Telephony.Sms.DATE} DESC"
        )

        Log.d("SMS_DEBUG", "Cursor count = ${cursor?.count}")

        cursor?.use {

            val addressIdx =
                it.getColumnIndex(Telephony.Sms.ADDRESS)

            val bodyIdx =
                it.getColumnIndex(Telephony.Sms.BODY)

            val dateIdx =
                it.getColumnIndex(Telephony.Sms.DATE)

            Log.d(
                "SMS_DEBUG",
                "Indexes -> address:$addressIdx body:$bodyIdx date:$dateIdx"
            )

            while (it.moveToNext()) {

                val address =
                    if (addressIdx != -1) it.getString(addressIdx) else ""

                val body =
                    if (bodyIdx != -1) it.getString(bodyIdx) else ""

                val date =
                    if (dateIdx != -1) it.getLong(dateIdx) else 0L

                smsList.add(
                    SmsMessage(
                        address = address ?: "",
                        body = body ?: "",
                        date = date
                    )
                )
            }
        }

        Log.d("SMS_DEBUG", "Final list size = ${smsList.size}")

        return smsList
    }
}