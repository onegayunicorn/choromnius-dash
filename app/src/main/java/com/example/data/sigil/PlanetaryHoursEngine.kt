package com.example.data.sigil

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object PlanetaryHoursEngine {

    val CHALDEAN_ORDER = listOf(
        Pair("Saturn", "♄"),
        Pair("Jupiter", "♃"),
        Pair("Mars", "♂"),
        Pair("Sun", "☉"),
        Pair("Venus", "♀"),
        Pair("Mercury", "☿"),
        Pair("Moon", "☽")
    )

    // Day rulers according to weekday (0=Sunday ... 6=Saturday)
    val WEEKDAY_RULERS = listOf("Sun", "Moon", "Mars", "Mercury", "Jupiter", "Venus", "Saturn")

    fun getPlanetaryHoursForToday(): List<PlanetaryHourSlot> {
        val calendar = Calendar.getInstance()
        val weekday = calendar.get(Calendar.DAY_OF_WEEK) - 1 // 0=Sunday
        val ruler = WEEKDAY_RULERS[weekday]

        val rulerIndex = CHALDEAN_ORDER.indexOfFirst { it.first == ruler }.let { if (it == -1) 3 else it }

        val currentHourOfDay = calendar.get(Calendar.HOUR_OF_DAY)
        val sdf = SimpleDateFormat("HH:mm", Locale.US)

        val slots = mutableListOf<PlanetaryHourSlot>()

        for (i in 0..23) {
            val isDay = i in 6..17
            val planetIndex = (rulerIndex + i) % 7
            val p = CHALDEAN_ORDER[planetIndex]

            val startCal = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, i)
                set(Calendar.MINUTE, 0)
            }
            val endCal = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, (i + 1) % 24)
                set(Calendar.MINUTE, 0)
            }

            slots.add(
                PlanetaryHourSlot(
                    hourNumber = i + 1,
                    isDayHour = isDay,
                    planetName = p.first,
                    planetSymbol = p.second,
                    startTimeFormatted = sdf.format(startCal.time),
                    endTimeFormatted = sdf.format(endCal.time),
                    isActive = (i == currentHourOfDay)
                )
            )
        }

        return slots
    }
}
