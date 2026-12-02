//
package com.ahona.workermanagerpro29a.worker

import android.content.Context
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkInfo
import kotlinx.coroutines.flow.Flow

class WorkerScheduler(
    private val context: Context
) {

    fun scheduleStudentSync(): String {

        val workRequest =
            OneTimeWorkRequestBuilder<StudentSyncWorker>()
                .build()

        WorkManager.getInstance(context)
            .enqueue(workRequest)

        return workRequest.id.toString()
    }

    fun observeWorkInfo(workId: String): Flow<WorkInfo?> {

        return WorkManager.getInstance(context)
            .getWorkInfoByIdFlow(
                java.util.UUID.fromString(workId)
            )
    }
}