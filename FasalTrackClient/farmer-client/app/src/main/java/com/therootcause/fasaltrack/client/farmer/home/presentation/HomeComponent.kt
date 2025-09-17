package com.therootcause.fasaltrack.client.farmer.home.presentation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.kanhaji.basics.composables.DynamicFab
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeComponent(
    screenModel: HomeScreenModel
) {
    val listState = rememberLazyListState()
    var fabExpanded by remember { mutableStateOf(true) } // show text initially

    LaunchedEffect(listState) {
        var lastIndex = listState.firstVisibleItemIndex
        var lastOffset = listState.firstVisibleItemScrollOffset

        snapshotFlow { listState.firstVisibleItemIndex to listState.firstVisibleItemScrollOffset }
            .map { (index, offset) ->
                // Flip direction detection for your device: this now treats "scroll up" as index/offset increasing
                val scrollingUp = index > lastIndex || (index == lastIndex && offset > lastOffset)
                lastIndex = index
                lastOffset = offset
                scrollingUp
            }
            .distinctUntilChanged()
            .collect { isScrollingUp ->
                // Hide text on scroll up, show otherwise
                fabExpanded = !isScrollingUp
            }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Home") }) },
        floatingActionButton = { DynamicFab(fabExpanded) },
        modifier = Modifier.fillMaxSize(),
    ) { contentPadding ->
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .padding(contentPadding)
        ) {
            items((1..100).toList()) {
                OutlinedCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                ) {
                    Text("Item $it", modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}