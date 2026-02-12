package com.maximeesprit.mykmpapp

import android.os.Build

class AndroidWearPlatform : Platform {
    override val name: String = "Android Wear OS " + Build.VERSION.RELEASE
}

actual fun getPlatform(): Platform = AndroidWearPlatform()
