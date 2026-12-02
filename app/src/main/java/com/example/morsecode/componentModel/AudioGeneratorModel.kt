package com.example.morsecode.componentModel

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlin.math.sin

const val sampleRate = 44100  // standard in audio (CD quality), 44100 measuring points per second

fun getUnitDurationMillis(wpm: Int): Long {
    return (1200 / wpm).toLong()  // 1.2s per letter = 1200ms
}

fun generateTone(frequency: Int, durationMs: Long): ShortArray {
    val numSamples = (durationMs * sampleRate / 1000).toInt()  // samples needed for duration
    val samples = ShortArray(numSamples)  // saves audio data

    for (i in samples.indices) {  // sine tone with desired frequency
        val angle = 2.0 * Math.PI * i / (sampleRate / frequency)
        samples[i] = (sin(angle) * Short.MAX_VALUE).toInt().toShort()
    }

    return samples
}

fun createAudioTrack(): AudioTrack {
    val bufferSize = AudioTrack.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_OUT_MONO,
        AudioFormat.ENCODING_PCM_16BIT
    )

    val audioTrack = AudioTrack.Builder()
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                .build()
        )
        .setAudioFormat(
            AudioFormat.Builder()
                .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                .setSampleRate(sampleRate)
                .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                .build()
        )
        .setBufferSizeInBytes(bufferSize)
        .setTransferMode(AudioTrack.MODE_STREAM)
        .build()

    return audioTrack
}

fun playMorseCode(text: String, wpm: Int, frequency: Int) {
    val morse = toMorse(text)
    val unit = getUnitDurationMillis(wpm)

    val dot = generateTone(frequency, unit)
    val dash = generateTone(frequency, unit * 3)
    val shortPause = ShortArray((unit * sampleRate / 1000).toInt()) // 1 unit pause between dot/dash
    val longPause = ShortArray((unit * 5 * sampleRate / 1000).toInt()) // 5 unit pause

    val audioTrack = createAudioTrack()
    audioTrack.play()

    for (symbol in morse) {
        val tone = when (symbol) {
            '.' -> dot
            '-' -> dash
            ' ' -> shortPause  // extra pause between letters
            '/' -> longPause   // extra pause between words
            else -> continue
        }

        audioTrack.write(tone, 0, tone.size)
        audioTrack.write(shortPause, 0, shortPause.size)  // pause between dot/dash
    }

    audioTrack.stop()
    audioTrack.release()
}
