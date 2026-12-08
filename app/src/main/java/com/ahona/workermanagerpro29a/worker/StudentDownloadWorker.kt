package com.ahona.workermanagerpro29a.worker

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class StudentDownloadWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {

        Log.d(
            "StudentDownloadWorker",
            "Student Download Started"
        )

        Log.d(
            "StudentDownloadWorker",
            "Student Download Completed"
        )

        return Result.success()
    }
}