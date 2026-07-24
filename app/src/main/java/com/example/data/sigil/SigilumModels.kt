package com.example.data.sigil

// Planet Correspondence Model
data class PlanetaryCorrespondence(
    val planet: String,
    val symbol: String,
    val kameaSize: Int,
    val magicConstant: Int,
    val totalSum: Int,
    val archangel: String,
    val intelligence: String,
    val spirit: String,
    val metal: String,
    val colorHex: String
)

// Gematria Calculation Result
data class GematriaResult(
    val input: String,
    val standardValue: Int,
    val reductionValue: Int,
    val misparGadol: Int,
    val letterValues: List<Pair<Char, Int>>
)

// Sigil Path Point for Canvas rendering
data class SigilPoint(
    val x: Float,
    val y: Float,
    val cellIndex: Int,
    val letter: Char
)

// Forged Sigil Object
data class ForgedSigil(
    val name: String,
    val planet: String,
    val gematria: GematriaResult,
    val kameaSize: Int,
    val points: List<SigilPoint>,
    val timestampMs: Long = System.currentTimeMillis()
)

// Hermetic Timeline Entry
data class TimelineEntry(
    val step: Int,
    val phase: String, // Alpha, Beta, Gamma, Delta, Omega
    val resonance: Float,
    val coherence: Float,
    val sigil: ForgedSigil,
    val timestampMs: Long = System.currentTimeMillis()
)

// Encrypted Payload Container
data class SigilEncryptedContainer(
    val originalText: String,
    val cipherTextBase64: String,
    val ivHex: String,
    val sigilHash: String,
    val derivedKeyPreview: String,
    val signatureHex: String,
    val timestampMs: Long = System.currentTimeMillis()
)

// Planetary Hour Slot
data class PlanetaryHourSlot(
    val hourNumber: Int, // 0..23
    val isDayHour: Boolean,
    val planetName: String,
    val planetSymbol: String,
    val startTimeFormatted: String,
    val endTimeFormatted: String,
    val isActive: Boolean
)

// Codex KCD2 Folio
data class CodexFolio(
    val id: String,
    val title: String,
    val contentsSummary: String,
    val elements: List<String>,
    val LatinInscription: String,
    val ArabicTextSnippet: String
)

// Shem HaMephorash Name
data class ShemName(
    val index: Int,
    val hebrew: String,
    val latin: String,
    val verseRef: String,
    val planet: String
)
