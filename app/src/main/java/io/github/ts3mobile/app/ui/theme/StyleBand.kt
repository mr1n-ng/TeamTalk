package io.github.ts3mobile.app.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.unit.dp

@Composable
internal fun StyleBand(
    style: InterfaceStyle = LocalStyle.current,
    compact: Boolean = false,
) {
    Canvas(Modifier.fillMaxWidth().height(if (compact) 14.dp else 26.dp)) {
        val w = size.width
        val h = size.height
        val a = style.accent
        val b = style.detail
        val gap = minOf(3.dp.toPx(), w * .015f)

        fun bar(
            x: Float,
            end: Float,
            color: Color,
            y: Float = 0f,
            bottom: Float = 1f,
            radius: Float = 0f,
        ) {
            drawRoundRect(color, Offset(x * w, y * h), Size((end - x) * w, (bottom - y) * h), CornerRadius(radius))
        }

        when (style) {
            InterfaceStyle.LCARS -> {
                val r = minOf(h, w * .15f)
                val elbow =
                    Path().apply {
                        moveTo(0f, h)
                        quadraticBezierTo(0f, 0f, r, 0f)
                        lineTo(w * .50f, 0f)
                        lineTo(w * .50f, h * .49f)
                        lineTo(w * .19f, h * .49f)
                        quadraticBezierTo(w * .14f, h * .49f, w * .14f, h)
                        close()
                    }
                drawPath(elbow, b)
                bar(.5f + gap / w, .68f, Color(0xFFFFAC85), bottom = .49f)
                bar(.68f + gap / w, .80f, a, bottom = .49f)
                bar(.80f + gap / w, 1f, Color(0xFFA5A9EE), bottom = .49f, radius = h / 4)
                bar(.22f, .29f, a, .79f, 1f, h)
                bar(.30f, .98f, b, .79f, 1f)
            }
            InterfaceStyle.CYBER, InterfaceStyle.RED, InterfaceStyle.INDUSTRY -> {
                val count = if (style == InterfaceStyle.RED) 3 else 14
                val width = .43f * w / count
                repeat(count) {
                    val x = it * width
                    drawLine(if (it % 3 == 0) b else a, Offset(x + width * .4f, h), Offset(x + width, 0f), width * .54f)
                }
                bar(.46f, 1f, if (style == InterfaceStyle.RED) b else a, .30f, .66f)
            }
            InterfaceStyle.METER, InterfaceStyle.MACHINE -> {
                val count = if (style == InterfaceStyle.METER) 41 else 16
                repeat(count) {
                    bar(it.toFloat() / count, (it + .72f) / count, if (it > count * .78) b else a, if (it % 5 == 0) 0f else .45f)
                }
            }
            InterfaceStyle.TERMINAL -> {
                repeat(27) { bar(it / 30f, (it + .65f) / 30, a, .46f, .57f) }
                bar(.93f, .97f, a, .15f, .85f)
            }
            InterfaceStyle.DESKTOP -> {
                bar(0f, 1f, Color.LightGray)
                bar(0f, 1f, Color.White, bottom = .14f)
                bar(0f, 1f, Color.Gray, .86f)
                bar(.02f, .87f, style.base, .2f, .79f)
                bar(.9f, .98f, Color.DarkGray, .3f, .68f)
            }
            InterfaceStyle.ZINE ->
                repeat(18) {
                    bar(it / 18f, (it + 1f) / 18, if (it % 4 == 0) b else a, (it * 7 % 5) * .09f, 1f - (it % 3) * .13f)
                }
            InterfaceStyle.PRESS, InterfaceStyle.BOOK -> {
                bar(0f, 1f, a, .39f, if (style == InterfaceStyle.PRESS) .59f else .44f)
                if (style == InterfaceStyle.PRESS) bar(0f, 1f, a, .74f, .80f) else drawCircle(b, h * .19f, center)
            }
            InterfaceStyle.SWISS, InterfaceStyle.MANUAL -> {
                bar(0f, .18f, b)
                bar(.2f, 1f, a, .78f)
                if (style == InterfaceStyle.MANUAL) repeat(8) { bar(.21f + it * .1f, .22f + it * .1f, a, .1f, .6f) }
            }
            InterfaceStyle.BENTO -> {
                bar(0f, .55f, a, radius = h * .3f)
                bar(.57f, .76f, b, radius = h * .3f)
                bar(.78f, 1f, style.light, radius = h * .3f)
            }
            InterfaceStyle.BRAUN, InterfaceStyle.QUIET -> {
                bar(0f, .77f, b, .46f, .54f)
                val count = if (style == InterfaceStyle.QUIET) 1 else 3
                repeat(count) { drawCircle(if (it == 0) a else b, minOf(h * .31f, w * .027f), Offset((.96f - it * .065f) * w, h / 2)) }
            }
        }
    }
}
