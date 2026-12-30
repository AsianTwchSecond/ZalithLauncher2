/*
 * Zalith Launcher 2
 * Copyright (C) 2025-2026 MovTery and contributors
 * Licensed under GPL-3.0-or-later.
 */

package com.movtery.zalithlauncher.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.surfaceColorAtElevation
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.movtery.zalithlauncher.setting.enums.isLauncherInDarkTheme
import com.movtery.zalithlauncher.ui.components.influencedByBackgroundColor

private val VoidBackground = Color(0xFF20242D)
private val VoidSurface = Color(0xFF292F3A)
private val VoidItem = Color(0xFF343C49)
private val VoidText = Color(0xFFE8EDF5)
private val VoidMuted = Color(0xFFABB6C7)
private val VoidBlue = Color(0xFF398BFF)

@Composable
fun backgroundColor(): Color = VoidBackground

@Composable
fun onBackgroundColor(): Color = VoidMuted

@Composable
fun cardColor(
    influencedByBackground: Boolean = true
): Color = influencedByBackgroundColor(
    color = VoidSurface,
    enabled = influencedByBackground
)

@Composable
fun onCardColor(): Color = VoidText

@Composable
fun cardTitleColor(
    alpha: Float = 0.5f
): Color = VoidBackground.copy(alpha = alpha)

@Composable
fun itemColor(
    influencedByBackground: Boolean = true,
    isDark: Boolean = isLauncherInDarkTheme()
): Color = influencedByBackgroundColor(
    color = VoidItem,
    enabled = influencedByBackground
)

@Composable
fun onItemColor(): Color = VoidText