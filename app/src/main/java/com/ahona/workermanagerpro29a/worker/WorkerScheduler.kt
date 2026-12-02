package com.ahona.workermanagerpro29a.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkInfo
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.ExistingPeriodicWorkPolicy
import java.util.concurrent.TimeUnit

class WorkerScheduler(
    private val context: Context
) {

    fun scheduleStudentSync(): String {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val workRequest =
            OneTimeWorkRequestBuilder<StudentSyncWorker>()
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context)
            .enqueue(workRequest)

        return workRequest.id.toString()
    }

    fun observeWorkInfo(workId: String): Flow<WorkInfo?> {

        return WorkManager.getInstance(context)
            .getWorkInfoByIdFlow(UUID.fromString(workId))
    }

    fun schedulePeriodicSync() {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val periodicWork =
            PeriodicWorkRequestBuilder<StudentSyncWorker>(
                15, TimeUnit.MINUTES
            )
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                "StudentPeriodicSync",
                ExistingPeriodicWorkPolicy.KEEP,
                periodicWork
            )
    }

    fun observePeriodicSync() =
        WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkFlow(
                "StudentPeriodicSync"
            )
}