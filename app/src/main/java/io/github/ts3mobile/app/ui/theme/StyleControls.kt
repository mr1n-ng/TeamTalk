package io.github.ts3mobile.app.ui.theme

import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

@Composable
internal fun controlShape(): Shape {
    val style = LocalStyle.current
    return when (style) {
        InterfaceStyle.LCARS -> RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp)
        InterfaceStyle.CYBER, InterfaceStyle.RED -> CutCornerShape(topStart = 14.dp, bottomEnd = 14.dp)
        InterfaceStyle.ZINE -> CutCornerShape(topEnd = 10.dp, bottomStart = 5.dp)
        else -> RoundedCornerShape(style.radius.dp)
    }
}

@Composable
internal fun controlLabel(text: String): String =
    when (LocalStyle.current) {
        InterfaceStyle.LCARS, InterfaceStyle.MANUAL, InterfaceStyle.INDUSTRY, InterfaceStyle.RED,
        InterfaceStyle.CYBER, InterfaceStyle.ZINE, InterfaceStyle.METER, InterfaceStyle.MACHINE,
        -> text.uppercase()
        InterfaceStyle.TERMINAL -> "> $text"
        else -> text
    }
