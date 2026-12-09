package com.example.ucp2pam.ui.screen

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ucp2pam.data.model.HewanRequest
import com.example.ucp2pam.ui.components.*
import com.example.ucp2pam.ui.viewmodel.HewanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormScreen(
    id: Int?,              // null = tambah baru, ada nilai = edit
    vm: HewanViewModel,
    onDone: () -> Unit,
    onBack: () -> Unit
) {
    val state by vm.state.collectAsState()
    val context = LocalContext.current
    val selected = state.selected?.takeIf { it.id == id }

    LaunchedEffect(id) {
        vm.clearActionError()
        if (id != null) vm.loadDetail(id)
    }

    var nama by remember(selected?.id) { mutableStateOf(selected?.nama ?: "") }
    var jenis by remember(selected?.id) { mutableStateOf(selected?.jenis ?: "") }
    var tanggal by remember(selected?.id) { mutableStateOf(selected?.tanggal_lahir ?: "") }
    var harga by remember(selected?.id) { mutableStateOf(selected?.harga?.toString() ?: "") }
    var status by remember(selected?.id) { mutableStateOf(selected?.status ?: "tersedia") }
    var localError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = Color.Black,
        contentColor = Color.White,
        topBar = {
            TopAppBar(
                title = { Text(if (id == null) "Tambah Hewan" else "Edit Hewan", color = Color.White) },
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
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.Top
        ) {
            OutlinedTextField(
                value = nama, onValueChange = { nama = it },
                label = { Text("Nama") }, singleLine = true, modifier = Modifier.fillMaxWidth(),
                colors = hermesTextFieldColors()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = jenis, onValueChange = { jenis = it },
                label = { Text("Jenis (sapi, kambing, ayam, ...)") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = hermesTextFieldColors()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = tanggal, onValueChange = { tanggal = it },
                label = { Text("Tanggal lahir (yyyy-MM-dd, boleh kosong)") }, singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                colors = hermesTextFieldColors()
            )
            Spacer(Modifier.height(12.dp))
            OutlinedTextField(
                value = harga, onValueChange = { harga = it.filter { c -> c.isDigit() } },
                label = { Text("Harga (Rp)") }, singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth(),
                colors = hermesTextFieldColors()
            )
            Spacer(Modifier.height(12.dp))

            Text("Status", color = Color.White)
            listOf("tersedia", "terjual").forEach { opt ->
                StatusOption(
                    label = opt,
                    selected = status == opt,
                    onClick = { status = opt },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
            }

            (localError ?: state.actionError)?.let {
                Spacer(Modifier.height(8.dp))
                Text(it, color = Color(0xFFB00000))
            }

            Spacer(Modifier.height(16.dp))
            GrayscaleFilledButton(
                text = "Simpan",
                enabled = !state.actionLoading,
                onClick = {
                    val hargaInt = harga.toIntOrNull()
                    val dateOk = tanggal.isBlank() || Regex("""\d{4}-\d{2}-\d{2}""").matches(tanggal.trim())
                    localError = when {
                        nama.isBlank() -> "Nama wajib diisi"
                        jenis.isBlank() -> "Jenis wajib diisi"
                        hargaInt == null || hargaInt <= 0 -> "Harga harus berupa angka lebih dari 0"
                        !dateOk -> "Format tanggal harus yyyy-MM-dd"
                        else -> null
                    }
                    if (localError == null) {
                        val req = HewanRequest(
                            nama = nama.trim(),
                            jenis = jenis.trim(),
                            tanggal_lahir = tanggal.trim().ifBlank { null },
                            harga = if (hargaInt != null) hargaInt else 0,
                            status = status
                        )
                        vm.save(id, req) {
                            Toast.makeText(context, "Data berhasil disimpan", Toast.LENGTH_SHORT).show()
                            onDone()
                        }
                    }
                },
                containerColor = Color.White,
                contentColor = Color.Black
            )
        }
    }
}