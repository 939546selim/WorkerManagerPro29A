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

    private val _workStatus = MutableStateFlow("Not Started")
    val workStatus: StateFlow<String> = _workStatus.asStateFlow()

    private val _periodicStatus = MutableStateFlow("Not Scheduled")
    val periodicStatus: StateFlow<String> =
        _periodicStatus.asStateFlow()

    init {
        viewModelScope.launch {
            scheduler.observePeriodicSync().collectLatest { workInfos ->

                _periodicStatus.value =
                    workInfos.firstOrNull()?.state?.name ?: "Not Scheduled"
            }
        }
    }

    fun startSync() {

        val workId = scheduler.scheduleStudentSync()

        viewModelScope.launch {
            scheduler.observeWorkInfo(workId).collectLatest { workInfo ->

                _workStatus.value = when (workInfo?.state) {
                    WorkInfo.State.ENQUEUED -> "Enqueued"
                    WorkInfo.State.RUNNING -> "Running"
                    WorkInfo.State.SUCCEEDED -> "Succeeded"
                    WorkInfo.State.FAILED -> "Failed"
                    WorkInfo.State.CANCELLED -> "Cancelled"
                    WorkInfo.State.BLOCKED -> "Blocked"
                    null -> "Unknown"
                }
            }
        }
    }

    fun cancelSync (){

        val workId = scheduler.scheduleStudentSync()

        scheduler.cancelWork(workId)
    }

    fun startSyncChain() {
        scheduler.scheduleStudentSyncChain()
    }
}