package com.pm.expensetracker.ui.views

import android.Manifest
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.accompanist.permissions.shouldShowRationale

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun SmsPermissionGate(
    onGranted: () -> Unit
) {
    val permissionState =
        rememberPermissionState(Manifest.permission.READ_SMS)

    LaunchedEffect(Unit) {
        permissionState.launchPermissionRequest()
    }

    when {
        permissionState.status.isGranted -> {
            onGranted()
        }

        permissionState.status.shouldShowRationale -> {
            Text("SMS permission required")
        }

        else -> {
            Text("Permission denied. Enable from settings.")
        }
    }
}