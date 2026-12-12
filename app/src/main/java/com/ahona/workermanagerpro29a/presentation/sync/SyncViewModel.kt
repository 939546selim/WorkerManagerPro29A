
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

    fun startSync() {

        val workId = scheduler.scheduleStudentSync()
        activeWorkId = workId

        _uiState.value = _uiState.value.copy(
            progress = 0,
            errorMessage = null,
            successMessage = null
        )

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
                        ) "Sync Failed" else null,

                        successMessage = if (
                            state == WorkInfo.State.SUCCEEDED
                        ) "Sync Completed Successfully!" else null
                    )
                }
        }
    }

    fun cancelSync() {
        activeWorkId?.let { workId ->
            scheduler.cancelWork(workId)
        }
    }

    fun startSyncChain() {
        scheduler.scheduleStudentSyncChain()
    }

    fun scheduleAutoSync() {
        scheduler.schedulePeriodicSync()
    }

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
