package com.example.data.sigil

object GematriaEngine {

    private val HEBREW_VALUES = mapOf(
        'א' to 1, 'ב' to 2, 'ג' to 3, 'ד' to 4, 'ה' to 5,
        'ו' to 6, 'ז' to 7, 'ח' to 8, 'ט' to 9, 'י' to 10,
        'כ' to 20, 'ל' to 30, 'מ' to 40, 'נ' to 50, 'ס' to 60,
        'ע' to 70, 'פ' to 80, 'צ' to 90, 'ק' to 100, 'ר' to 200,
        'ש' to 300, 'ת' to 400,
        'ך' to 500, 'ם' to 600, 'ן' to 700, 'ף' to 800, 'ץ' to 900
    )

    fun calculateGematria(input: String): GematriaResult {
        val cleanInput = input.trim().uppercase()
        var total = 0
        var misparGadol = 0
        val letterPairs = mutableListOf<Pair<Char, Int>>()

        for (ch in cleanInput) {
            val valForChar = if (HEBREW_VALUES.containsKey(ch)) {
                HEBREW_VALUES[ch]!!
            } else if (ch in 'A'..'Z') {
                val pos = ch - 'A' + 1
                // Traditional A=1, B=2 ... I=9, J=10, K=20, L=30...
                when {
                    pos <= 9 -> pos
                    pos <= 18 -> (pos - 9) * 10
                    else -> (pos - 18) * 100
                }
            } else if (ch.isDigit()) {
                ch.digitToInt()
            } else {
                0
            }

            if (valForChar > 0) {
                total += valForChar
                misparGadol += if (valForChar >= 100) valForChar * 2 else valForChar
                letterPairs.add(Pair(ch, valForChar))
            }
        }

        val reduction = reduceDigit(total)

        return GematriaResult(
            input = cleanInput,
            standardValue = if (total == 0) 136 else total,
            reductionValue = if (reduction == 0) 1 else reduction,
            misparGadol = if (misparGadol == 0) 272 else misparGadol,
            letterValues = letterPairs
        )
    }

    private fun reduceDigit(value: Int): Int {
        var num = value
        while (num >= 10) {
            var sum = 0
            var temp = num
            while (temp > 0) {
                sum += temp % 10
                temp /= 10
            }
            num = sum
        }
        return num
    }
}
