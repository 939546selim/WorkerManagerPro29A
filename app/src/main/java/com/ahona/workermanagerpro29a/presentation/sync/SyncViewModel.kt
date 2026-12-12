
package com.ahona.workermanagerpro29a.presentation.sync

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.WorkInfo
import com.ahona.workermanagerpro29a.worker.WorkerScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class SyncViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val scheduler = WorkerScheduler(application)

    private val _uiState = MutableStateFlow(SyncUiState())
    val uiState: StateFlow<SyncUiState> = _uiState.asStateFlow()

    private var activeWorkId: String? = null

    init {
        observePeriodicSync()
    }

    // Start One-Time Sync
    fun startSync() {

        val workId = scheduler.scheduleStudentSync()
        activeWorkId = workId

        viewModelScope.launch {

            scheduler.observeWorkInfo(workId)
                .collectLatest { workInfo ->

                    val state = workInfo?.state

                    val progress = workInfo
                        ?.progress
                        ?.getInt("PROGRESS", 0) ?: 0

                    _uiState.value = _uiState.value.copy(
                        workStatus = state?.name ?: "Unknown",
                        isLoading = state == WorkInfo.State.RUNNING,
                        progress = progress,
                        errorMessage = if (
                            state == WorkInfo.State.FAILED
                        ) "Sync Failed" else null
                    )
                }
        }
    }

    // Cancel Sync
    fun cancelSync() {

        activeWorkId?.let { workId ->
            scheduler.cancelWork(workId)
        }
    }

    // Start Upload → Download Chain
    fun startSyncChain() {
        scheduler.scheduleStudentSyncChain()
    }

    // Schedule Periodic Sync
    fun scheduleAutoSync() {
        scheduler.schedulePeriodicSync()
    }

    // Observe Periodic Work
    private fun observePeriodicSync() {

        viewModelScope.launch {

            scheduler.observePeriodicSync()
                .collectLatest { workInfos ->

                    val status = workInfos.firstOrNull()
                        ?.state?.name ?: "Not Scheduled"

                    _uiState.value = _uiState.value.copy(
                        periodicStatus = status
                    )
                }
        }
    }
}
