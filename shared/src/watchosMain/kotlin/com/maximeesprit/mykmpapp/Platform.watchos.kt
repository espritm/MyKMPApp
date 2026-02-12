package com.maximeesprit.mykmpapp

import platform.WatchKit.WKInterfaceDevice

class WatchOSPlatform : Platform {
    override val name: String = "watchOS " + WKInterfaceDevice.currentDevice().systemVersion
}

actual fun getPlatform(): Platform = WatchOSPlatform()

