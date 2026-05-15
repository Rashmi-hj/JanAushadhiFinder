package com.example.janaushadhifinder.data.repository

import com.example.janaushadhifinder.data.model.JanAushadhiStore
import kotlin.math.pow

object StoreDatabase {

    val stores = listOf(
        JanAushadhiStore("S001","Jan Aushadhi Kendra - Rajiv Gandhi Hospital","Rajiv Gandhi Govt General Hospital, Park Town","Chennai","Tamil Nadu","600003",13.0827,80.2707,"044-25305000","Mon-Sat: 8AM-8PM",true),
        JanAushadhiStore("S002","PMBJK - AIIMS Delhi","All India Institute of Medical Sciences, Ansari Nagar","New Delhi","Delhi","110029",28.5672,77.2100,"011-26588500","24 Hours",true),
        JanAushadhiStore("S003","Jan Aushadhi Store - KEM Hospital","KEM Hospital, Acharya Donde Marg, Parel","Mumbai","Maharashtra","400012",19.0010,72.8415,"022-24107000","Mon-Sat: 7AM-9PM",true),
        JanAushadhiStore("S004","PMBJK - Victoria Hospital","Near Victoria Hospital, Krishnarajendra Road","Bengaluru","Karnataka","560002",12.9716,77.5946,"080-22868000","Mon-Sat: 8AM-8PM",true),
        JanAushadhiStore("S005","Jan Aushadhi Kendra - PGIMER","Post Graduate Institute of Medical Education, Sector 12","Chandigarh","Punjab","160012",30.7647,76.7779,"0172-2755555","24 Hours",true),
        JanAushadhiStore("S006","PMBJK - Hyderabad","Osmania General Hospital, Afzalgunj","Hyderabad","Telangana","500012",17.3850,78.4867,"040-24600074","24 Hours",true),
        JanAushadhiStore("S007","Jan Aushadhi Store - NRS Medical College","Nil Ratan Sircar Medical College, AJC Bose Road","Kolkata","West Bengal","700014",22.5726,88.3639,"033-22443200","Mon-Sat: 8AM-8PM",true),
        JanAushadhiStore("S008","Jan Aushadhi Kendra - Bhopal","Gandhi Medical College Campus, Hamidia Road","Bhopal","Madhya Pradesh","462001",23.2599,77.4126,"0755-2540200","Mon-Sat: 7:30AM-7:30PM",true),
        JanAushadhiStore("S009","PMBJK - Civil Hospital Ahmedabad","Civil Hospital, Asarwa","Ahmedabad","Gujarat","380016",23.0225,72.5714,"079-22682028","Mon-Sat: 8AM-8PM",true),
        JanAushadhiStore("S010","Jan Aushadhi Store - JIPMER","Jawaharlal Institute, Dhanvantari Nagar","Puducherry","Puducherry","605006",11.9416,79.8083,"0413-2272380","24 Hours",true),
        JanAushadhiStore("S011","Jan Aushadhi Kendra - Jaipur","Sawai Man Singh Medical College, JLN Marg","Jaipur","Rajasthan","302004",26.9124,75.7873,"0141-2518555","Mon-Sat: 8AM-8PM",false),
        JanAushadhiStore("S012","PMBJK - Agra","S.N. Medical College, Mahatma Gandhi Road","Agra","Uttar Pradesh","282002",27.1767,78.0081,"0562-2227806","Mon-Sat: 8AM-8PM",true)
    )

    fun getNearbyStores(lat: Double, lng: Double, radiusKm: Double = 100.0): List<JanAushadhiStore> =
        stores.map { store ->
            store.copy(distanceKm = haversine(lat, lng, store.latitude, store.longitude))
        }.filter { it.distanceKm <= radiusKm }.sortedBy { it.distanceKm }

    private fun haversine(lat1: Double, lng1: Double, lat2: Double, lng2: Double): Double {
        val R = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLng = Math.toRadians(lng2 - lng1)
        val a = Math.sin(dLat / 2).pow(2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                Math.sin(dLng / 2).pow(2)
        return R * 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a))
    }
}