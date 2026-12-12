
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

class MainActivity : ComponentActivity() {

    private val viewModel: SyncViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            SyncScreen(
                status = uiState.workStatus,
                periodicStatus = uiState.periodicStatus,
                progress = uiState.progress,
                isLoading = uiState.isLoading,
                errorMessage = uiState.errorMessage,
                successMessage = uiState.successMessage,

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
    progress: Int,
    isLoading: Boolean,
    errorMessage: String?,
    successMessage: String?,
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

        if (isLoading) {
            CircularProgressIndicator()

            Spacer(modifier = Modifier.height(12.dp))

            Text("Syncing...")
        }

        LinearProgressIndicator(
            progress = { progress / 100f },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("Progress: $progress%")

        Spacer(modifier = Modifier.height(12.dp))

        // Success Message
        if (successMessage != null) {
            Text(
                text = successMessage,
                color = MaterialTheme.colorScheme.primary
            )
        }

        // Error Message
        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onSyncClick) {
            Text("Sync Now")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onCancelClick) {
            Text("Cancel Sync")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onAutoSyncClick) {
            Text("Enable Auto Sync")
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = onChainClick) {
            Text("Start Upload → Download")
        }
    }
}
