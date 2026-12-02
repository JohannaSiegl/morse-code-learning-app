package com.example.morsecode

import com.example.morsecode.componentModel.generateTone
import com.example.morsecode.componentModel.getUnitDurationMillis
import org.junit.Assert.*
import org.junit.Test

class AudioGeneratorModelTest {

    @Test
    fun testGetUnitDurationMillis() {
        assertEquals(60L, getUnitDurationMillis(20))  // 1200 / 20
    }

    @Test
    fun testGenerateTone_length() {
        val tone = generateTone(frequency = 800, durationMs = 100)
        assertEquals(4410, tone.size)  // 100 * 44100 / 1000
    }

}
