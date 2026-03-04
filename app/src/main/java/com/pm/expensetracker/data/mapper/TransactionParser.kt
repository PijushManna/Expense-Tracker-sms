package com.pm.expensetracker.data.mapper

import com.pm.expensetracker.data.models.SmsMessage
import com.pm.expensetracker.data.models.Transaction
import com.pm.expensetracker.data.models.TransactionType

object TransactionParser {

    // Amount patterns used by Indian banks
    private val amountRegex =
        Regex("(?:rs\\.?|inr|₹)\\s?([0-9,]+\\.?[0-9]*)",
            RegexOption.IGNORE_CASE)

    private val expenseKeywords = listOf(
        "debited", "spent", "paid", "purchase",
        "txn", "withdrawn", "sent"
    )

    private val incomeKeywords = listOf(
        "credited", "received", "deposited"
    )

    fun parse(sms: SmsMessage): Transaction? {

        val body = sms.body.lowercase()

        // Step 1: Extract Amount
        val amountMatch = amountRegex.find(body)
            ?: return null

        val amount = amountMatch.groupValues[1]
            .replace(",", "")
            .toDoubleOrNull()
            ?: return null

        // Step 2: Detect Type
        val type = when {
            expenseKeywords.any { body.contains(it) } ->
                TransactionType.EXPENSE

            incomeKeywords.any { body.contains(it) } ->
                TransactionType.INCOME

            else -> return null
        }

        // Step 3: Extract Merchant
        val merchant = extractMerchant(body)

        return Transaction(
            amount = amount,
            type = type,
            merchant = merchant,
            sender = sms.address,
            date = sms.date,
            rawSms = sms.body
        )
    }

    private fun extractMerchant(body: String): String? {

        val merchantRegex =
            Regex("(?:at|to|from)\\s([a-zA-Z0-9\\-\\s]{2,30})")

        return merchantRegex.find(body)
            ?.groupValues?.get(1)
            ?.trim()
    }
}