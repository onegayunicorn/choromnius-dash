package com.example.data.model

enum class EngineState {
    ONLINE,
    QUANTUM_LOCK,
    RECALIBRATING,
    SYNCING,
    STANDBY
}

data class EngineStatus(
    val id: String,
    val name: String,
    val subtitle: String,
    val state: EngineState,
    val coherencePercent: Float, // 0.0 to 100.0
    val qubitsAllocated: Int,
    val clockFreqGhz: Float,
    val fluxState: String,
    val noiseCancellationDb: Float,
    val temperatureKelvin: Float,
    val powerMw: Float
)
