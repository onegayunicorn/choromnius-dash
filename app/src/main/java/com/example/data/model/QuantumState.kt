package com.example.data.model

data class QuantumState(
    val qubitCount: Int = 16,
    val coherencePercentage: Float = 99.8f,
    val phaseAngleRad: Float = 0.785f, // pi/4
    val alphaReal: Float = 0.707f,
    val alphaImag: Float = 0.0f,
    val betaReal: Float = 0.707f,
    val betaImag: Float = 0.0f,
    val noiseRatioPercent: Float = 0.12f,
    val entanglementDegree: Float = 0.94f,
    val epochIndex: Long = 4020,
    val stepLatencyNs: Double = 0.38
)
