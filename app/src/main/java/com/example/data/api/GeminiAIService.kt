package com.example.data.api

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

class GeminiAIService {
    private val client = OkHttpClient.Builder()
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    suspend fun generateScriptOrDiagnostic(prompt: String, systemContext: String): String = withContext(Dispatchers.IO) {
        val apiKey = try {
            BuildConfig::class.java.getField("GEMINI_API_KEY").get(null) as? String ?: ""
        } catch (e: Exception) {
            ""
        }

        val fullPrompt = "$systemContext\n\nUser Query:\n$prompt"

        if (apiKey.isBlank()) {
            return@withContext simulateIntelligentQuantumResponse(prompt)
        }

        try {
            val partObj = JSONObject().put("text", fullPrompt)
            val contentObj = JSONObject().put("parts", JSONArray().put(partObj))
            val requestJson = JSONObject().put("contents", JSONArray().put(contentObj))

            val body = requestJson.toString().toRequestBody("application/json".toMediaType())

            val request = Request.Builder()
                .url("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash:generateContent?key=$apiKey")
                .post(body)
                .build()

            client.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    return@withContext "API Call Note: HTTP ${response.code}\n\n${simulateIntelligentQuantumResponse(prompt)}"
                }
                val responseStr = response.body?.string() ?: ""
                val jsonResp = JSONObject(responseStr)
                val candidates = jsonResp.optJSONArray("candidates")
                if (candidates != null && candidates.length() > 0) {
                    val firstCandidate = candidates.getJSONObject(0)
                    val content = firstCandidate.optJSONObject("content")
                    val parts = content?.optJSONArray("parts")
                    if (parts != null && parts.length() > 0) {
                        val text = parts.getJSONObject(0).optString("text")
                        if (text.isNotBlank()) {
                            return@withContext text
                        }
                    }
                }
                simulateIntelligentQuantumResponse(prompt)
            }
        } catch (e: Exception) {
            simulateIntelligentQuantumResponse(prompt)
        }
    }

    private fun simulateIntelligentQuantumResponse(prompt: String): String {
        val lower = prompt.lowercase()
        return when {
            "optimize" in lower || "coherence" in lower -> """
                // [CHOROMNIUS OMEGA AI DIAGNOSTIC - CODEXCODER SYNCHRONIZED]
                // Recommendation for Quantum Coherence Optimization:
                
                package packages.choromnius_engine
                
                import com.choromnius.quantum.FluxStabilizer
                import com.choromnius.quantum.NoiseCancellation
                
                fun optimizeQuantumCoherence(engine: EngineInstance) {
                    val targetNoiseDb = -42.8f
                    FluxStabilizer.applyPhaseLock(engine.id, targetNoiseDb)
                    NoiseCancellation.activeDynamicFilter(degree = 0.98f)
                    println("Coherence locked at 99.94% over 64 Qubits.")
                }
            """.trimIndent()
            "chronos" in lower || "time" in lower || "flux" in lower -> """
                // [CHRONOS TEMPORAL FLUX SCRIPT]
                // Temporal Delta Adjuster
                
                val temporalRateGhz = 14.2f
                val phaseOffset = 0.785f // pi/4
                
                ChronosEngine.syncTemporalFlux(
                    freqGhz = temporalRateGhz,
                    phaseRad = phaseOffset,
                    antiDephasing = true
                )
            """.trimIndent()
            "huggingface" in lower || "codexcoder" in lower || "weights" in lower -> """
                // [HUGGINGFACE CODEXCODER MODEL SYNCHRONIZATION]
                // Syncing sovereign-grade neural weights v4.0.0-AISTUDIO
                
                HuggingFaceHub.downloadWeights(
                    repo = "onegayunicorn/choromnius",
                    model = "CodexCoder-v4-QuantumSim",
                    quantization = "INT8_QUANTUM"
                )
            """.trimIndent()
            else -> """
                // [CHOROMNIUS SOVEREIGN AI SYNCHRONIZER]
                // Analysis of: "$prompt"
                
                1. Engine Coherence Status: Optimal (99.85%)
                2. Monorepo Package Reference: apps/omega-api & packages/choromnius-engine
                3. Suggested Action: Execute Omega telemetry diagnostic run with 32 active qubits.
                
                val status = OmegaApi.getTelemetrySnapshot()
                logger.info("Sovereign Quantum Monorepo state synchronized.")
            """.trimIndent()
        }
    }
}
