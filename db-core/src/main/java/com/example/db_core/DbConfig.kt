package com.example.db_core

data class DbConfig(
    val name: String = "smarttasks.db",
    val destructiveMigrations: Boolean = true
)