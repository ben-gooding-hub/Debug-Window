package io.github.ben.gooding.hub

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.animateBounds
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.LookaheadScope
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DebugWindowContainer(
    isEnabled: Boolean,
    minWidth: Dp = 750.dp,
    modifier: Modifier = Modifier,
    debugWindow: @Composable () -> Unit = { DefaultDebugWindow("Debug Window") },
    content: @Composable () -> Unit
) {
    if (isEnabled) {
        BoxWithConstraints(modifier) {
            val isVisible = maxWidth >= minWidth
            Row(Modifier.fillMaxWidth()) {
                LookaheadScope {
                    Box(Modifier.weight(1f).animateBounds(this)) {
                        content()
                    }
                    AnimatedVisibility(
                        visible = isVisible,
                        modifier = Modifier.weight(1f),
                        enter = slideInHorizontally { fullWidth -> fullWidth },
                        exit = slideOutHorizontally { fullWidth -> fullWidth }
                    ) {
                        debugWindow()
                    }
                }
            }
        }
    } else {
        content()
    }
}



