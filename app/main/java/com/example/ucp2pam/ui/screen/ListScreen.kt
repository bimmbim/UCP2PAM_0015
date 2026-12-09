package com.example.ucp2pam.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.ucp2pam.ui.components.hermesTextFieldColors
import com.example.ucp2pam.ui.viewmodel.HewanViewModel
import java.text.NumberFormat
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    vm: HewanViewModel,
    onAdd: () -> Unit,
    onDetail: (Int) -> Unit,
    onLogout: () -> Unit
) {
    val state by vm.state.collectAsState()

    LaunchedEffect(Unit) { vm.load() }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                title = { Text("Katalog TernakKU", color = Color.White) },
                actions = { TextButton(onClick = onLogout) { Text("Logout", color = Color.White) } },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAdd,
                containerColor = Color.White,
                contentColor = Color.Black
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah hewan", tint = Color.Black)
            }
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = state.query,
                onValueChange = { vm.onQueryChange(it) },
                label = { Text("Cari nama atau jenis hewan") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = hermesTextFieldColors()
            )
            Spacer(Modifier.height(12.dp))

            when {
                state.isLoading -> Box(Modifier.fillMaxWidth().padding(32.dp)) {
                    CircularProgressIndicator(Modifier.align(Alignment.Center), color = Color.White)
                }
                state.error != null -> Column {
                    Text(state.error!!, color = MaterialTheme.colorScheme.error)
                    Spacer(Modifier.height(8.dp))
                    Button(onClick = { vm.load() }) { Text("Coba lagi") }
                }
                state.items.isEmpty() -> Text("Belum ada data hewan.", color = Color.White)
                else -> LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.items, key = { it.id }) { hewan ->
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable { onDetail(hewan.id) },
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0E0E0E)),
                            elevation = CardDefaults.cardElevation(0.dp)
                        ) {
                            Column(Modifier.padding(16.dp)) {
                                Text(hewan.nama, style = MaterialTheme.typography.titleMedium, color = Color.White)
                                Text("Jenis: ${hewan.jenis}", color = Color.White)
                                Text("Harga: ${formatRupiah(hewan.harga)}", color = Color.White)
                                Text("Status: ${hewan.status}", color = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

fun formatRupiah(value: Int): String =
    NumberFormat.getCurrencyInstance(Locale("id", "ID")).format(value)