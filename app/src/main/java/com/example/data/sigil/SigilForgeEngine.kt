package com.example.data.sigil

object SigilForgeEngine {

    fun forgeSigil(
        name: String,
        planet: String
    ): ForgedSigil {
        val cleanName = name.ifBlank { "Choromnius" }
        val gematria = GematriaEngine.calculateGematria(cleanName)
        val grid = KameaEngine.getKameaGrid(planet)
        val size = grid.size

        val points = mutableListOf<SigilPoint>()

        for ((idx, pair) in gematria.letterValues.withIndex()) {
            val letter = pair.first
            val value = pair.second
            val cellNumber = ((value - 1) % (size * size)) + 1

            // Find row and col for cellNumber in kamea grid
            var foundRow = 0
            var foundCol = 0
            var found = false

            for (r in 0 until size) {
                for (c in 0 until size) {
                    if (grid[r][c] == cellNumber) {
                        foundRow = r
                        foundCol = c
                        found = true
                        break
                    }
                }
                if (found) break
            }

            if (!found) {
                foundRow = (idx % size)
                foundCol = ((idx * 3) % size)
            }

            // Normalize coordinates between 0.1f and 0.9f
            val x = (foundCol + 0.5f) / size
            val y = (foundRow + 0.5f) / size

            points.add(
                SigilPoint(
                    x = x,
                    y = y,
                    cellIndex = cellNumber,
                    letter = letter
                )
            )
        }

        if (points.isEmpty()) {
            points.add(SigilPoint(0.5f, 0.5f, 5, 'Ω'))
            points.add(SigilPoint(0.2f, 0.8f, 1, 'C'))
            points.add(SigilPoint(0.8f, 0.2f, 9, 'H'))
        }

        return ForgedSigil(
            name = cleanName,
            planet = planet,
            gematria = gematria,
            kameaSize = size,
            points = points
        )
    }
}
