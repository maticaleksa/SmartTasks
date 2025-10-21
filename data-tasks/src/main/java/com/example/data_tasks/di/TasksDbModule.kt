package com.example.data_tasks.di

import android.content.Context
import androidx.room.Room
import com.example.data_tasks.db.TaskDao
import com.example.data_tasks.db.TasksDatabase
import com.example.db_core.DbConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object TasksDbModule {

    @Provides
    @Singleton
    fun provideTasksDb(
        @ApplicationContext ctx: Context,
        config: DbConfig
    ): TasksDatabase {
        val builder = Room.databaseBuilder(ctx, TasksDatabase::class.java, config.name)
        if (config.destructiveMigrations) builder.fallbackToDestructiveMigration()
        return builder.build()
    }

    @Provides
    fun provideTaskDao(db: TasksDatabase): TaskDao = db.taskDao()

    @Provides
    fun provideDbConfig(): DbConfig = DbConfig(name = "smarttasks.db", destructiveMigrations = true)
}