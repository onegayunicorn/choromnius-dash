package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "simulation_presets")
data class PresetEntity(
    @PrimaryKey val id: String,
    val name: String,
    val qubitCount: Int,
    val clockFreqGhz: Float,
    val targetCoherence: Float,
    val noiseThresholdDb: Float,
    val description: String,
    val createdAtMs: Long
)
