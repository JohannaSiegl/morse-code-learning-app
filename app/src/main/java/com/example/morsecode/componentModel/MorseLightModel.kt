package com.example.morsecode.componentModel

import android.app.Activity
import android.content.Context
import android.hardware.camera2.CameraManager

fun showMorseLight(
    activity: Activity,
    text: String,
    wpm: Int,
    flashBackground: (duration: Long) -> Unit
) {
    val morse = toMorse(text)
    val unit = getUnitDurationMillis(wpm)
    val cameraManager = activity.getSystemService(Context.CAMERA_SERVICE) as CameraManager
    val cameraId = cameraManager.cameraIdList.firstOrNull { id ->
        cameraManager.getCameraCharacteristics(id)
            .get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
    }

    Thread {
        for (symbol in morse) {
            when (symbol) {
                '.' -> {
                    cameraId?.let { toggleFlash(cameraManager, it, true) }
                    flashBackground(unit)
                    Thread.sleep(unit)
                    cameraId?.let { toggleFlash(cameraManager, it, false) }
                    Thread.sleep(unit)
                }
                '-' -> {
                    cameraId?.let { toggleFlash(cameraManager, it, true) }
                    flashBackground(unit * 3)
                    Thread.sleep(unit * 3)
                    cameraId?.let { toggleFlash(cameraManager, it, false) }
                    Thread.sleep(unit)
                }
                ' ' -> Thread.sleep(unit * 3)
                '/' -> Thread.sleep(unit * 7)
            }
        }
    }.start()
}

private fun toggleFlash(cameraManager: CameraManager, cameraId: String, enable: Boolean) {
    try {
        cameraManager.setTorchMode(cameraId, enable)
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

