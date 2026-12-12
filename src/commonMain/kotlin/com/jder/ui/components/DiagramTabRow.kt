package com.jder.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabIndicatorScope
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.jder.domain.model.DiagramType
import com.jder.strings.Localization
import com.jder.ui.utils.Breakpoints
import com.jder.ui.utils.isCompactHeight
import com.jder.ui.utils.windowSizeMatches

private const val WORD_JOINER = '\u2060'
private val tabMinHeight = 48.dp
private val tabHorizontalPadding = 8.dp
private val tabVerticalPadding = 10.dp
private val tabIndicatorHeight = 3.dp

internal val DiagramType.wrappingLabel: String
    get() = tabLabel.replace("/", "/$WORD_JOINER")

@Composable
fun DiagramTabRow(
    currentType: DiagramType,
    onTypeChange: (DiagramType) -> Unit,
    isModified: (DiagramType) -> Boolean,
    modifier: Modifier = Modifier,
) {
    val isCompactHeight = isCompactHeight()
    val hasRoomForFixedTabs = windowSizeMatches { it.width >= Breakpoints.md } && !isCompactHeight
    val indicator: @Composable TabIndicatorScope.() -> Unit = {
        TabRowDefaults.SecondaryIndicator(
            modifier = Modifier.tabIndicatorOffset(currentType.ordinal),
            height = tabIndicatorHeight,
        )
    }
    val tabs: @Composable () -> Unit = {
        DiagramType.entries.forEach { type ->
            val label = type.wrappingLabel
            Tab(
                selected = currentType == type,
                onClick = { onTypeChange(type) },
                modifier = Modifier.focusProperties { canFocus = false },
            ) {
                Column(
                    modifier =
                        Modifier.heightIn(min = tabMinHeight)
                            .padding(
                                horizontal = tabHorizontalPadding,
                                vertical = tabVerticalPadding,
                            ),
                    verticalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterVertically),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    if (!isCompactHeight) {
                        Icon(type.icon, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                    Text(
                        text = if (isModified(type)) "$label •" else label,
                        style = MaterialTheme.typography.titleSmall,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
    key(Localization.language) {
        if (hasRoomForFixedTabs) {
            SecondaryTabRow(
                selectedTabIndex = currentType.ordinal,
                modifier = modifier,
                contentColor = TabRowDefaults.primaryContentColor,
                indicator = indicator,
                tabs = tabs,
            )
        } else {
            SecondaryScrollableTabRow(
                selectedTabIndex = currentType.ordinal,
                modifier = modifier,
                contentColor = TabRowDefaults.primaryContentColor,
                edgePadding = 0.dp,
                indicator = indicator,
                tabs = tabs,
            )
        }
    }
}
