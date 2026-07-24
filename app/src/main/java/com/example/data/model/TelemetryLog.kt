package com.example.data.model

data class TelemetryLog(
    val id: Long = 0,
    val timestampMs: Long = System.currentTimeMillis(),
    val level: String, // INFO, WARN, OMEGA, QUANTUM_LOCK, AI_SYNC
    val engineName: String,
    val message: String,
    val rawPayload: String = ""
)
