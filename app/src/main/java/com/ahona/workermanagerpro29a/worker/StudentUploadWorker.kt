package com.ahona.workermanagerpro29a.worker


import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class StudentUploadWorker(
    context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {

        Log.d(
            "StudentUploadWorker",
            "Student Upload Started"
        )

        Log.d(
            "StudentUploadWorker",
            "Student Upload Completed"
        )

        return Result.success()
    }
}