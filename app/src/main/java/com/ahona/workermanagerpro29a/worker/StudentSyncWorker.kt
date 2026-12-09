package com.ahona.workermanagerpro29a.worker

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class StudentSyncWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

//    override fun doWork(): Result {
//
//        for (i in 1..20) {
//
//            if (isStopped) {
//                Log.d("StudentSyncWorker", "Work Cancelled")
//                return Result.failure()
//            }
//
//            Log.d("StudentSyncWorker", "Sync Progress: $i")
//
//            Thread.sleep(1000)
//        }
//
//        Log.d("StudentSyncWorker", "Student Sync Completed")
//
//        return Result.success()
//    }

    override fun doWork(): Result {

        Log.d("StudentSyncWorker", "Attempt: $runAttemptCount")

        if (runAttemptCount < 2) {
            Log.d("StudentSyncWorker", "Sync Failed - Retrying")
            return Result.retry()
        }

        Log.d("StudentSyncWorker", "Student Sync Completed")

        return Result.success()
    }
}