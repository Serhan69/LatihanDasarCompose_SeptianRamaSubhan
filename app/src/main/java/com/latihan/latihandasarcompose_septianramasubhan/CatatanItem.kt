package com.latihan.latihandasarcompose_septianramasubhan

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.latihan.latihandasarcompose_septianramasubhan.ui.theme.LatihanDasarCompose_SeptianRamaSubhanTheme

data class Catatan(
    val id: Int,
    val judul: String,
    val deskripsi: String,
    val isSelesai: Boolean = false
)

@Composable
fun CatatanItem(
    catatan: Catatan,
    onToggleStatus: () -> Unit,
    onDelete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val cardBackgroundColor by animateColorAsState(
        targetValue = if (catatan.isSelesai) Color(0xFFF1F8E9) else MaterialTheme.colorScheme.surfaceVariant,
        label = "cardBackground"
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = cardBackgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Status Toggle Button / Checkbox
            IconButton(
                onClick = onToggleStatus,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = if (catatan.isSelesai) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                    contentDescription = if (catatan.isSelesai) "Tandai Belum Selesai" else "Tandai Selesai",
                    tint = if (catatan.isSelesai) Color(0xFF388E3C) else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(28.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Title & Description
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = catatan.judul,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (catatan.isSelesai) Color(0xFF424242) else MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (catatan.isSelesai) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = catatan.deskripsi,
                    fontSize = 14.sp,
                    color = if (catatan.isSelesai) Color(0xFF757575) else MaterialTheme.colorScheme.onSurfaceVariant,
                    textDecoration = if (catatan.isSelesai) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))

                // Status Badge
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (catatan.isSelesai) Color(0xFFE8F5E9) else Color(0xFFE3F2FD)
                ) {
                    Text(
                        text = if (catatan.isSelesai) "Selesai" else "Belum Selesai",
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        color = if (catatan.isSelesai) Color(0xFF2E7D32) else Color(0xFF1565C0)
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Delete Button
            IconButton(
                onClick = onDelete,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Hapus Kegiatan",
                    tint = MaterialTheme.colorScheme.error.copy(alpha = 0.8f),
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CatatanItemPreview() {
    LatihanDasarCompose_SeptianRamaSubhanTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CatatanItem(
                catatan = Catatan(1, "Belajar Jetpack Compose", "Membuat stateful composable dan lazy column", false),
                onToggleStatus = {},
                onDelete = {}
            )
            CatatanItem(
                catatan = Catatan(2, "Mengerjakan Tugas Pemrograman Mobile", "Implementasi Material 3 dan navigasi", true),
                onToggleStatus = {},
                onDelete = {}
            )
        }
    }
}
