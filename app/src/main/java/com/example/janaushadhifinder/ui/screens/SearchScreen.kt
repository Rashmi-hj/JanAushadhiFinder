package com.example.janaushadhifinder.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.janaushadhifinder.data.model.*
import com.example.janaushadhifinder.ui.components.*
import com.example.janaushadhifinder.viewmodel.SearchViewModel

private val QuickSuggestions = listOf(
    "Augmentin","Paracetamol","Metformin","Pantocid",
    "Atorvastatin","Cetirizine","Azithromycin","Aspirin"
)

@Composable
fun SearchScreen(onMedicineClick: (String) -> Unit, viewModel: SearchViewModel) {
    val searchQuery       by viewModel.searchQuery.collectAsStateWithLifecycle()
    val uiState           by viewModel.uiState.collectAsStateWithLifecycle()
    val featuredMedicines by viewModel.featuredMedicines.collectAsStateWithLifecycle()
    val focusRequester     = remember { FocusRequester() }

    LaunchedEffect(Unit) { try { focusRequester.requestFocus() } catch (_: Exception) {} }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8FAFE))) {
        Surface(modifier = Modifier.fillMaxWidth(), color = Color.White, shadowElevation = 2.dp) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Medicine Search", fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
                Text("Find generic alternatives to branded medicines",
                    fontSize = 12.sp, color = Color(0xFF444466))
                Spacer(Modifier.height(12.dp))
                JanAushadhiSearchBar(
                    query = searchQuery, onQueryChange = viewModel::onSearchQueryChanged,
                    onClear = viewModel::clearSearch,
                    modifier = Modifier.focusRequester(focusRequester))
            }
        }

        when (val state = uiState) {
            is SearchUiState.Idle ->
                IdleContent(QuickSuggestions, featuredMedicines,
                    viewModel::onSearchQueryChanged, onMedicineClick)
            is SearchUiState.Loading ->
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    LoadingIndicator("Finding generic alternatives...")
                }
            is SearchUiState.Success ->
                ResultsList(state.results, searchQuery, onMedicineClick)
            is SearchUiState.Empty ->
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    EmptyState("🔍","No Results Found",
                        "Try searching by generic name,\nor condition (fever, diabetes, pain)")
                }
            is SearchUiState.Error ->
                Box(Modifier.fillMaxSize(), Alignment.Center) {
                    EmptyState("⚠️","Search Failed", state.message)
                }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun IdleContent(
    suggestions: List<String>, featured: List<Medicine>,
    onSuggestion: (String) -> Unit, onMedicineClick: (String) -> Unit
) {
    LazyColumn(modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {

        item {
            Text("Quick Search", fontSize = 15.sp,
                fontWeight = FontWeight.Bold, color = Color(0xFF111111))
            Spacer(Modifier.height(10.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                suggestions.forEach { suggestion ->
                    // ✅ Custom chip — no FilterChip MIUI bug
                    Box(modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color.White)
                        .border(1.dp, Color(0xFFBBBBBB), RoundedCornerShape(20.dp))
                        .clickable { onSuggestion(suggestion) }
                        .padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Search, null,
                                tint = Color(0xFF1565C0), modifier = Modifier.size(14.dp))
                            Spacer(Modifier.width(6.dp))
                            Text(suggestion, fontSize = 13.sp,
                                fontWeight = FontWeight.Medium, color = Color(0xFF111111))
                        }
                    }
                }
            }
        }

        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE8F0FE))) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.Top) {
                    Text("💡", fontSize = 18.sp)
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text("Smart Search Tips", fontSize = 13.sp,
                            fontWeight = FontWeight.Bold, color = Color(0xFF1565C0))
                        Text("Search by brand (Augmentin), generic name (Amoxicillin), or condition (diabetes, fever)",
                            fontSize = 12.sp, color = Color(0xFF444466))
                    }
                }
            }
        }

        if (featured.isNotEmpty()) {
            item {
                Text("💰 Top Savings Available", fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color(0xFF111111))
            }
            items(featured.take(4)) { medicine ->
                MedicineCard(medicine, { onMedicineClick(medicine.id) })
            }
        }
    }
}

@Composable
private fun ResultsList(results: List<SearchResult>, query: String, onMedicineClick: (String) -> Unit) {
    LazyColumn(modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item {
            Text("${results.size} result${if (results.size != 1) "s" else ""} for \"$query\"",
                fontSize = 13.sp, color = Color(0xFF444466), fontWeight = FontWeight.Medium)
        }
        items(results) { result ->
            MedicineCard(result.medicine, { onMedicineClick(result.medicine.id) })
        }
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF8E1))) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("ℹ️", fontSize = 18.sp)
                    Spacer(Modifier.width(8.dp))
                    Text("Prices are indicative. Always consult your doctor before switching medicines.",
                        fontSize = 12.sp, color = Color(0xFF6D4C00))
                }
            }
        }
    }
}