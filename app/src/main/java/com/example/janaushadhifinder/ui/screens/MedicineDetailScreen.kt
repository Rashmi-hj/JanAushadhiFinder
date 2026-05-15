package com.example.janaushadhifinder.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.janaushadhifinder.data.model.Medicine
import com.example.janaushadhifinder.ui.components.*
import com.example.janaushadhifinder.viewmodel.MedicineDetailViewModel
import kotlin.math.roundToInt

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicineDetailScreen(
    medicineId: String, onBack: () -> Unit, onFindStores: () -> Unit,
    viewModel: MedicineDetailViewModel = viewModel()
) {
    val medicine: Medicine? by viewModel.medicine.collectAsStateWithLifecycle()
    val isLoading: Boolean  by viewModel.isLoading.collectAsStateWithLifecycle()

    LaunchedEffect(medicineId) { viewModel.loadMedicine(medicineId) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Medicine Details", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111111)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back", tint = Color(0xFF111111))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        },
        containerColor = Color(0xFFF8FAFE)
    ) { padding ->
        when {
            isLoading -> Box(Modifier.fillMaxSize().padding(padding), Alignment.Center) {
                LoadingIndicator("Loading medicine details...")
            }
            medicine != null -> DetailContent(medicine!!, onFindStores, Modifier.padding(padding))
            else -> Box(Modifier.fillMaxSize().padding(padding), Alignment.Center) {
                EmptyState("💊","Medicine Not Found","Not in our database.")
            }
        }
    }
}

@Composable
private fun DetailContent(medicine: Medicine, onFindStores: () -> Unit, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Box(modifier = Modifier.fillMaxWidth()
            .background(Brush.verticalGradient(listOf(Color(0xFF0D47A1), Color(0xFF1976D2))))
            .padding(20.dp)) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp))
                        .background(Color.White.copy(0.15f)), contentAlignment = Alignment.Center) {
                        Text(medicine.category.icon, fontSize = 28.sp)
                    }
                    Spacer(Modifier.width(14.dp))
                    Column {
                        Text(medicine.brandedName, fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold, color = Color.White)
                        Text(medicine.category.displayName, fontSize = 13.sp,
                            color = Color.White.copy(0.8f))
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(medicine.genericName, fontSize = 14.sp, color = Color.White.copy(0.9f))
                Text(medicine.composition, fontSize = 12.sp, color = Color.White.copy(0.7f))
            }
        }

        Spacer(Modifier.height(16.dp))
        Box(Modifier.padding(horizontal = 16.dp)) { PriceCard(medicine) }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.padding(horizontal = 16.dp)) { InfoCard(medicine) }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.padding(horizontal = 16.dp)) { BulletCard("✅ Uses", medicine.uses, Color(0xFF388E3C)) }
        Spacer(Modifier.height(12.dp))
        Box(Modifier.padding(horizontal = 16.dp)) { BulletCard("⚠️ Side Effects", medicine.sideEffects, Color(0xFFE65100)) }
        Spacer(Modifier.height(16.dp))

        Box(Modifier.padding(horizontal = 16.dp)) {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0FE))) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.QrCode, null, tint = Color(0xFF1565C0), modifier = Modifier.size(28.dp))
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text("Jan-Aushadhi Product Code", fontSize = 11.sp, color = Color(0xFF1565C0))
                        Text(medicine.janAushadhiCode, fontSize = 15.sp,
                            fontWeight = FontWeight.ExtraBold, color = Color(0xFF0D47A1))
                    }
                }
            }
        }
        Spacer(Modifier.height(16.dp))
        Box(Modifier.padding(horizontal = 16.dp)) {
            Button(onClick = onFindStores, modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))) {
                Icon(Icons.Default.LocationOn, null)
                Spacer(Modifier.width(8.dp))
                Text("Find Nearby Jan-Aushadhi Kendra", fontSize = 14.sp, fontWeight = FontWeight.Bold)
            }
        }
        Box(Modifier.padding(16.dp)) {
            Text("⚕️ Always consult a qualified doctor before changing any medication.",
                fontSize = 12.sp, color = Color(0xFF616161))
        }
    }
}

@Composable
private fun PriceCard(medicine: Medicine) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("💰 Price Comparison", fontSize = 16.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF111111))
            Spacer(Modifier.height(14.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                PriceCol("Branded Price", medicine.brandedPrice, medicine.packSize, Color(0xFFD32F2F), Color(0xFFFBE9E7))
                Text("→", fontSize = 22.sp, color = Color(0xFFE65100), modifier = Modifier.padding(top = 20.dp))
                PriceCol("Jan-Aushadhi", medicine.genericPrice, medicine.packSize, Color(0xFF388E3C), Color(0xFFE8F5E9))
            }
            Spacer(Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFE0E0E0))
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text("Your Savings", fontSize = 12.sp, color = Color(0xFF616161))
                    Text("₹${formatPrice(medicine.savings)} per pack", fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold, color = Color(0xFF388E3C))
                }
                Box(modifier = Modifier.clip(RoundedCornerShape(12.dp))
                    .background(Brush.horizontalGradient(listOf(Color(0xFF2E7D32), Color(0xFF43A047))))
                    .padding(horizontal = 16.dp, vertical = 10.dp)) {
                    Text("${medicine.savingsPercentage.roundToInt()}% OFF", fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun PriceCol(label: String, price: Double, pack: String, color: Color, bg: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(bg).padding(12.dp)) {
        Text(label, fontSize = 11.sp, color = color.copy(0.8f))
        Spacer(Modifier.height(4.dp))
        Text("₹${formatPrice(price)}", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = color)
        Text(pack, fontSize = 10.sp, color = color.copy(0.7f))
    }
}

@Composable
private fun InfoCard(medicine: Medicine) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("📋 Medicine Information", fontSize = 16.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF111111))
            Spacer(Modifier.height(10.dp))
            InfoRow("Form", medicine.dosageForm, Icons.Outlined.MedicalServices)
            InfoRow("Strength", medicine.strength, Icons.Outlined.Science)
            InfoRow("Pack Size", medicine.packSize, Icons.Outlined.Inventory)
            InfoRow("Manufacturer", medicine.manufacturer, Icons.Outlined.Factory)
            Spacer(Modifier.height(8.dp))
            Text(medicine.description, fontSize = 13.sp, color = Color(0xFF444466))
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, icon: ImageVector) {
    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = Color(0xFF1565C0), modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(8.dp))
        Text(label, fontSize = 12.sp, color = Color(0xFF616161), modifier = Modifier.width(100.dp))
        Text(value, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = Color(0xFF111111))
    }
}

@Composable
private fun BulletCard(title: String, items: List<String>, bulletColor: Color) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(1.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF111111))
            Spacer(Modifier.height(10.dp))
            items.forEach { item ->
                Row(modifier = Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.Top) {
                    Box(modifier = Modifier.padding(top = 6.dp).size(6.dp)
                        .clip(RoundedCornerShape(3.dp)).background(bulletColor))
                    Spacer(Modifier.width(10.dp))
                    Text(item, fontSize = 13.sp, color = Color(0xFF444466))
                }
            }
        }
    }
}