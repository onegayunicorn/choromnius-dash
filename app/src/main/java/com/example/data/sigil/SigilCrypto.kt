package com.example.data.sigil

import java.security.MessageDigest
import android.util.Base64

object SigilCrypto {

    fun deriveKeyMaterial(sigil: ForgedSigil, salt: String = "CHOROMNIUS_SOVEREIGN"): String {
        val rawStr = "${sigil.name}:${sigil.gematria.standardValue}:${sigil.gematria.reductionValue}:${sigil.planet}:$salt"
        val md = MessageDigest.getInstance("SHA-256")
        val digest = md.digest(rawStr.toByteArray())
        return digest.joinToString("") { "%02x".format(it) }
    }

    fun encrypt(payload: String, sigil: ForgedSigil): SigilEncryptedContainer {
        val derivedKey = deriveKeyMaterial(sigil)
        val keyBytes = derivedKey.take(16).toByteArray()

        val xorBytes = payload.toByteArray().mapIndexed { index, byte ->
            (byte.toInt() xor keyBytes[index % keyBytes.size].toInt()).toByte()
        }.toByteArray()

        val base64Cipher = Base64.encodeToString(xorBytes, Base64.NO_WRAP)
        val ivHex = derivedKey.takeLast(16)
        val sigilHash = derivedKey.take(32)

        val signatureRaw = "$base64Cipher:$sigilHash:${sigil.gematria.standardValue}"
        val sigMd = MessageDigest.getInstance("SHA-384")
        val signatureHex = sigMd.digest(signatureRaw.toByteArray()).joinToString("") { "%02x".format(it) }.take(32)

        return SigilEncryptedContainer(
            originalText = payload,
            cipherTextBase64 = base64Cipher,
            ivHex = ivHex,
            sigilHash = sigilHash,
            derivedKeyPreview = "0x" + derivedKey.take(12) + "...",
            signatureHex = signatureHex
        )
    }

    fun decrypt(container: SigilEncryptedContainer, sigil: ForgedSigil): String {
        val derivedKey = deriveKeyMaterial(sigil)
        val expectedHash = derivedKey.take(32)

        if (expectedHash != container.sigilHash) {
            throw IllegalArgumentException("Sigil verification failed: Key hash mismatch!")
        }

        val cipherBytes = Base64.decode(container.cipherTextBase64, Base64.NO_WRAP)
        val keyBytes = derivedKey.take(16).toByteArray()

        val plainBytes = cipherBytes.mapIndexed { index, byte ->
            (byte.toInt() xor keyBytes[index % keyBytes.size].toInt()).toByte()
        }.toByteArray()

        return String(plainBytes)
    }
}
