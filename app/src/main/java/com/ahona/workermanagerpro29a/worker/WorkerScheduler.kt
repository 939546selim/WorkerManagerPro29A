package com.ahona.workermanagerpro29a.worker

import android.content.Context
import androidx.work.Constraints
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.ExistingWorkPolicy
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.WorkManager
import androidx.work.WorkInfo
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import java.util.concurrent.TimeUnit
import androidx.work.BackoffPolicy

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
                .setBackoffCriteria(
                    BackoffPolicy.EXPONENTIAL,
                    10,
                    TimeUnit.SECONDS
                )
                .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                "StudentOneTimeSync",
                ExistingWorkPolicy.KEEP,
                workRequest
            )

        return workRequest.id.toString()
    }

    fun scheduleStudentSyncReplace(): String {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val workRequest =
            OneTimeWorkRequestBuilder<StudentSyncWorker>()
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context)
            .enqueueUniqueWork(
                "StudentOneTimeSync",
                ExistingWorkPolicy.REPLACE,
                workRequest
            )

        return workRequest.id.toString()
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

    fun scheduleStudentSyncChain() {

        val uploadRequest =
            OneTimeWorkRequestBuilder<StudentUploadWorker>()
                .build()

        val downloadRequest =
            OneTimeWorkRequestBuilder<StudentDownloadWorker>()
                .build()

        WorkManager.getInstance(context)
            .beginUniqueWork(
                "StudentSyncChain",
                ExistingWorkPolicy.KEEP,
                uploadRequest
            )
            .then(downloadRequest)
            .enqueue()
    }

    fun observeWorkInfo(workId: String): Flow<WorkInfo?> {
        return WorkManager.getInstance(context)
            .getWorkInfoByIdFlow(UUID.fromString(workId))
    }

    fun observePeriodicSync() =
        WorkManager.getInstance(context)
            .getWorkInfosForUniqueWorkFlow("StudentPeriodicSync")

    fun cancelWork(workId: String) {
        WorkManager.getInstance(context)
            .cancelWorkById(UUID.fromString(workId))
    }


}