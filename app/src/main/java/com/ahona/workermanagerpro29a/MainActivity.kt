package com.ahona.workermanagerpro29a

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.ahona.workermanagerpro29a.presentation.sync.SyncViewModel
import com.ahona.workermanagerpro29a.worker.WorkerScheduler

class MainActivity : ComponentActivity() {

    private val viewModel: SyncViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scheduler = WorkerScheduler(this)

        setContent {

//            val status by viewModel.uiState.collectAsStateWithLifecycle()
//            val periodicStatus by viewModel.periodicStatus.collectAsStateWithLifecycle()
//
//            SyncScreen(
//                status = status,
//                periodicStatus = periodicStatus,
//                onSyncClick = {
//                    viewModel.startSync()
//                },
//                onAutoSyncClick = {
//                    scheduler.schedulePeriodicSync()
//                },
//                onCancelClick = {
//                    viewModel.cancelSync()
//                },
//                onChainClick = {
//                    viewModel.startSyncChain()
//                }
//            )

            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            SyncScreen(
                status = uiState.workStatus,
                periodicStatus = uiState.periodicStatus,

                onSyncClick = {
                    viewModel.startSync()
                },

                onAutoSyncClick = {
                    viewModel.scheduleAutoSync()
                },

                onCancelClick = {
                    viewModel.cancelSync()
                },

                onChainClick = {
                    viewModel.startSyncChain()
                }
            )
        }
    }
}



@Composable
fun SyncScreen(
    status: String,
    periodicStatus: String,
    onSyncClick: () -> Unit,
    onAutoSyncClick: () -> Unit,
    onCancelClick: () -> Unit,
    onChainClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Worker Manager Pro 29A",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text("One-Time Sync: $status")

        Spacer(modifier = Modifier.height(12.dp))

        Text("Periodic Sync: $periodicStatus")

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onSyncClick) {
            Text("Sync Now")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onCancelClick
        ) {
            Text("Cancel Sync")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onAutoSyncClick) {
            Text("Enable Auto Sync")
        }

        Button(
            onClick = onChainClick
        ) {
            Text("Start Upload → Download")
        }
    }
}