package com.example.janaushadhifinder.ui.components

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.janaushadhifinder.data.model.JanAushadhiStore
import com.example.janaushadhifinder.data.model.Medicine
import kotlin.math.roundToInt

// ── Medicine Card ──────────────────────────────────────────────────────────
@Composable
fun MedicineCard(medicine: Medicine, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().shadow(2.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()) {
                Box(modifier = Modifier.size(44.dp).clip(CircleShape)
                    .background(Color(0xFFDEEAFF)),
                    contentAlignment = Alignment.Center) {
                    Text(medicine.category.icon, fontSize = 20.sp)
                }
                Spacer(Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(medicine.brandedName, fontSize = 15.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFF111111),
                        maxLines = 1, overflow = TextOverflow.Ellipsis)
                    Text(medicine.category.displayName, fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold, color = Color(0xFF1565C0))
                }
                SavingsBadge(medicine.savingsPercentage.roundToInt())
            }
            Spacer(Modifier.height(10.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Science, null,
                    tint = Color(0xFF616161), modifier = Modifier.size(14.dp))
                Spacer(Modifier.width(4.dp))
                Text(medicine.genericName, fontSize = 12.sp,
                    color = Color(0xFF444466), maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            Spacer(Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFE0E0E0), thickness = 0.5.dp)
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                PriceTag("Branded", medicine.brandedPrice, false)
                Icon(Icons.Default.ArrowForward, null,
                    tint = Color(0xFFE65100), modifier = Modifier.size(18.dp))
                PriceTag("Jan-Aushadhi", medicine.genericPrice, true)
                Column(horizontalAlignment = Alignment.End) {
                    Text("You Save", fontSize = 10.sp, color = Color(0xFF616161))
                    Text("₹${formatPrice(medicine.savings)}", fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold, color = Color(0xFF388E3C))
                }
            }
        }
    }
}

@Composable
fun PriceTag(label: String, price: Double, isGeneric: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 10.sp, color = Color(0xFF616161))
        Text("₹${formatPrice(price)}", fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = if (isGeneric) Color(0xFF388E3C) else Color(0xFFD32F2F))
    }
}

@Composable
fun SavingsBadge(percentage: Int) {
    Box(modifier = Modifier.clip(RoundedCornerShape(8.dp))
        .background(Brush.horizontalGradient(listOf(Color(0xFF2E7D32), Color(0xFF43A047))))
        .padding(horizontal = 8.dp, vertical = 4.dp)) {
        Text("$percentage% OFF", fontSize = 10.sp,
            color = Color.White, fontWeight = FontWeight.ExtraBold)
    }
}

// ── Search Bar ─────────────────────────────────────────────────────────────
@Composable
fun JanAushadhiSearchBar(
    query: String, onQueryChange: (String) -> Unit,
    onClear: () -> Unit, modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query, onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text("Search branded medicine...",
            color = Color(0xFF616161), fontSize = 14.sp) },
        leadingIcon = { Icon(Icons.Default.Search, null, tint = Color(0xFF1565C0)) },
        trailingIcon = {
            AnimatedVisibility(query.isNotEmpty(), enter = fadeIn(), exit = fadeOut()) {
                IconButton(onClick = onClear) {
                    Icon(Icons.Default.Close, null, tint = Color(0xFF616161))
                }
            }
        },
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor    = Color(0xFF1565C0),
            unfocusedBorderColor  = Color(0xFFE0E0E0),
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White,
            cursorColor = Color(0xFF1565C0)
        ),
        singleLine = true,
        textStyle = androidx.compose.ui.text.TextStyle(
            color = Color(0xFF111111), fontSize = 14.sp)
    )
}

// ── Status Chip ────────────────────────────────────────────────────────────
@Composable
fun StatusChip(isOpen: Boolean) {
    Box(modifier = Modifier.clip(RoundedCornerShape(6.dp))
        .background(if (isOpen) Color(0xFFE8F5E9) else Color(0xFFFBE9E7))
        .padding(horizontal = 6.dp, vertical = 2.dp)) {
        Text(if (isOpen) "Open" else "Closed", fontSize = 10.sp,
            color = if (isOpen) Color(0xFF388E3C) else Color(0xFFD32F2F),
            fontWeight = FontWeight.Bold)
    }
}

// ── Stat Card ──────────────────────────────────────────────────────────────
@Composable
fun StatCard(label: String, value: String, icon: ImageVector,
             tint: Color, backgroundColor: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(0.dp)) {
        Column(modifier = Modifier.padding(14.dp)) {
            Icon(icon, null, tint = tint, modifier = Modifier.size(24.dp))
            Spacer(Modifier.height(8.dp))
            Text(value, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, color = tint)
            Text(label, fontSize = 11.sp, fontWeight = FontWeight.SemiBold, color = tint)
        }
    }
}

// ── Loading ────────────────────────────────────────────────────────────────
@Composable
fun LoadingIndicator(message: String = "Loading...") {
    Column(modifier = Modifier.fillMaxWidth().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        CircularProgressIndicator(color = Color(0xFF1565C0))
        Spacer(Modifier.height(12.dp))
        Text(message, fontSize = 14.sp, color = Color(0xFF444466),
            fontWeight = FontWeight.Medium)
    }
}

// ── Empty State ────────────────────────────────────────────────────────────
@Composable
fun EmptyState(icon: String, title: String, subtitle: String) {
    Column(modifier = Modifier.fillMaxWidth().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(icon, fontSize = 48.sp)
        Spacer(Modifier.height(16.dp))
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF111111))
        Spacer(Modifier.height(8.dp))
        Text(subtitle, fontSize = 14.sp, color = Color(0xFF444466),
            textAlign = TextAlign.Center)
    }
}

// ── Section Header ─────────────────────────────────────────────────────────
@Composable
fun SectionHeader(title: String, actionLabel: String? = null,
                  onActionClick: (() -> Unit)? = null) {
    Row(modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 18.sp, fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF111111))
        if (actionLabel != null && onActionClick != null)
            TextButton(onClick = onActionClick) {
                Text(actionLabel, fontSize = 13.sp,
                    color = Color(0xFF1565C0), fontWeight = FontWeight.Bold)
            }
    }
}

// ── Helper ─────────────────────────────────────────────────────────────────
fun formatPrice(price: Double): String =
    if (price % 1.0 == 0.0) price.toInt().toString() else "%.1f".format(price)