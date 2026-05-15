package com.example.janaushadhifinder.data.model

data class Medicine(
    val id: String,
    val brandedName: String,
    val genericName: String,
    val composition: String,
    val category: MedicineCategory,
    val brandedPrice: Double,
    val genericPrice: Double,
    val dosageForm: String,
    val strength: String,
    val packSize: String,
    val manufacturer: String,
    val janAushadhiCode: String,
    val description: String,
    val sideEffects: List<String>,
    val uses: List<String>
) {
    val savings: Double get() = brandedPrice - genericPrice
    val savingsPercentage: Double get() = if (brandedPrice > 0) (savings / brandedPrice) * 100 else 0.0
}

enum class MedicineCategory(val displayName: String, val icon: String) {
    ANTIBIOTICS("Antibiotics", "💊"),
    ANALGESICS("Pain Relief", "🩹"),
    CARDIOVASCULAR("Heart & BP", "❤️"),
    DIABETES("Diabetes", "🩸"),
    GASTRO("Gastro & Digestive", "🫁"),
    VITAMINS("Vitamins & Supplements", "🌿"),
    RESPIRATORY("Respiratory", "😮‍💨"),
    DERMATOLOGY("Skin Care", "🧴"),
    NEUROLOGY("Neurology", "🧠"),
    PSYCHIATRY("Mental Health", "🧘"),
    ENDOCRINE("Hormones & Thyroid", "⚗️"),
    ORTHOPEDIC("Bone & Joint", "🦴"),
    GYNECOLOGY("Women's Health", "🌸"),
    OPHTHALMOLOGY("Eye Care", "👁️"),
    OTHER("Other", "💉")
}

data class JanAushadhiStore(
    val id: String,
    val name: String,
    val address: String,
    val city: String,
    val state: String,
    val pincode: String,
    val latitude: Double,
    val longitude: Double,
    val phone: String,
    val timings: String,
    val isOpen: Boolean,
    val distanceKm: Double = 0.0
)

data class SearchResult(
    val medicine: Medicine,
    val relevanceScore: Float
)

sealed class SearchUiState {
    object Idle : SearchUiState()
    object Loading : SearchUiState()
    data class Success(val results: List<SearchResult>) : SearchUiState()
    data class Error(val message: String) : SearchUiState()
    object Empty : SearchUiState()
}

sealed class StoreUiState {
    object Loading : StoreUiState()
    data class Success(val stores: List<JanAushadhiStore>) : StoreUiState()
    data class Error(val message: String) : StoreUiState()
}