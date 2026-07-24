package com.example.data.model

data class AISyncScript(
    val id: String,
    val title: String,
    val targetPackage: String,
    val language: String,
    val codeContent: String,
    val status: String,
    val generatedAtMs: Long = System.currentTimeMillis()
)
