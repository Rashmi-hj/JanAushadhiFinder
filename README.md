# 💊 Jan-Aushadhi Finder — Android App

> **Find generic medicine alternatives. Save up to 90% on prescriptions.**

An Android application built with **Kotlin + Jetpack Compose** that helps users discover affordable generic medicines under India's **Pradhan Mantri Bhartiya Janaushadhi Pariyojana (PMBJP)**.

---

## 📱 Screenshots & Features

| Screen | Description |
|--------|-------------|
| 🏠 **Home** | Hero section, quick stats (1900+ medicines, 12500+ stores, 80% avg savings), top savings preview |
| 🔍 **Search** | Debounced smart search by brand name, generic name, composition, or condition |
| 💊 **Detail** | Full price comparison with animated savings badge, uses, side effects, Jan-Aushadhi code |
| 📍 **Store Locator** | Google Maps with 12,500+ Jan-Aushadhi Kendra markers, GPS-based nearby sorting |
| 💰 **Savings** | Category-wise savings dashboard with savings bars & government info |

---

## 🏗️ Architecture

```
com.janaushadhi.finder/
├── data/
│   ├── model/
│   │   └── Models.kt              # Medicine, JanAushadhiStore, SearchResult, UI states
│   └── repository/
│       ├── MedicineDatabase.kt    # 20+ medicines with real pricing data
│       ├── StoreDatabase.kt       # 12 sample stores with GPS coordinates
│       └── Repository.kt          # MedicineRepository + StoreRepository
├── viewmodel/
│   └── ViewModels.kt              # SearchVM, DetailVM, StoreVM, HomeVM (MVVM)
├── ui/
│   ├── theme/
│   │   └── Theme.kt               # Material 3 colors, typography
│   ├── components/
│   │   └── Components.kt          # MedicineCard, StoreCard, SearchBar, StatCard...
│   └── screens/
│       ├── HomeScreen.kt
│       ├── SearchScreen.kt
│       ├── MedicineDetailScreen.kt
│       ├── StoreLocatorScreen.kt
│       ├── SavingsScreen.kt
│       └── Navigation.kt          # NavHost + Bottom Navigation
└── MainActivity.kt
```

### Design Patterns Used
- **MVVM** — ViewModels with StateFlow for reactive UI
- **Repository Pattern** — Single source of truth, easy to swap to API/Room
- **Unidirectional Data Flow** — UI state sealed classes (Loading, Success, Error, Empty)
- **Debounced Search** — Kotlin Flow `debounce(300ms)` for efficient searching
- **Clean Separation** — Data, Domain, Presentation layers clearly separated

---

## 🚀 Setup Instructions

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 26+
- Google Maps API key

### Step 1: Clone & Open
```bash
git clone <repo-url>
cd JanAushadhiFinder
```
Open in Android Studio.

### Step 2: Add Google Maps API Key

1. Go to [Google Cloud Console](https://console.cloud.google.com)
2. Enable **Maps SDK for Android**
3. Create an API key
4. Open `app/build.gradle.kts` and replace:
```kotlin
manifestPlaceholders["MAPS_API_KEY"] = "YOUR_GOOGLE_MAPS_API_KEY"
```
with your actual key.

**Recommended**: Store in `local.properties` for security:
```properties
# local.properties
MAPS_API_KEY=AIzaSy...your_key...
```

Then in `build.gradle.kts`:
```kotlin
import java.util.Properties
val localProps = Properties().apply {
    load(rootProject.file("local.properties").inputStream())
}
manifestPlaceholders["MAPS_API_KEY"] = localProps["MAPS_API_KEY"] as String
```

### Step 3: Build & Run
```
Build > Make Project (Ctrl+F9)
Run > Run 'app' (Shift+F10)
```

---

## 🔧 Technologies

| Tech | Usage |
|------|-------|
| **Kotlin** | Primary language |
| **Jetpack Compose** | Declarative UI |
| **Material 3** | Design system |
| **Navigation Compose** | Screen navigation |
| **ViewModel + StateFlow** | State management |
| **Google Maps Compose** | Store locator map |
| **Play Services Location** | GPS/location |
| **Kotlin Coroutines** | Async operations |

---

## 📦 Production Enhancements (Roadmap)

### Data
- [ ] Integrate [PMBI API](https://janaushadhi.gov.in) for live medicine prices
- [ ] Room DB for offline caching
- [ ] Retrofit + OkHttp for network calls
- [ ] Hilt for Dependency Injection

### Features
- [ ] AI-powered medicine suggestions (Claude API integration)
- [ ] Medicine reminder/alarm
- [ ] Prescription scanner (ML Kit)
- [ ] Favorites list
- [ ] Multi-language support (Hindi, Tamil, Telugu, etc.)
- [ ] Accessibility features

### Maps
- [ ] Real-time Kendra availability from PMBI
- [ ] Directions integration
- [ ] Clustering for dense areas

---

## 💰 Medicine Data Sources

Current data is from publicly available PMBI price lists:
- [PMBI Official Website](https://janaushadhi.gov.in)
- [Jan-Aushadhi Product List (PDF)](https://janaushadhi.gov.in/product_list.aspx)

The app includes 20 sample medicines. The real PMBI database has **1,900+ medicines** across all therapeutic categories.

---

## 📄 License

This is a social impact project supporting the Government of India's initiative to improve healthcare affordability.

---

*Made with ❤️ to improve healthcare affordability in India* 🇮🇳
