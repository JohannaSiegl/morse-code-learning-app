package com.example.morsecode.componentModel

import android.content.Context

fun saveToSharedPreferences(context: Context, key: String, value: String) {
    val sharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
    val editor = sharedPreferences.edit()
    editor.putString(key, value)
    editor.apply()  // save changes
}

fun getFromSharedPreferences(context: Context, key: String): String? {
    val sharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
    // return saved value, returns null if key does not exist
    return sharedPreferences.getString(key, null)
}

// save a value
//saveToSharedPreferences(context, "username", "John")

// get a value
//val username = getFromSharedPreferences(context, "username")

