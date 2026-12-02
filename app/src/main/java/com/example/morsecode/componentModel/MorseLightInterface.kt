package com.example.morsecode.componentModel

import android.app.Activity

interface MorseLightInterface {
    fun showMorseLight(
        activity: Activity,
        text: String,
        wpm: Int,
        flashBackground: (duration: Long) -> Unit
    )
}