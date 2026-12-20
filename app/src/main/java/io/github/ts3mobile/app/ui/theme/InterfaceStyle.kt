package io.github.ts3mobile.app.ui.theme

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import io.github.ts3mobile.app.R

internal enum class Face { CONDENSED, SANS, MONO, SERIF }

internal enum class InterfaceStyle(
    val title: String,
    val collection: String,
    val night: Boolean,
    val face: Face,
    val radius: Int,
    val ink: Long,
    val paper: Long,
    val luminous: Long,
    val print: Long,
    val highlight: Long,
) {
    LCARS("LCARS", "Futures That Never Happened", true, Face.CONDENSED, 3, 0x09090B, 0xFFF2D8, 0xFFC16A, 0x8B3C08, 0xC59BD8),
    CYBER("Cyberpunk", "Futures That Never Happened", true, Face.MONO, 0, 0x0B0920, 0xE7FCFF, 0x47FBE1, 0x006064, 0xFF61AE),
    SWISS("Swiss Style", "Foundations", false, Face.SANS, 0, 0x151515, 0xFAFAF8, 0xFF7862, 0xBD2415, 0xFF4F39),
    PRESS("Newspaper Editorial", "Foundations", false, Face.SERIF, 0, 0x191B20, 0xFAF5E9, 0xF9DDA8, 0x322B24, 0xDB8876),
    BRAUN("Braun Functionalism", "Systems of Order", false, Face.SANS, 8, 0x222522, 0xF3F2EB, 0xFFAB54, 0x964300, 0xA7C797),
    METER("Instrumentation", "Systems of Order", true, Face.MONO, 5, 0x0A1921, 0xE4F6F7, 0x55DBFF, 0x005B79, 0xF6CE64),
    TERMINAL("Terminal UI", "Forgotten Computers", true, Face.MONO, 0, 0x03110C, 0xC5FFD8, 0x60F69F, 0x00552B, 0x90D5A2),
    DESKTOP("Windows 95", "Forgotten Computers", false, Face.SANS, 0, 0x000950, 0xE2E3E4, 0xFFFFFF, 0x000080, 0x79D4CF),
    RED("Constructivism", "Against the Grid", false, Face.CONDENSED, 0, 0x181615, 0xF7EAD1, 0xFF8367, 0xAE2013, 0xFF4937),
    ZINE("Punk Zine", "Against the Grid", true, Face.CONDENSED, 0, 0x131115, 0xFFFAF1, 0xEEFF51, 0x66164B, 0xFF80BD),
    BOOK("Luxury Editorial", "The Printed Interface", false, Face.SERIF, 2, 0x221721, 0xFFF8F3, 0xEBC89A, 0x703558, 0xD6A4BF),
    MANUAL("Technical Manual", "The Printed Interface", false, Face.MONO, 2, 0x0D2441, 0xF2F7FC, 0xA0D4FF, 0x004C90, 0xFFAB66),
    BENTO("Bento UI", "Contemporary Digital", false, Face.SANS, 22, 0x1C1736, 0xF7F4FF, 0xBFAAFF, 0x5834B5, 0x83E2CD),
    INDUSTRY("Dark Industrial", "Contemporary Digital", true, Face.CONDENSED, 4, 0x12161B, 0xF2F3F5, 0xFFB046, 0x854200, 0xFF764E),
    QUIET("Quiet Computing", "Original Studies", false, Face.SERIF, 18, 0x142C29, 0xF4F7EF, 0xADDEC4, 0x246145, 0xBED3A1),
    MACHINE("Mechanical Digitalism", "Original Studies", true, Face.MONO, 9, 0x201B1B, 0xF8EFE1, 0xFF996A, 0x8F3319, 0xACC6D5),
    ;

    val base get() = Color(ink or 0xFF000000)
    val light get() = Color(paper or 0xFF000000)
    val accent get() = Color(luminous or 0xFF000000)
    val strong get() = Color(print or 0xFF000000)
    val detail get() = Color(highlight or 0xFF000000)
    val font get() =
        when (face) {
            Face.CONDENSED -> condensedFont
            Face.SANS -> FontFamily.SansSerif
            Face.MONO -> FontFamily.Monospace
            Face.SERIF -> FontFamily.Serif
        }

    companion object {
        fun restore(key: String?) = entries.firstOrNull { it.name == key } ?: LCARS
    }
}

private val condensedFont by lazy { FontFamily(Font(R.font.antonio)) }
internal val LocalStyle = staticCompositionLocalOf { InterfaceStyle.LCARS }

internal class StyleStore(context: Context) {
    private val preferences = context.getSharedPreferences("private_talk_design", Context.MODE_PRIVATE)
    var current by mutableStateOf(InterfaceStyle.restore(preferences.getString("style", null)))
        private set

    fun select(style: InterfaceStyle) {
        preferences.edit().putString("style", style.name).apply()
        current = style
    }
}
