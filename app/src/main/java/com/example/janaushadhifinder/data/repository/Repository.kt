package com.example.janaushadhifinder.data.repository

import com.example.janaushadhifinder.data.model.JanAushadhiStore
import com.example.janaushadhifinder.data.model.Medicine
import com.example.janaushadhifinder.data.model.SearchResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class MedicineRepository {

    suspend fun searchMedicines(query: String): List<SearchResult> =
        withContext(Dispatchers.IO) {
            delay(300)
            MedicineDatabase.searchMedicines(query).map { medicine ->
                SearchResult(medicine, score(medicine, query))
            }.sortedByDescending { it.relevanceScore }
        }

    suspend fun getMedicineById(id: String): Medicine? =
        withContext(Dispatchers.IO) { MedicineDatabase.getMedicineById(id) }

    suspend fun getAllMedicines(): List<Medicine> =
        withContext(Dispatchers.IO) { MedicineDatabase.medicines }

    suspend fun getFeaturedMedicines(): List<Medicine> =
        withContext(Dispatchers.IO) {
            MedicineDatabase.medicines.sortedByDescending { it.savingsPercentage }.take(6)
        }

    private fun score(medicine: Medicine, query: String): Float {
        val q = query.lowercase()
        return when {
            medicine.brandedName.lowercase().startsWith(q) -> 1.0f
            medicine.genericName.lowercase().startsWith(q) -> 0.9f
            medicine.brandedName.lowercase().contains(q)   -> 0.8f
            medicine.genericName.lowercase().contains(q)   -> 0.7f
            medicine.composition.lowercase().contains(q)   -> 0.6f
            medicine.uses.any { it.lowercase().contains(q) } -> 0.5f
            else -> 0.3f
        }
    }
}

class StoreRepository {
    suspend fun getNearbyStores(lat: Double, lng: Double): List<JanAushadhiStore> =
        withContext(Dispatchers.IO) { delay(400); StoreDatabase.getNearbyStores(lat, lng) }

    suspend fun getAllStores(): List<JanAushadhiStore> =
        withContext(Dispatchers.IO) { StoreDatabase.stores }
}