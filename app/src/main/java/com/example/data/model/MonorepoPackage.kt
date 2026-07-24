package com.example.data.model

data class MonorepoPackage(
    val id: String,
    val name: String,
    val category: String, // apps, packages, infra, models
    val version: String,
    val description: String,
    val dependencies: List<String>,
    val fileCount: Int,
    val lineCount: Int,
    val isSpecialized: Boolean = false,
    val extractedPath: String
)
