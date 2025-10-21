package com.example

import android.app.Application
import com.example.data_tasks.TaskSync
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import com.example.smarttasks.BuildConfig
import com.example.smarttasks.logger.ReleaseTree
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltAndroidApp
class TasksApplication: Application() {
    @Inject
    lateinit var taskSync: TaskSync

    private val appScope = CoroutineScope(Dispatchers.Default)

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(ReleaseTree())
        }
        appScope.launch {
            taskSync.syncFromRemote()
        }
    }
}
