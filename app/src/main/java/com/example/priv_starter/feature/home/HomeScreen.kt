package com.example.priv_starter.feature.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ListItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.priv_starter.R
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onOpen: (Int) -> Unit, vm: HomeViewModel = koinViewModel()) {
    val state by vm.state.collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Text(stringResource(R.string.nav_home))
            })
        }
    ) { pad ->
        Box(
            Modifier.padding(pad).fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            when (val s = state) {
                HomeUiState.Loading -> CircularProgressIndicator()
                is HomeUiState.Error -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(stringResource(s.message))
                    Button(onClick = vm::load) { Text(stringResource(R.string.retry)) }
                }
                is HomeUiState.Success -> LazyColumn(Modifier.fillMaxSize()) {
                    items(s.posts, key = { it.id }) { p ->
                        ListItem(
                            headlineContent = { Text(p.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            supportingContent = { Text(p.body, maxLines = 2, overflow = TextOverflow.Ellipsis) },
                            modifier = Modifier.clickable { onOpen(p.id) },
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}