package com.ahona.workermanagerpro29a.presentation.sync

data class SyncUiState(
    val isLoading: Boolean = false,
    val workStatus: String = "Not Started",
    val periodicStatus: String = "Not Scheduled",
    val progress: Int = 0,
    val errorMessage: String? = null,
    val successMessage: String? = null
)