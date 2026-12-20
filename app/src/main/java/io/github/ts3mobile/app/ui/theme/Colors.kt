package io.github.ts3mobile.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp

internal fun tailSyncColors(
    dark: Boolean,
    style: InterfaceStyle = InterfaceStyle.LCARS,
) = with(style) {
    val bg = if (dark) base else light
    val text = if (dark) light else base
    val action = if (dark) accent else strong
    val secondary = if (dark) detail else lerp(base, detail, .28f)
    val scheme = if (dark) darkColorScheme() else lightColorScheme()

    fun tone(amount: Float) = lerp(bg, text, amount)
    scheme.copy(
        primary = action, onPrimary = bg,
        primaryContainer = lerp(bg, action, .20f), onPrimaryContainer = text,
        secondary = secondary, onSecondary = bg,
        secondaryContainer = lerp(bg, secondary, .17f), onSecondaryContainer = text,
        tertiary = if (this == InterfaceStyle.LCARS && dark) Color(0xFFA5A9EE) else secondary, onTertiary = bg,
        tertiaryContainer = tone(.14f), onTertiaryContainer = text,
        background = bg, onBackground = text, surface = tone(.025f), onSurface = text,
        surfaceVariant = tone(.12f), onSurfaceVariant = tone(.76f),
        surfaceDim = bg, surfaceBright = tone(.11f),
        surfaceContainerLowest = bg, surfaceContainerLow = tone(.045f),
        surfaceContainer = tone(.065f), surfaceContainerHigh = tone(.09f),
        surfaceContainerHighest = tone(.125f),
        inverseSurface = text, inverseOnSurface = bg, inversePrimary = if (dark) strong else accent,
        outline = tone(.56f), outlineVariant = tone(.26f), surfaceTint = Color.Transparent,
    )
}
