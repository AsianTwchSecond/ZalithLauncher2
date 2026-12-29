/*
 * Void Launcher 2
 * Copyright (C) 2025-2026 MovTery <movtery228@qq.com> and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 * See the GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.movtery.voidlauncher.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

private fun TextStyle.withPixelUiFont(
    weight: FontWeight = fontWeight ?: FontWeight.Normal
) = copy(
    fontFamily = FontFamily.Monospace,
    fontWeight = weight,
    letterSpacing = if (fontSize >= 20.sp) 0.35.sp else letterSpacing
)

val AppTypography = Typography().let { typography ->
    typography.copy(
        displayLarge = typography.displayLarge.withPixelUiFont(FontWeight.Bold),
        displayMedium = typography.displayMedium.withPixelUiFont(FontWeight.Bold),
        displaySmall = typography.displaySmall.withPixelUiFont(FontWeight.Bold),
        headlineLarge = typography.headlineLarge.withPixelUiFont(FontWeight.Bold),
        headlineMedium = typography.headlineMedium.withPixelUiFont(FontWeight.Bold),
        headlineSmall = typography.headlineSmall.withPixelUiFont(FontWeight.SemiBold),
        titleLarge = typography.titleLarge.withPixelUiFont(FontWeight.SemiBold),
        titleMedium = typography.titleMedium.withPixelUiFont(FontWeight.SemiBold),
        titleSmall = typography.titleSmall.withPixelUiFont(FontWeight.Medium),
        bodyLarge = typography.bodyLarge.withPixelUiFont(),
        bodyMedium = typography.bodyMedium.withPixelUiFont(),
        bodySmall = typography.bodySmall.withPixelUiFont(),
        labelLarge = typography.labelLarge.withPixelUiFont(FontWeight.Medium),
        labelMedium = typography.labelMedium.withPixelUiFont(FontWeight.Medium),
        labelSmall = typography.labelSmall.withPixelUiFont()
    )
}
