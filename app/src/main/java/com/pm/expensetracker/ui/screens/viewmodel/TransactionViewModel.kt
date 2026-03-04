package com.pm.expensetracker.ui.screens.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pm.expensetracker.data.mapper.BankSmsFilter
import com.pm.expensetracker.data.mapper.TransactionParser
import com.pm.expensetracker.data.models.SmsMessage
import com.pm.expensetracker.data.models.Transaction
import com.pm.expensetracker.domain.SmsRepo
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class TransactionViewModel @Inject constructor(
    private val repository: SmsRepo
) : ViewModel() {

    private val _transactions =
        MutableStateFlow<List<Transaction>>(emptyList())

    val transactions = _transactions.asStateFlow().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000L), emptyList())

    fun loadTransactions() {
        viewModelScope.launch {

            val list = withContext(Dispatchers.IO) {
                repository.getAllSms()
                    .asSequence()
                    .filter { BankSmsFilter.isBankSms(it.address) }
                    .mapNotNull { TransactionParser.parse(it) }
                    .toList()
            }

            _transactions.value = list
        }
    }
}