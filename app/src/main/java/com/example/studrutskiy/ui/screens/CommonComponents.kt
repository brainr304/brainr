package com.example.studrutskiy.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun StudQrPlaceholder(color: Color) {
    Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
        val size = size.width
        val blockSize = size / 10

        // Squares at corners
        drawRect(color, Offset(0f, 0f), Size(blockSize * 3, blockSize * 3))
        drawRect(color, Offset(size - blockSize * 3, 0f), Size(blockSize * 3, blockSize * 3))
        drawRect(color, Offset(0f, size - blockSize * 3), Size(blockSize * 3, blockSize * 3))

        // Random dots
        for (i in 0..15) {
            val x = (Math.random() * 7 + 1).toInt() * blockSize
            val y = (Math.random() * 7 + 1).toInt() * blockSize
            drawRect(color, Offset(x.toFloat(), y.toFloat()), Size(blockSize, blockSize))
        }
    }
}
