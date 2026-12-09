package com.example.ucp2pam.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.ucp2pam.ui.components.*
import com.example.ucp2pam.ui.viewmodel.HewanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    id: Int,
    vm: HewanViewModel,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current
    var showConfirm by remember { mutableStateOf(false) }
    val hewan = state.selected?.takeIf { it.id == id }

    LaunchedEffect(id) { vm.loadDetail(id) }

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text("Detail Hewan", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            when {
                state.detailLoading -> CircularProgressIndicator(color = Color.White)
                hewan != null -> {
                    Text(hewan.nama, style = MaterialTheme.typography.headlineSmall, color = Color.White)
                    Spacer(Modifier.height(8.dp))
                    Text("Jenis: ${hewan.jenis}", color = Color.White)
                    Text("Tanggal lahir: ${hewan.tanggal_lahir ?: "-"}", color = Color.White)
                    Text("Harga: ${formatRupiah(hewan.harga)}", color = Color.White)
                    Text("Status: ${hewan.status}", color = Color.White)

                    state.actionError?.let {
                        Spacer(Modifier.height(8.dp))
                        Text(it, color = Color(0xFFB00000))
                    }

                    Spacer(Modifier.height(24.dp))
                    GrayscaleFilledButton(
                        text = "Edit",
                        onClick = { onEdit(hewan.id) },
                        enabled = !state.actionLoading,
                        containerColor = Color.White,
                        contentColor = Color.Black
                    )
                    Spacer(Modifier.height(8.dp))
                    GrayscaleOutlinedButton(
                        text = "Hapus",
                        onClick = { showConfirm = true },
                        enabled = !state.actionLoading,
                        borderColor = Color(0xFF7B7B7B),
                        textColor = Color(0xFFFFFFFF)
                    )
                }
                state.actionError != null -> Text(state.actionError!!, color = Color(0xFFB00000))
            }
        }
    }
    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Hapus data?", color = Color.White) },
            text = { Text("Data hewan ini akan dihapus permanen.", color = Color.White) },
            confirmButton = {
                TextButton(onClick = {
                    showConfirm = false
                    vm.delete(id) {
                        Toast.makeText(context, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                        onBack()
                    }
                }) { Text("Hapus", color = Color.Black) }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) { Text("Batal", color = Color.White) }
            }
        )
    }
}