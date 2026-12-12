
package com.ahona.workermanagerpro29a.worker

import android.content.Context
import android.util.Log
import androidx.work.Data
import androidx.work.Worker
import androidx.work.WorkerParameters

class StudentSyncWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {

        Log.d("StudentSyncWorker", "Attempt: $runAttemptCount")

        if (runAttemptCount < 2) {
            Log.d("StudentSyncWorker", "Sync Failed - Retrying")
            return Result.retry()
        }

        for (progress in 20..100 step 20) {

            if (isStopped) {
                return Result.failure()
            }

            val progressData = Data.Builder()
                .putInt("PROGRESS", progress)
                .build()

            setProgressAsync(progressData).get()

            Log.d(
                "StudentSyncWorker",
                "Sync Progress: $progress%"
            )

            Thread.sleep(1000)
        }

        Log.d("StudentSyncWorker", "Student Sync Completed")

        return Result.success()
    }
}
