package io.github.ts3mobile.app.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.max
import kotlin.math.min

class ColorsTest {
    @Test fun lcarsDayModeUsesWarmSurfacesAndAmberAccents() {
        val scheme = tailSyncColors(dark = false)
        assertTrue(scheme.background.red > scheme.background.green)
        assertTrue(scheme.background.green > scheme.background.blue)
        assertTrue(scheme.surface.red > scheme.surface.blue)
        assertTrue(scheme.primary.red > scheme.primary.green && scheme.primary.green > scheme.primary.blue)
    }

    @Test fun lightAndDarkTextPairsHaveReadableContrast() {
        for (style in InterfaceStyle.entries) {
            for (dark in listOf(false, true)) {
                val scheme = tailSyncColors(dark, style)
                listOf(
                    scheme.onSurface to scheme.surface,
                    scheme.onBackground to scheme.background,
                    scheme.onSurfaceVariant to scheme.surfaceVariant,
                    scheme.onSurface to scheme.surfaceContainerHighest,
                    scheme.onPrimary to scheme.primary,
                    scheme.onSecondary to scheme.secondary,
                    scheme.onPrimaryContainer to scheme.primaryContainer,
                    scheme.onErrorContainer to scheme.errorContainer,
                    scheme.primary to scheme.background,
                    style.accent to style.base,
                ).forEach { (text, background) ->
                    assertTrue("$style dark=$dark $text on $background", contrast(text, background) >= 4.5f)
                }
            }
        }
    }

    @Test fun designsRoundTripAndUnknownStylesDefaultToLcars() {
        val groups = InterfaceStyle.entries.groupBy { it.collection }
        assertTrue(groups.size == 8 && groups.values.all { it.size == 2 })
        InterfaceStyle.entries.forEach { assertTrue(InterfaceStyle.restore(it.name) == it) }
        assertTrue(InterfaceStyle.restore(null) == InterfaceStyle.LCARS)
        assertTrue(InterfaceStyle.restore("unknown") == InterfaceStyle.LCARS)
    }

    private fun contrast(
        first: Color,
        second: Color,
    ): Float {
        val a = first.luminance()
        val b = second.luminance()
        return (max(a, b) + 0.05f) / (min(a, b) + 0.05f)
    }
}
