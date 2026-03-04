package com.pm.expensetracker.ui.screens

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.pm.expensetracker.data.models.TransactionType
import com.pm.expensetracker.ui.screens.viewmodel.TransactionViewModel
import com.pm.expensetracker.ui.views.SmsPermissionGate

@Composable
fun TransactionScreen(vm: TransactionViewModel = hiltViewModel()) {

    val smsList by vm.transactions.collectAsState()

    LaunchedEffect(Unit) {
        vm.loadTransactions()
    }
    LaunchedEffect(smsList.size) {
        Log.d("SMS_UI_UPDATE", "Size = ${smsList.size}")
    }
    Log.d("SMS_COUNT", smsList.size.toString())
    LazyColumn {
        items(smsList) { txn ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {

                Column {
                    Text(txn.merchant ?: "Unknown")
                    Text(txn.sender)
                }

                Text(
                    "₹${txn.amount}",
                    color = if (txn.type ==
                        TransactionType.EXPENSE)
                        Color.Red else Color.Green
                )
            }
        }
    }
}