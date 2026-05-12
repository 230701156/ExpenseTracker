# 💰 Personal Expense Tracker — Android App

A complete, production-quality Android application built with **Kotlin**, **MVVM architecture**, **Room Database**, and **Firebase**. Features beautiful dark UI with interactive charts.

---

## 📱 Screens

| Screen | Description |
|--------|-------------|
| **Login** | Firebase email/password auth + anonymous guest mode |
| **Dashboard** | Total summary card, monthly comparison, recent transactions |
| **Add Expense** | Form with amount, category dropdown, date picker, description |
| **Expense List** | Full list with category chips filter, search bar, swipe-to-delete |
| **Analytics** | Pie chart (category %), bar chart (amounts), breakdown cards |

---

## 🏗️ Architecture

```
MVVM Clean Architecture
───────────────────────────────────────────────────────
  UI Layer          │  ViewModel Layer  │  Data Layer
  (Activities)      │  (ExpenseViewModel)│  (Repository)
                    │                   │   ├── Room DB (local)
                    │                   │   └── Firebase  (cloud sync)
```

### Project Structure
```
app/src/main/java/com/expensetracker/
├── activities/
│   ├── LoginActivity.kt          ← Firebase auth, guest mode
│   ├── MainActivity.kt           ← Dashboard, total, recent txns
│   ├── AddExpenseActivity.kt     ← Add/edit expense form
│   ├── ExpenseListActivity.kt    ← Full list, filter, search
│   └── ChartsActivity.kt         ← Pie chart, bar chart, breakdown
├── adapters/
│   └── ExpenseAdapter.kt         ← RecyclerView with DiffUtil
├── database/
│   ├── ExpenseDao.kt             ← All SQL queries (Room)
│   └── ExpenseDatabase.kt        ← Singleton Room database
├── model/
│   ├── ExpenseEntity.kt          ← Room @Entity (table schema)
│   └── CategorySummary.kt        ← Data classes for analytics
├── repository/
│   └── ExpenseRepository.kt      ← Single source of truth
├── viewmodel/
│   └── ExpenseViewModel.kt       ← UI state, validation, operations
└── utils/
    └── Utils.kt                  ← Currency, category, date helpers
```

---

## 🚀 Setup Instructions

### Step 1 — Open in Android Studio
1. Extract `ExpenseTracker.zip`
2. Open **Android Studio** → `File` → `Open` → select the `ExpenseTracker` folder
3. Wait for Gradle sync to complete (downloads ~150MB of dependencies first time)

### Step 2 — Firebase Setup (for Auth + Cloud Sync)
1. Go to [https://console.firebase.google.com](https://console.firebase.google.com)
2. Create a new project (e.g. "ExpenseTracker")
3. Click **Add App** → Android
   - Package name: `com.expensetracker`
   - App nickname: Expense Tracker
4. Download `google-services.json`
5. **Replace** `app/google-services.json` with the downloaded file
6. In Firebase Console, enable:
   - **Authentication** → Sign-in method → Email/Password → Enable
   - **Firestore Database** → Create database → Start in test mode

> ⚡ **The app works fully offline** with Room database even without Firebase configured. Firebase only adds cloud sync and multi-device support.

### Step 3 — Build & Run
1. Connect an Android device (API 24+) or start an emulator
2. Click the green ▶ **Run** button in Android Studio
3. App will install and launch automatically

---

## 📦 Dependencies

| Library | Purpose | Version |
|---------|---------|---------|
| Room | Local SQLite database | 2.6.0 |
| Firebase Auth | User authentication | BOM 32.6.0 |
| Firebase Firestore | Cloud data sync | BOM 32.6.0 |
| MPAndroidChart | Pie & Bar charts | 3.1.0 |
| ViewModel + LiveData | MVVM architecture | 2.6.2 |
| Kotlin Coroutines | Async database ops | 1.7.3 |
| Material Components | UI components | 1.10.0 |
| RecyclerView | Expense list | 1.3.2 |

---

## 🎨 UI Design

- **Theme**: Dark navy (#0D1B2A) with indigo (#3D5AFE) and coral (#FF6584) accents
- **Typography**: System sans-serif with weight hierarchy
- **Cards**: Rounded (16–24dp) with subtle elevation
- **Charts**: MPAndroidChart — animated pie + bar charts with category colors

### Category Colors
| Category | Color |
|----------|-------|
| Food & Dining | 🔴 `#FF6B6B` Coral Red |
| Travel & Transport | 🟢 `#4ECDC4` Teal |
| Shopping | 🔵 `#45B7D1` Sky Blue |
| Bills & Utilities | 🟩 `#96CEB4` Sage Green |
| Entertainment | 🟡 `#F7DC6F` Yellow |
| Health & Medical | 🟣 `#DDA0DD` Plum |
| Education | 🩵 `#98D8C8` Mint |
| Others | 🟠 `#F0A07A` Orange |

---

## ✨ Features

### Core
- [x] Firebase Email/Password authentication
- [x] Anonymous (guest) login
- [x] Add expenses with amount, category, date, description
- [x] Edit existing expenses (tap any item)
- [x] Delete expenses (tap delete button or swipe left)
- [x] Auto-updating total via LiveData
- [x] Input validation with field-level error messages

### Analytics
- [x] Pie chart — category % breakdown
- [x] Bar chart — absolute spending per category
- [x] Monthly comparison (this month vs last month)
- [x] Category breakdown cards with progress bars

### UX
- [x] Category filter chips on list screen
- [x] Search by description/category
- [x] Swipe-to-delete gesture
- [x] Toast feedback for all operations
- [x] Empty state messages

---

## 🧱 Key Code Concepts

### Why MVVM?
- **Activity** only observes LiveData and handles click events
- **ViewModel** holds all state — survives screen rotation
- **Repository** abstracts Room & Firebase from ViewModel
- **Room** handles all local storage with compile-time SQL validation

### LiveData Flow
```
Room DB change → DAO LiveData emits → Repository exposes →
ViewModel observes → Activity UI updates automatically
```

### Coroutines Pattern
```kotlin
// In ViewModel — runs on background thread, posts result to main thread
viewModelScope.launch {
    repository.insertExpense(expense)      // IO thread (Room)
    _operationResult.postValue("Saved!")   // Main thread (UI)
}
```

---

## 🧪 Testing Checklist

- [ ] Login with email/password
- [ ] Login as guest (no Firebase needed)
- [ ] Add 5+ expenses across different categories
- [ ] Verify total updates on dashboard
- [ ] View and filter in Expense List screen
- [ ] Search by description
- [ ] Swipe to delete an expense
- [ ] Edit an expense by tapping it
- [ ] Open Analytics — verify charts render
- [ ] Rotate device — verify data survives (ViewModel)
- [ ] Close and reopen app — verify data persists (Room)

---

## 🔧 Customisation Tips

**Change currency**: Edit `CurrencyUtils.kt` — change `Locale("en", "IN")` to your locale
```kotlin
val indianFormat = NumberFormat.getCurrencyInstance(Locale("en", "US"))  // USD
```

**Add a category**: Edit `CategoryUtils.kt` and add to `ALL_CATEGORIES`, `CATEGORY_ICONS`, `CATEGORY_COLORS`

**Change theme colors**: Edit `res/values/colors.xml` — modify `primary` and `accent`

**Add a budget limit**: Add a `budget: Double` field to `ExpenseEntity` and compare with total in ViewModel

---

## 📋 Known Limitations

1. `google-services.json` placeholder must be replaced for Firebase to work
2. Charts require at least one expense to render
3. `fallbackToDestructiveMigration()` is set — changing Room schema wipes the DB (development only; use proper migrations for production)

---

*Built with ❤️ using Kotlin + MVVM + Room + Firebase + MPAndroidChart*
