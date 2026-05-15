package com.example.janaushadhifinder.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.janaushadhifinder.data.model.Medicine
import com.example.janaushadhifinder.ui.components.*
import com.example.janaushadhifinder.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    onSearchClick: () -> Unit,
    onMedicineClick: (String) -> Unit,
    onFindStoresClick: () -> Unit,
    viewModel: HomeViewModel
) {
    val featuredMedicines: List<Medicine> by viewModel.featuredMedicines.collectAsStateWithLifecycle()

    LazyColumn(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFE)),
        contentPadding = PaddingValues(bottom = 24.dp)) {

        item { HeroSection(onSearchClick, onFindStoresClick) }
        item { StatsSection() }
        item { HowItWorksSection() }

        if (featuredMedicines.isNotEmpty()) {
            item {
                Spacer(Modifier.height(8.dp))
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically) {
                        Text("💊 Top Savings", fontSize = 18.sp,
                            fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
                        TextButton(onClick = onSearchClick) {
                            Text("See All", fontSize = 13.sp,
                                fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
            }
            items(featuredMedicines) { medicine: Medicine ->
                Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                    MedicineCard(medicine = medicine, onClick = { onMedicineClick(medicine.id) })
                }
                Spacer(Modifier.height(10.dp))
            }
        }

        item {
            Spacer(Modifier.height(16.dp))
            Box(modifier = Modifier.padding(horizontal = 16.dp)) {
                FindStoresBanner(onFindStoresClick)
            }
        }
    }
}

@Composable
private fun HeroSection(onSearchClick: () -> Unit, onFindStoresClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth().background(
        Brush.verticalGradient(listOf(Color(0xFF0D47A1), Color(0xFF1565C0), Color(0xFF1976D2))))) {
        Column(modifier = Modifier.fillMaxWidth()
            .padding(top = 48.dp, bottom = 32.dp, start = 20.dp, end = 20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.clip(RoundedCornerShape(20.dp))
                    .background(Color.White.copy(alpha = 0.15f))
                    .padding(horizontal = 12.dp, vertical = 6.dp)) {
                Text("🇮🇳", fontSize = 14.sp)
                Spacer(Modifier.width(6.dp))
                Text("Pradhan Mantri Jan-Aushadhi Pariyojana",
                    fontSize = 11.sp, color = Color.White.copy(alpha = 0.9f))
            }
            Spacer(Modifier.height(16.dp))
            Text("Generic Medicines\nSave More, Live Better",
                fontSize = 26.sp, fontWeight = FontWeight.ExtraBold,
                color = Color.White, lineHeight = 34.sp)
            Spacer(Modifier.height(8.dp))
            Text("Find affordable generic alternatives at Jan-Aushadhi Kendras",
                fontSize = 14.sp, color = Color.White.copy(alpha = 0.85f))
            Spacer(Modifier.height(24.dp))
            Button(onClick = onSearchClick,
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White, contentColor = Color(0xFF1565C0))) {
                Icon(Icons.Default.Search, null)
                Spacer(Modifier.width(8.dp))
                Text("Search Branded Medicine", fontSize = 15.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = onFindStoresClick,
                modifier = Modifier.fillMaxWidth().height(48.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                border = BorderStroke(1.5.dp, Color.White.copy(alpha = 0.6f))) {
                Icon(Icons.Default.LocationOn, null)
                Spacer(Modifier.width(8.dp))
                Text("Find Nearby Kendras", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun StatsSection() {
    Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        StatCard("Medicines", "1,900+", Icons.Outlined.MedicalServices,
            Color(0xFF1565C0), Color(0xFFE8F0FE), Modifier.weight(1f))
        StatCard("Kendras", "12,500+", Icons.Outlined.Store,
            Color(0xFF2E7D32), Color(0xFFE8F5E9), Modifier.weight(1f))
        StatCard("Avg Savings", "80%", Icons.Outlined.Savings,
            Color(0xFFE65100), Color(0xFFFFF3E0), Modifier.weight(1f))
    }
}

@Composable
private fun HowItWorksSection() {
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp)) {
        Text("🔍 How It Works", fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
        Spacer(Modifier.height(12.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(1.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                HowStep("1", "Search", "Type your branded medicine name", Icons.Outlined.Search)
                HorizontalDivider(color = Color(0xFFE0E0E0), modifier = Modifier.padding(vertical = 8.dp))
                HowStep("2", "Compare", "See generic alternatives & savings", Icons.Outlined.CompareArrows)
                HorizontalDivider(color = Color(0xFFE0E0E0), modifier = Modifier.padding(vertical = 8.dp))
                HowStep("3", "Find Store", "Locate nearest Jan-Aushadhi Kendra", Icons.Outlined.LocationOn)
            }
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
private fun HowStep(number: String, title: String, subtitle: String, icon: ImageVector) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(36.dp).clip(CircleShape)
            .background(Color(0xFFDEEAFF)), contentAlignment = Alignment.Center) {
            Text(number, fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFF1565C0))
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(title, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111111))
            Text(subtitle, fontSize = 12.sp, color = Color(0xFF444466))
        }
        Icon(icon, null, tint = Color(0xFF1565C0), modifier = Modifier.size(22.dp))
    }
}

@Composable
private fun FindStoresBanner(onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1B5E20))) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("🏥 Find Nearest Kendra", fontSize = 15.sp,
                    fontWeight = FontWeight.Bold, color = Color.White)
                Text("Locate 12,500+ Jan-Aushadhi stores on map",
                    fontSize = 12.sp, color = Color.White.copy(0.8f))
            }
            Icon(Icons.Default.ChevronRight, null, tint = Color.White, modifier = Modifier.size(28.dp))
        }
    }
}