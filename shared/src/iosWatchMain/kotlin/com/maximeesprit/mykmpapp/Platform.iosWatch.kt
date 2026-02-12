package com.maximeesprit.mykmpapp

import platform.WatchKit.WKInterfaceDevice

class IOSWatchPlatform : Platform {
    override val name: String = "watchOS " + WKInterfaceDevice.currentDevice().systemVersion
}

actual fun getPlatform(): Platform = IOSWatchPlatform()
