package com.hamaman.app.ui.theme

import androidx.compose.ui.graphics.Color
import com.hamaman.app.data.entity.RiskLevel

fun riskColor(level: RiskLevel): Color = when (level) {
    RiskLevel.LOW -> Color(0xFF4CAF50)
    RiskLevel.MEDIUM -> Color(0xFFFFC107)
    RiskLevel.HIGH -> Color(0xFFFF5722)
    RiskLevel.CRITICAL -> Color(0xFFD32F2F)
}

fun riskLabel(level: RiskLevel): String = level.labelFa
