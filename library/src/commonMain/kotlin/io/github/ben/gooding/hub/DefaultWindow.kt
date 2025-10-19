package io.github.ben.gooding.hub

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

@Composable
fun DefaultDebugWindow(
    title: String,
    textProvider: Flow<List<LogEntry>>? = null,
    modifier: Modifier = Modifier
) {
    val textList = (textProvider ?: emptyFlow()).collectAsState(emptyList()).value
    val state = rememberLazyListState()
    LaunchedEffect(textList) {
        textList.lastIndex.takeIf { it >= 0 }?.let {
            state.animateScrollToItem(it)
        }
    }
    Column(
        modifier.containerModifier(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        DebugWindowTitle(title)
        Spacer(Modifier.height(4.dp))
        LazyColumn(
            contentPadding = PaddingValues(2.dp),
            state = state,
            modifier = Modifier.fillMaxWidth()
        ) {
            items(textList) { item ->
                Column(Modifier.fillMaxWidth()) {
                    Row(Modifier.padding(vertical = 4.dp).fillMaxWidth()) {
                        RowItem(item)
                    }
                    HorizontalDivider()
                }
            }
        }
    }
}

private fun Modifier.containerModifier() = this
    .fillMaxSize()
    .padding(8.dp)
    .border(
        width = 1.dp,
        color = Color.Gray,
        shape = RoundedCornerShape(12.dp)
    )
    .clip(RoundedCornerShape(12.dp))
    .background(Color(0xFFF8F8F8))
    .padding(8.dp)

@Composable
private fun DebugWindowTitle(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        modifier = modifier
            .padding(vertical = 8.dp, horizontal = 4.dp)
    )
}

@Composable
fun RowScope.RowItem(text: LogEntry) {
    val color = when (text.type) {
        LogType.INFO -> Color.Black
        LogType.ERROR -> Color.Red
    }
    Text(text.tag, overflow = TextOverflow.Ellipsis, maxLines = 1, modifier = Modifier.weight(1f))
    Text(text.message, Modifier.weight(4f), color = color)
}


