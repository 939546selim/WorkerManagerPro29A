//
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
            val status by viewModel.workStatus.collectAsStateWithLifecycle()

            SyncScreen(
                status = status,
                onSyncClick = {
                    viewModel.startSync()
                }
            )
        }
    }
}

@Composable
fun SyncScreen(
    status: String,
    onSyncClick: () -> Unit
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

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Worker Status: $status",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onSyncClick) {
            Text("Sync Now")
        }
    }
}