package com.latihan.latihandasarcompose_septianramasubhan

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.DoneAll
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Title
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.latihan.latihandasarcompose_septianramasubhan.ui.theme.LatihanDasarCompose_SeptianRamaSubhanTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatanScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current

    // State for form inputs
    var judulInput by remember { mutableStateOf("") }
    var deskripsiInput by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    // State for list of activities (default initial items for preview/demo)
    val daftarCatatan = remember {
        mutableStateListOf(
            Catatan(1, "Belajar Jetpack Compose", "Memahami konsep State (remember & mutableStateOf) dan LazyColumn", false),
            Catatan(2, "Praktikum Pemrograman Mobile", "Membuat aplikasi catatan aktivitas belajar mahasiswa", true)
        )
    }

    // Computed properties for summary
    val totalKegiatan = daftarCatatan.size
    val kegiatanSelesai = daftarCatatan.count { it.isSelesai }

    val purplePrimary = Color(0xFF6750A4)
    val lightBlue = Color(0xFF0288D1)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Latihan Dasar Compose",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = purplePrimary
                )
            )
        },
        modifier = modifier
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Student Header Card
            StudentHeaderCard()

            // Form Input Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Tambah Kegiatan Baru",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = purplePrimary
                    )

                    // TextField Judul
                    OutlinedTextField(
                        value = judulInput,
                        onValueChange = {
                            judulInput = it
                            if (it.isNotBlank()) showError = false
                        },
                        label = { Text("Judul Kegiatan") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Title, contentDescription = "Judul Icon", tint = purplePrimary)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true,
                        isError = showError && judulInput.isBlank(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
                    )

                    // TextField Deskripsi
                    OutlinedTextField(
                        value = deskripsiInput,
                        onValueChange = {
                            deskripsiInput = it
                            if (it.isNotBlank()) showError = false
                        },
                        label = { Text("Deskripsi Kegiatan") },
                        leadingIcon = {
                            Icon(imageVector = Icons.Default.Description, contentDescription = "Deskripsi Icon", tint = lightBlue)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = 3,
                        isError = showError && deskripsiInput.isBlank(),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                        keyboardActions = KeyboardActions(
                            onDone = { keyboardController?.hide() }
                        )
                    )

                    if (showError) {
                        Text(
                            text = "Judul dan deskripsi kegiatan tidak boleh kosong!",
                            color = MaterialTheme.colorScheme.error,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }

                    // Button Tambah Kegiatan
                    Button(
                        onClick = {
                            if (judulInput.isBlank() || deskripsiInput.isBlank()) {
                                showError = true
                                Toast.makeText(context, "Judul dan deskripsi harus diisi!", Toast.LENGTH_SHORT).show()
                            } else {
                                val newId = if (daftarCatatan.isEmpty()) 1 else (daftarCatatan.maxOf { it.id } + 1)
                                daftarCatatan.add(
                                    0, // Add to top
                                    Catatan(
                                        id = newId,
                                        judul = judulInput.trim(),
                                        deskripsi = deskripsiInput.trim(),
                                        isSelesai = false
                                    )
                                )
                                judulInput = ""
                                deskripsiInput = ""
                                showError = false
                                keyboardController?.hide()
                                Toast.makeText(context, "Kegiatan berhasil ditambahkan!", Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = purplePrimary)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Tambah Icon",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Tambah Kegiatan",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Summary & Section Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.ListAlt,
                        contentDescription = "List Icon",
                        tint = purplePrimary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Daftar Kegiatan",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                // Completed Counter Badge
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xFFE1F5FE)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.DoneAll,
                            contentDescription = "Completed Icon",
                            tint = lightBlue,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Selesai: $kegiatanSelesai / $totalKegiatan",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = lightBlue
                        )
                    }
                }
            }

            // LazyColumn for Activity List or Empty State
            if (daftarCatatan.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(24.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.ListAlt,
                            contentDescription = "Empty Icon",
                            tint = Color.Gray.copy(alpha = 0.5f),
                            modifier = Modifier.size(64.dp)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Belum ada kegiatan belajar",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Silakan tambahkan kegiatan melalui form di atas.",
                            fontSize = 14.sp,
                            color = Color.Gray.copy(alpha = 0.8f),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(
                        items = daftarCatatan,
                        key = { it.id }
                    ) { catatan ->
                        CatatanItem(
                            catatan = catatan,
                            onToggleStatus = {
                                val index = daftarCatatan.indexOfFirst { it.id == catatan.id }
                                if (index != -1) {
                                    daftarCatatan[index] = catatan.copy(isSelesai = !catatan.isSelesai)
                                }
                            },
                            onDelete = {
                                daftarCatatan.remove(catatan)
                                Toast.makeText(context, "Kegiatan dihapus", Toast.LENGTH_SHORT).show()
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatatanScreenPreview() {
    LatihanDasarCompose_SeptianRamaSubhanTheme {
        CatatanScreen()
    }
}
