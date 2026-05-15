package com.example.janaushadhifinder.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.janaushadhifinder.data.model.MedicineCategory
import com.example.janaushadhifinder.data.repository.MedicineDatabase
import com.example.janaushadhifinder.ui.components.*

@Composable
fun SavingsScreen(onMedicineClick: (String) -> Unit) {
    val allMedicines  = remember { MedicineDatabase.medicines }
    val avgSavingsPct = allMedicines.map { it.savingsPercentage }.average()
    val categoryStats = allMedicines.groupBy { it.category }
        .map { (cat, list) -> Triple(cat, list.size, list.map { it.savingsPercentage }.average()) }
        .sortedByDescending { it.third }
    val topSavers = allMedicines.sortedByDescending { it.savingsPercentage }.take(5)

    LazyColumn(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFE)),
        contentPadding = PaddingValues(bottom = 24.dp)) {

        // Hero
        item {
            Box(modifier = Modifier.fillMaxWidth()
                .background(Brush.verticalGradient(
                    listOf(Color(0xFF1B5E20), Color(0xFF2E7D32), Color(0xFF388E3C))))
                .padding(24.dp)) {
                Column {
                    Text("💰 Savings Dashboard", fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Text("Healthcare savings with Jan-Aushadhi",
                        fontSize = 14.sp, color = Color.White.copy(0.85f))
                    Spacer(Modifier.height(20.dp))
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween) {
                        HeroStat("Avg Savings",    "${avgSavingsPct.toInt()}%", Modifier.weight(1f))
                        HeroStat("Medicines",      "${allMedicines.size}+",     Modifier.weight(1f))
                        HeroStat("Categories",     "${categoryStats.size}",     Modifier.weight(1f))
                    }
                }
            }
        }

        // Govt info
        item {
            Box(Modifier.padding(16.dp)) {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                        Text("🇮🇳", fontSize = 24.sp)
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("About Jan-Aushadhi", fontSize = 13.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF6D4C00))
                            Text("Launched by Govt of India under PMBI, provides quality generic medicines at up to 90% less than branded prices at 12,500+ Kendras across India.",
                                fontSize = 12.sp, color = Color(0xFF6D4C00))
                        }
                    }
                }
            }
        }

        // Category title
        item {
            Box(Modifier.padding(horizontal = 16.dp)) {
                Text("📊 Savings by Category", fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
            }
            Spacer(Modifier.height(12.dp))
        }

        items(categoryStats) { (category, count, avgPct) ->
            Box(Modifier.padding(horizontal = 16.dp)) {
                CategoryRow(category, count, avgPct)
            }
            Spacer(Modifier.height(8.dp))
        }

        // Top savers title
        item {
            Spacer(Modifier.height(8.dp))
            Box(Modifier.padding(horizontal = 16.dp)) {
                Text("🏆 Highest Savings", fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
            }
            Spacer(Modifier.height(12.dp))
        }

        items(topSavers) { medicine ->
            Box(Modifier.padding(horizontal = 16.dp)) {
                MedicineCard(medicine, { onMedicineClick(medicine.id) })
            }
            Spacer(Modifier.height(10.dp))
        }

        // Share CTA
        item {
            Spacer(Modifier.height(8.dp))
            Box(Modifier.padding(horizontal = 16.dp)) {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0FE))) {
                    Column(modifier = Modifier.padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🌟", fontSize = 32.sp)
                        Spacer(Modifier.height(8.dp))
                        Text("Share Jan-Aushadhi", fontSize = 16.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
                        Text("Help your family and friends save on medicines",
                            fontSize = 12.sp, color = Color(0xFF444466),
                            textAlign = TextAlign.Center)
                        Spacer(Modifier.height(12.dp))
                        Button(onClick = {}, shape = RoundedCornerShape(10.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))) {
                            Icon(Icons.Outlined.Share, null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(6.dp))
                            Text("Share App", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroStat(label: String, value: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
        Text(label, fontSize = 10.sp, color = Color.White.copy(0.8f), textAlign = TextAlign.Center)
    }
}

@Composable
private fun CategoryRow(category: MedicineCategory, count: Int, avgPct: Double) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(44.dp).clip(RoundedCornerShape(10.dp))
                .background(Color(0xFFDEEAFF)), contentAlignment = Alignment.Center) {
                Text(category.icon, fontSize = 22.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                // ✅ Hardcoded color — always visible on MIUI
                Text(category.displayName, fontSize = 13.sp,
                    fontWeight = FontWeight.Bold, color = Color(0xFF111111),
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(if (count == 1) "1 medicine" else "$count medicines",
                    fontSize = 11.sp, color = Color(0xFF616161))
            }
            Spacer(Modifier.width(8.dp))
            Column(horizontalAlignment = Alignment.End, modifier = Modifier.width(88.dp)) {
                Text("${avgPct.toInt()}% avg", fontSize = 12.sp,
                    fontWeight = FontWeight.Bold, color = Color(0xFF388E3C))
                Spacer(Modifier.height(4.dp))
                Box(modifier = Modifier.fillMaxWidth().height(6.dp)
                    .clip(RoundedCornerShape(3.dp)).background(Color(0xFFE8F5E9))) {
                    Box(modifier = Modifier.fillMaxHeight()
                        .fillMaxWidth((avgPct / 100f).toFloat().coerceIn(0f, 1f))
                        .clip(RoundedCornerShape(3.dp))
                        .background(Brush.horizontalGradient(
                            listOf(Color(0xFF2E7D32), Color(0xFFFFB300)))))
                }
            }
        }
    }
}