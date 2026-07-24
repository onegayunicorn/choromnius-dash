package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.api.GeminiAIService
import com.example.data.db.ChoromniusDatabase
import com.example.data.db.PresetEntity
import com.example.data.model.AISyncScript
import com.example.data.model.EngineState
import com.example.data.model.EngineStatus
import com.example.data.model.MonorepoPackage
import com.example.data.model.QuantumState
import com.example.data.model.TelemetryLog
import com.example.data.repository.ChoromniusRepository
import com.example.data.sigil.ForgedSigil
import com.example.data.sigil.SigilForgeEngine
import com.example.data.sigil.TimelineEntry
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

enum class AppTab(val title: String) {
    ENGINES("Engines"),
    MONOREPO("Monorepo"),
    QUANTUM_LAB("Quantum Lab"),
    SIGILUM("Sigilum"),
    AI_SYNC("AI Sync"),
    OMEGA_DOCS("Omega & Docs")
}

class ChoromniusViewModel(application: Application) : AndroidViewModel(application) {
    private val db = ChoromniusDatabase.getDatabase(application)
    private val repository = ChoromniusRepository(db.telemetryDao(), db.presetDao())

    val selectedTab = MutableStateFlow(AppTab.ENGINES)

    // Sigilum State
    val selectedPlanet = MutableStateFlow("Sun")
    private val _currentSigil = MutableStateFlow<ForgedSigil?>(null)
    val currentSigil: StateFlow<ForgedSigil?> = _currentSigil.asStateFlow()

    val timelineStep = MutableStateFlow(0)
    val currentPhase = MutableStateFlow("Alpha")
    private val _timelineHistory = MutableStateFlow<List<TimelineEntry>>(emptyList())
    val timelineHistory: StateFlow<List<TimelineEntry>> = _timelineHistory.asStateFlow()

    // Engines State
    private val _engines = MutableStateFlow(repository.getInitialEngines())
    val engines: StateFlow<List<EngineStatus>> = _engines.asStateFlow()

    // Monorepo Packages
    private val _packages = MutableStateFlow(repository.getMonorepoPackages())
    val packages: StateFlow<List<MonorepoPackage>> = _packages.asStateFlow()

    val monorepoCategoryFilter = MutableStateFlow("All")
    val monorepoSearchQuery = MutableStateFlow("")
    val selectedPackage = MutableStateFlow<MonorepoPackage?>(null)

    // Telemetry Logs from Room
    val telemetryLogs: StateFlow<List<TelemetryLog>> = repository.getTelemetryLogs()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val telemetryLevelFilter = MutableStateFlow("ALL")

    // Quantum Simulation State
    private val _quantumState = MutableStateFlow(QuantumState())
    val quantumState: StateFlow<QuantumState> = _quantumState.asStateFlow()

    val isSimulating = MutableStateFlow(true)

    // Presets from Room
    val presets: StateFlow<List<PresetEntity>> = repository.getPresets()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // AI Sync
    val aiPromptInput = MutableStateFlow("")
    val isAiLoading = MutableStateFlow(false)
    val aiResponseText = MutableStateFlow("")
    private val _aiScripts = MutableStateFlow<List<AISyncScript>>(emptyList())
    val aiScripts: StateFlow<List<AISyncScript>> = _aiScripts.asStateFlow()

    val ecosystemDocs = repository.getEcosystemDocumentation()

    init {
        // Initial sigil forge
        forgeSigil("Choromnius", "Sun")

        // Initialize default telemetry logs into database if empty
        viewModelScope.launch {
            repository.logTelemetry("OMEGA", "Choromnius", "Sovereign Monorepo v4.0.0-AISTUDIO booted.")
            repository.logTelemetry("INFO", "Chronos", "Temporal flux phase lock verified at 14.8 GHz.")
            repository.logTelemetry("INFO", "Hyperfusion", "Ultra-low temperature stabilized at 10 mK.")
            repository.logTelemetry("AI_SYNC", "HuggingFace", "CodexCoder AI neural model weight stream initialized.")
        }

        // Live quantum ticker loop
        viewModelScope.launch {
            while (true) {
                delay(120)
                if (isSimulating.value) {
                    _quantumState.update { curr ->
                        val nextPhase = (curr.phaseAngleRad + 0.05f) % (2 * Math.PI.toFloat())
                        val nextAlpha = Math.cos(nextPhase.toDouble()).toFloat()
                        val nextBeta = Math.sin(nextPhase.toDouble()).toFloat()
                        curr.copy(
                            phaseAngleRad = nextPhase,
                            alphaReal = nextAlpha,
                            betaReal = nextBeta,
                            epochIndex = curr.epochIndex + 1,
                            stepLatencyNs = 0.35 + (Math.random() * 0.08)
                        )
                    }
                }
            }
        }
    }

    // Sigilum Actions
    fun setPlanet(planet: String) {
        selectedPlanet.value = planet
        val currentName = _currentSigil.value?.name ?: "Choromnius"
        forgeSigil(currentName, planet)
    }

    fun forgeSigil(name: String, planet: String) {
        val forged = SigilForgeEngine.forgeSigil(name, planet)
        _currentSigil.value = forged

        val phases = listOf("Alpha", "Beta", "Gamma", "Delta", "Omega")
        val phase = phases[timelineStep.value % phases.size]
        currentPhase.value = phase

        val newEntry = TimelineEntry(
            step = timelineStep.value,
            phase = phase,
            resonance = 13.66f,
            coherence = 0.947f,
            sigil = forged
        )

        _timelineHistory.update { listOf(newEntry) + it.take(19) }

        viewModelScope.launch {
            repository.logTelemetry(
                level = "OMEGA",
                engineName = "SigilumForge",
                message = "Forged Hermetic Sigil '$name' under $planet Kamea (Value=${forged.gematria.standardValue})."
            )
        }
    }

    fun morphTimeline() {
        timelineStep.value += 1
        val currentName = _currentSigil.value?.name ?: "Choromnius"
        val planet = selectedPlanet.value
        forgeSigil(currentName, planet)
    }

    // Engine Actions

    fun toggleEngineState(engineId: String) {
        _engines.update { list ->
            list.map { engine ->
                if (engine.id == engineId) {
                    val newState = if (engine.state == EngineState.ONLINE || engine.state == EngineState.QUANTUM_LOCK) {
                        EngineState.STANDBY
                    } else {
                        EngineState.ONLINE
                    }
                    viewModelScope.launch {
                        repository.logTelemetry(
                            level = if (newState == EngineState.STANDBY) "WARN" else "INFO",
                            engineName = engine.name,
                            message = "Engine state manually shifted to ${newState.name}."
                        )
                    }
                    engine.copy(state = newState)
                } else engine
            }
        }
    }

    fun updateEngineClock(engineId: String, newFreqGhz: Float) {
        _engines.update { list ->
            list.map { engine ->
                if (engine.id == engineId) {
                    engine.copy(clockFreqGhz = newFreqGhz)
                } else engine
            }
        }
    }

    fun updateEngineQubits(engineId: String, qubits: Int) {
        _engines.update { list ->
            list.map { engine ->
                if (engine.id == engineId) {
                    engine.copy(qubitsAllocated = qubits)
                } else engine
            }
        }
    }

    fun recalibrateEngine(engineId: String) {
        viewModelScope.launch {
            _engines.update { list ->
                list.map { if (it.id == engineId) it.copy(state = EngineState.RECALIBRATING) else it }
            }
            repository.logTelemetry("OMEGA", engineId, "Initiating hyperfusion phase recalibration protocol...")
            delay(1200)
            _engines.update { list ->
                list.map { if (it.id == engineId) it.copy(state = EngineState.ONLINE, coherencePercent = 99.99f) else it }
            }
            repository.logTelemetry("INFO", engineId, "Recalibration complete. Coherence restored to 99.99%.")
        }
    }

    // Quantum Lab Controls
    fun setQubitCount(count: Int) {
        _quantumState.update { it.copy(qubitCount = count) }
    }

    fun setNoiseRatio(ratioPercent: Float) {
        _quantumState.update { it.copy(noiseRatioPercent = ratioPercent) }
    }

    fun toggleSimulation() {
        isSimulating.value = !isSimulating.value
        viewModelScope.launch {
            repository.logTelemetry(
                level = "INFO",
                engineName = "Quantum Lab",
                message = if (isSimulating.value) "Simulation state RESUMED." else "Simulation state PAUSED."
            )
        }
    }

    fun saveCurrentSimulationAsPreset(presetName: String, desc: String) {
        if (presetName.isBlank()) return
        viewModelScope.launch {
            val q = _quantumState.value
            val preset = PresetEntity(
                id = UUID.randomUUID().toString(),
                name = presetName,
                qubitCount = q.qubitCount,
                clockFreqGhz = 18.5f,
                targetCoherence = q.coherencePercentage,
                noiseThresholdDb = -45.0f,
                description = desc.ifBlank { "Custom ${q.qubitCount}-qubit quantum state preset" },
                createdAtMs = System.currentTimeMillis()
            )
            repository.savePreset(preset)
            repository.logTelemetry("INFO", "PresetManager", "Saved simulation preset '$presetName'")
        }
    }

    // AI Synchronization
    fun generateAiScriptOrDiagnostic(customPrompt: String? = null) {
        val prompt = customPrompt ?: aiPromptInput.value
        if (prompt.isBlank()) return

        viewModelScope.launch {
            isAiLoading.value = true
            repository.logTelemetry("AI_SYNC", "CodexCoder", "Sending AI synchronization request...")
            
            val response = repository.generateScriptOrDiagnostic(
                prompt = prompt,
                context = "App: Choromnius Monorepo v4.0.0-AISTUDIO. Active Engines: Chronos, Nexus, Omni, Hyperfusion. Qubits: ${_quantumState.value.qubitCount}."
            )

            aiResponseText.value = response
            isAiLoading.value = false

            val newScript = AISyncScript(
                id = UUID.randomUUID().toString(),
                title = prompt.take(30) + if (prompt.length > 30) "..." else "",
                targetPackage = "packages/choromnius-engine",
                language = "Kotlin",
                codeContent = response,
                status = "SYNCHRONIZED"
            )

            _aiScripts.update { listOf(newScript) + it }
            repository.logTelemetry("AI_SYNC", "CodexCoder", "Generated AI script/diagnostic successfully.")
        }
    }

    fun injectTestOmegaLog(command: String) {
        if (command.isBlank()) return
        viewModelScope.launch {
            repository.logTelemetry(
                level = "OMEGA",
                engineName = "ConsoleCLI",
                message = "Executed command: '$command'",
                payload = "{ \"status\": \"EXEC_OK\", \"latency_ns\": 0.32 }"
            )
        }
    }

    fun clearAllLogs() {
        viewModelScope.launch {
            repository.clearLogs()
        }
    }
}
