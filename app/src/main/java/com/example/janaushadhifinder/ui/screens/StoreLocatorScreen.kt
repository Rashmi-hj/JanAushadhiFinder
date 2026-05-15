package com.example.janaushadhifinder.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.*
import com.google.maps.android.compose.*
import com.example.janaushadhifinder.data.model.*
import com.example.janaushadhifinder.ui.components.*
import com.example.janaushadhifinder.viewmodel.StoreViewModel

@Composable
fun StoreLocatorScreen(viewModel: StoreViewModel) {
    val uiState       by viewModel.uiState.collectAsStateWithLifecycle()
    val selectedStore by viewModel.selectedStore.collectAsStateWithLifecycle()
    val mapCenter     by viewModel.mapCenter.collectAsStateWithLifecycle()
    val context        = LocalContext.current

    val locationLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            try {
                LocationServices.getFusedLocationProviderClient(context)
                    .lastLocation.addOnSuccessListener { loc ->
                        loc?.let { viewModel.loadNearbyStores(it.latitude, it.longitude) }
                    }
            } catch (_: SecurityException) { viewModel.loadAllStores() }
        }
    }

    LaunchedEffect(Unit) {
        val fine = ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION)
        if (fine == PackageManager.PERMISSION_GRANTED) {
            try {
                LocationServices.getFusedLocationProviderClient(context)
                    .lastLocation.addOnSuccessListener { loc ->
                        loc?.let { viewModel.loadNearbyStores(it.latitude, it.longitude) }
                    }
            } catch (_: SecurityException) {}
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Surface(color = Color.White, shadowElevation = 2.dp, modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Jan-Aushadhi Kendras", fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
                Text("Find affordable medicine stores near you",
                    fontSize = 12.sp, color = Color(0xFF444466))
                Spacer(Modifier.height(10.dp))
                Button(onClick = {
                    locationLauncher.launch(arrayOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.ACCESS_COARSE_LOCATION))
                }, shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1565C0))) {
                    Icon(Icons.Default.MyLocation, null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Use My Location", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        when (val state = uiState) {
            is StoreUiState.Loading ->
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    LoadingIndicator("Finding Jan-Aushadhi Kendras...")
                }
            is StoreUiState.Success ->
                MapContent(state.stores, selectedStore, mapCenter, viewModel::selectStore)
            is StoreUiState.Error ->
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    EmptyState("⚠️","Could Not Load Stores", state.message)
                }
        }
    }
}

@Composable
private fun MapContent(
    stores: List<JanAushadhiStore>, selectedStore: JanAushadhiStore?,
    mapCenter: Pair<Double, Double>, onStoreSelect: (JanAushadhiStore?) -> Unit
) {
    val cameraState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(
            LatLng(mapCenter.first, mapCenter.second),
            if (mapCenter.first == 20.5937) 5f else 12f)
    }

    LaunchedEffect(mapCenter) {
        cameraState.position = CameraPosition.fromLatLngZoom(
            LatLng(mapCenter.first, mapCenter.second),
            if (mapCenter.first == 20.5937) 5f else 12f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraState,
            properties = MapProperties(mapType = MapType.NORMAL),
            uiSettings = MapUiSettings(zoomControlsEnabled = true,
                myLocationButtonEnabled = false, mapToolbarEnabled = false)) {
            stores.forEach { store ->
                val isSelected = selectedStore?.id == store.id
                Marker(state = MarkerState(LatLng(store.latitude, store.longitude)),
                    title = store.name, snippet = store.address,
                    icon = BitmapDescriptorFactory.defaultMarker(
                        when {
                            isSelected   -> BitmapDescriptorFactory.HUE_BLUE
                            store.isOpen -> BitmapDescriptorFactory.HUE_GREEN
                            else         -> BitmapDescriptorFactory.HUE_RED
                        }),
                    onClick = { onStoreSelect(store); false })
            }
        }

        // Store count badge
        Box(modifier = Modifier.align(Alignment.TopEnd).padding(12.dp)
            .clip(RoundedCornerShape(20.dp)).background(Color.White)
            .padding(horizontal = 12.dp, vertical = 6.dp)) {
            Text("📍 ${stores.size} Kendras", fontSize = 12.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
        }

        // Legend
        Box(modifier = Modifier.align(Alignment.TopStart).padding(12.dp)
            .clip(RoundedCornerShape(10.dp)).background(Color.White).padding(8.dp)) {
            Column {
                LegendDot(Color(0xFF4CAF50), "Open")
                LegendDot(Color(0xFFF44336), "Closed")
                LegendDot(Color(0xFF2196F3), "Selected")
            }
        }

        Column(modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth()) {
            AnimatedVisibility(visible = selectedStore != null,
                enter = slideInVertically { it } + fadeIn(),
                exit  = slideOutVertically { it } + fadeOut()) {
                selectedStore?.let { SelectedStoreCard(it) { onStoreSelect(null) } }
            }
            if (selectedStore == null) {
                LazyRow(modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(stores) { store ->
                        StoreChip(store, selectedStore?.id == store.id) { onStoreSelect(store) }
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 2.dp)) {
        Box(modifier = Modifier.size(10.dp).clip(CircleShape).background(color))
        Spacer(Modifier.width(4.dp))
        Text(label, fontSize = 10.sp, color = Color(0xFF444466))
    }
}

@Composable
private fun StoreChip(store: JanAushadhiStore, isSelected: Boolean, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.width(200.dp), shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFFE8F0FE) else Color.White),
        border = if (isSelected) BorderStroke(1.5.dp, Color(0xFF1565C0)) else null,
        elevation = CardDefaults.cardElevation(3.dp)) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                StatusChip(store.isOpen)
                if (store.distanceKm > 0)
                    Text("${"%.1f".format(store.distanceKm)} km", fontSize = 11.sp,
                        color = Color(0xFF1565C0), fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(6.dp))
            Text(store.name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                color = Color(0xFF111111), maxLines = 2)
            Text(store.city, fontSize = 11.sp, color = Color(0xFF444466))
        }
    }
}

@Composable
private fun SelectedStoreCard(store: JanAushadhiStore, onDismiss: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(12.dp), shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(store.name, fontSize = 15.sp,
                        fontWeight = FontWeight.Bold, color = Color(0xFF111111))
                    Spacer(Modifier.height(4.dp))
                    StatusChip(store.isOpen)
                }
                IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                    Icon(Icons.Default.Close, null, tint = Color(0xFF616161))
                }
            }
            Spacer(Modifier.height(10.dp))
            StoreInfoRow(Icons.Outlined.LocationOn, "${store.address}, ${store.city}")
            StoreInfoRow(Icons.Outlined.Phone, store.phone)
            StoreInfoRow(Icons.Outlined.Schedule, store.timings)
            if (store.distanceKm > 0)
                StoreInfoRow(Icons.Outlined.NearMe, "${"%.1f".format(store.distanceKm)} km from you")
        }
    }
}

@Composable
private fun StoreInfoRow(icon: ImageVector, text: String) {
    Row(modifier = Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.Top) {
        Icon(icon, null, tint = Color(0xFF1565C0), modifier = Modifier.size(15.dp))
        Spacer(Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, color = Color(0xFF444466))
    }
}