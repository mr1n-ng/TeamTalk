package io.github.ts3mobile.app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.ts3mobile.app.R
import io.github.ts3mobile.app.Ts3MobileApplication
import io.github.ts3mobile.app.appearance.ThemeMode

@Composable
internal fun StylePicker(
    enabled: Boolean,
    onMode: (ThemeMode) -> Unit,
) {
    val app = LocalContext.current.applicationContext as? Ts3MobileApplication ?: return
    val current = LocalStyle.current
    var open by rememberSaveable { mutableStateOf(false) }
    val title = stringResource(R.string.interface_style)
    OutlinedButton(onClick = { open = true }, enabled = enabled, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.weight(1f)) {
            Text(title)
            Text(stringResource(R.string.interface_style_hint), style = MaterialTheme.typography.bodySmall)
        }
        Text(current.title, style = MaterialTheme.typography.titleMedium, modifier = Modifier.weight(1f))
    }
    if (!open) return
    AlertDialog(
        onDismissRequest = { open = false },
        title = { Text(title) },
        confirmButton = {
            TextButton(onClick = { open = false }) { Text(stringResource(android.R.string.cancel)) }
        },
        text = {
            LazyColumn(
                state = rememberLazyListState(current.ordinal / 2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                InterfaceStyle.entries.groupBy { it.collection }.forEach { (name, designs) ->
                    item(key = name) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(name, style = MaterialTheme.typography.titleSmall)
                            designs.forEach { style ->
                                StyleSample(style, current == style) {
                                    open = false
                                    app.designs.select(style)
                                    onMode(if (style.night) ThemeMode.DARK else ThemeMode.LIGHT)
                                }
                            }
                        }
                    }
                }
            }
        },
    )
}

@Composable
private fun StyleSample(
    style: InterfaceStyle,
    selected: Boolean,
    choose: () -> Unit,
) {
    val colors = tailSyncColors(style.night, style)
    Surface(
        onClick = choose,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(style.radius.dp),
        color = colors.background,
        contentColor = colors.onBackground,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) MaterialTheme.colorScheme.primary else colors.outline),
    ) {
        Column {
            Box(Modifier.fillMaxWidth().background(style.base).padding(horizontal = 8.dp, vertical = 5.dp)) {
                StyleBand(style, compact = true)
            }
            Row(
                Modifier.padding(10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(style.title, Modifier.weight(1f), fontFamily = style.font, style = MaterialTheme.typography.titleMedium)
                if (selected) Text("✓", color = colors.primary)
                Box(Modifier.fillMaxWidth(.12f).height(12.dp).background(colors.primary, RoundedCornerShape(style.radius.dp)))
            }
        }
    }
}
