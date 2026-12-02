package com.example.morsecode

import com.example.morsecode.componentModel.toMorse
import org.junit.Assert.*
import org.junit.Test

class MoseDataModelTest {

    @Test
    fun testToMose_lowercaseWord() {
        val input = "hello"
        val expected = ".... . .-.. .-.. ---"
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMorse_uppercaseWord() {
        val input = "SOS"
        val expected = "... --- ..."
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMorse_number() {
        val input = "123"
        val expected = ".---- ..--- ...--"
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMorse_wordsWithSpaces() {
        val input = "HELLO WORLD"
        val expected = ".... . .-.. .-.. --- / .-- --- .-. .-.. -.."
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMose_mixedCaseAndDigits() {
        val input = "hello 123"
        val expected = ".... . .-.. .--. / ....- ..---"
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMose_emptyString() {
        val input = ""
        val expected = ""
        val result = toMorse(input)
        assertEquals(expected, result)
    }

    @Test
    fun testToMorse_ignoreUnsupportedCharacters() {
        val input = "Hi!"
        val expected = ".... .."  // '!' wird ignoriert
        val result = toMorse(input)
        assertEquals(expected, result)
    }
}
