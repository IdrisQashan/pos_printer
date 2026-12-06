package com.cashier.pos_printer.pos_printer

import com.cashier.pos_printer.PosPrinterPlugin
import io.flutter.embedding.engine.plugins.FlutterPlugin
import org.junit.Test
import org.mockito.ArgumentMatchers.eq
import org.mockito.ArgumentMatchers.isNotNull
import org.mockito.Mockito.RETURNS_DEEP_STUBS
import org.mockito.Mockito.inOrder
import org.mockito.Mockito.mock

class PosPrinterPluginTest {

    @Test
    fun registersAndRemovesReceiptChannelsWithEngine() {
        val binding = mock(FlutterPlugin.FlutterPluginBinding::class.java, RETURNS_DEEP_STUBS)
        val messenger = binding.binaryMessenger
        val plugin = PosPrinterPlugin()

        plugin.onAttachedToEngine(binding)
        plugin.onDetachedFromEngine(binding)

        val channels = listOf("getDeviceManufacture", "start", "printBitmap", "feedPaper", "release")
        for (method in channels) {
            val channel = "dev.flutter.pigeon.pos_printer.PosPrinter.$method"
            val channelCalls = inOrder(messenger)
            channelCalls.verify(messenger).setMessageHandler(eq(channel), isNotNull())
            channelCalls.verify(messenger).setMessageHandler(channel, null)
        }
    }
}
