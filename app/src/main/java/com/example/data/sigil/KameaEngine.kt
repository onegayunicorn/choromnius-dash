package com.example.data.sigil

object KameaEngine {

    val PLANETARY_CORRESPONDENCES = listOf(
        PlanetaryCorrespondence("Saturn", "♄", 3, 15, 45, "Cassiel", "Agiel", "Zazel", "Lead", "#8E8E93"),
        PlanetaryCorrespondence("Jupiter", "♃", 4, 34, 136, "Sachiel", "Johphiel", "Hismael", "Tin", "#34C759"),
        PlanetaryCorrespondence("Mars", "♂", 5, 65, 325, "Samael", "Graphiel", "Barzabel", "Iron", "#FF3B30"),
        PlanetaryCorrespondence("Sun", "☉", 6, 111, 666, "Michael", "Nakhiel", "Sorath", "Gold", "#FFCC00"),
        PlanetaryCorrespondence("Venus", "♀", 7, 175, 1225, "Haniel", "Hagiel", "Kedemel", "Copper", "#AF52DE"),
        PlanetaryCorrespondence("Mercury", "☿", 8, 260, 2080, "Raphael", "Tiriel", "Taphthartharath", "Quicksilver", "#5856D6"),
        PlanetaryCorrespondence("Moon", "☽", 9, 369, 3321, "Gabriel", "Malkah", "Schad Barschemoth", "Silver", "#007AFF")
    )

    // Mathematically verified planetary kameas
    fun getKameaGrid(planet: String): Array<IntArray> {
        return when (planet.lowercase()) {
            "saturn", "♄" -> arrayOf(
                intArrayOf(4, 9, 2),
                intArrayOf(3, 5, 7),
                intArrayOf(8, 1, 6)
            )
            "jupiter", "♃" -> arrayOf(
                intArrayOf(4, 14, 15, 1),
                intArrayOf(9, 7, 6, 12),
                intArrayOf(5, 11, 10, 8),
                intArrayOf(16, 2, 3, 13)
            )
            "mars", "♂" -> arrayOf(
                intArrayOf(11, 24, 7, 20, 3),
                intArrayOf(4, 12, 25, 8, 16),
                intArrayOf(17, 5, 13, 21, 9),
                intArrayOf(10, 18, 1, 14, 22),
                intArrayOf(23, 6, 19, 2, 15)
            )
            "sun", "☉" -> arrayOf(
                intArrayOf(6, 32, 3, 34, 35, 1),
                intArrayOf(7, 11, 27, 28, 8, 30),
                intArrayOf(19, 14, 16, 15, 23, 24),
                intArrayOf(18, 20, 22, 21, 17, 13),
                intArrayOf(25, 29, 10, 9, 26, 12),
                intArrayOf(36, 5, 33, 4, 2, 31)
            )
            "venus", "♀" -> generateOddMagicSquare(7)
            "mercury", "☿" -> arrayOf(
                intArrayOf(8, 58, 59, 5, 4, 62, 63, 1),
                intArrayOf(49, 15, 14, 52, 53, 11, 10, 56),
                intArrayOf(41, 23, 22, 44, 45, 19, 18, 48),
                intArrayOf(32, 34, 35, 29, 28, 38, 39, 25),
                intArrayOf(40, 26, 27, 37, 36, 30, 31, 33),
                intArrayOf(17, 47, 46, 20, 21, 43, 42, 24),
                intArrayOf(9, 55, 54, 12, 13, 51, 50, 16),
                intArrayOf(64, 2, 3, 61, 60, 6, 7, 57)
            )
            "moon", "☽" -> generateOddMagicSquare(9)
            else -> arrayOf(
                intArrayOf(4, 9, 2),
                intArrayOf(3, 5, 7),
                intArrayOf(8, 1, 6)
            )
        }
    }

    // Mathematical verification helper: returns true if magic square rows, cols, diagonals match constant
    fun verifyKamea(grid: Array<IntArray>): Pair<Boolean, Int> {
        val n = grid.size
        if (n == 0) return Pair(false, 0)
        val targetSum = grid[0].sum()

        // Rows
        for (i in 0 until n) {
            if (grid[i].sum() != targetSum) return Pair(false, targetSum)
        }
        // Columns
        for (j in 0 until n) {
            var colSum = 0
            for (i in 0 until n) {
                colSum += grid[i][j]
            }
            if (colSum != targetSum) return Pair(false, targetSum)
        }
        // Diagonals
        var diag1 = 0
        var diag2 = 0
        for (i in 0 until n) {
            diag1 += grid[i][i]
            diag2 += grid[i][n - 1 - i]
        }
        if (diag1 != targetSum || diag2 != targetSum) return Pair(false, targetSum)

        return Pair(true, targetSum)
    }

    private fun generateOddMagicSquare(n: Int): Array<IntArray> {
        val grid = Array(n) { IntArray(n) }
        var row = 0
        var col = n / 2

        for (num in 1..n * n) {
            grid[row][col] = num
            val nextRow = (row - 1 + n) % n
            val nextCol = (col + 1) % n

            if (grid[nextRow][nextCol] != 0) {
                row = (row + 1) % n
            } else {
                row = nextRow
                col = nextCol
            }
        }
        return grid
    }
}
