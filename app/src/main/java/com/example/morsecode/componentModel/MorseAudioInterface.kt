package com.example.morsecode.componentModel

interface MorseAudioInterface {
    fun playMorseCode(text: String, wpm: Int, frequency: Int)
}