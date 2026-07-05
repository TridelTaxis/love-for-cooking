# Food Recipes Sharing Application

> **Integrated Final Project** (Labs 1--5 + Final Release)\
> **Architecture:** Single Activity Architecture (SAA), MVVM / MVI Lite,
> Repository & Facade Pattern\
> **Backend & Cloud:** Firebase Authentication, Cloud Firestore
> (Offline-first), Firebase Cloud Storage\
> **UI Style:** Jetpack Compose (Material 3)

------------------------------------------------------------------------

## 1. Project Vision and Strategy

The application is a social platform designed to connect cooking
enthusiasts, allowing them to discover, create, and share culinary
experiences. Beyond the core requirements of browsing and publishing
recipes, the project has been extended to increase community engagement
through direct user interaction and dynamic content personalization.

### Target Users (Personas)

-   **The Home Explorer (e.g., College Student):** Looks for affordable
    recipes, filters by cost range and available ingredients, and saves
    favorite dishes by organizing them into personal tasting menus.
-   **The Content Creator (Food Enthusiast):** Shares original recipes,
    monitors user feedback through reviews, and suggests practical
    cooking tips using **DOs and DON'Ts**.
- **The Guest Reader (e.g., Student):** Uses the application without creating an account, browsing publicly available recipes only for inspiration. Reads ingredients and cooking instructions to replicate dishes, without publishing content or interacting with the community.

------------------------------------------------------------------------

## 2. Software Architecture and Data Flow (UDF)

The application strictly follows the **Single Activity Architecture
(SAA)**, completely avoiding Fragments and centralizing the UI in
Jetpack Compose components coordinated through a declarative navigation
graph.

``` mermaid
graph TD
    classDef ui fill:#E3F2FD,stroke:#1565C0,stroke-width:2px,color:#0D47A1;
    classDef vm fill:#E8F5E9,stroke:#2E7D32,stroke-width:2px,color:#1B5E20;
    classDef domain fill:#FFF3E0,stroke:#EF6C00,stroke-width:2px,color:#E65100;
    classDef repo fill:#EDE7F6,stroke:#4527A0,stroke-width:2px,color:#4A148C;
    classDef cloud fill:#ECEFF1,stroke:#37474F,stroke-width:2px,color:#263238;
    classDef orangeNav fill:#FFF3E0,stroke:#EF6C00,stroke-width:2px,color:#E65100;

    UI["Jetpack Compose UI<br/>(Stateless Screens)"]:::ui
    VM["ViewModel<br/>(MVI State Holder)"]:::vm
    Navigation["Jetpack Compose Navigation"]:::orangeNav

    subgraph Logic_Layer ["Business Logic & Repositories"]
        UC_Auth["AuthRepository"]:::domain
        UC_Rec["Repositories"]:::domain
        REPO_STRG["Media Storage Repository"]:::repo
    end

    subgraph Firebase ["Firebase Cloud Infrastructure"]
        Firestore[("Firebase Firestore")]:::cloud
        Storage[("Firebase Storage")]:::cloud
        Auth[("Firebase Authentication")]:::cloud
    end

    UI -->|User Actions / Intents| VM
    VM -->|State Updates| UI
    UI -->|Change Screen| Navigation
    VM -->|Invoke| UC_Auth
    VM -->|Invoke| UC_Rec
    VM -->|Invoke| REPO_STRG
    UC_Auth -->|Auth Services| Auth
    UC_Rec -->|Offline-First Queries| Firestore
    REPO_STRG -->|Upload / Download Images| Storage
```

### Patterns and Core Data Flow

-   **Unidirectional Data Flow (MVI Lite):** ViewModels expose a single
    immutable `StateFlow` containing the screen state. User interactions
    generate explicit *Intents* that update the state through immutable
    `.copy()` operations, triggering reactive recomposition.
-   **Repository Pattern & Cold Flows:** The data layer abstracts
    database access by exposing collections as `Flow<List<T>>`.
    Real-time listeners keep the UI continuously synchronized.
-   **Offline-First Strategy:** Thanks to Firebase's native caching
    capabilities, the application remains fully functional without an
    Internet connection, automatically synchronizing local changes once
    connectivity is restored.

------------------------------------------------------------------------

## 3. Cloud Data Layer and Immutable Models

Persistence, initially simulated locally using PaperDB, has been
completely migrated to **Cloud Firestore**, adopting a schemaless
Collections/Documents structure.

### Production Seed Dataset

The cloud database is preloaded with a minimal realistic dataset that
allows every feature to be tested immediately using the logged-in user
(`user101`):

-   **8 total recipes**, including **2 owned** by the logged-in user.
-   At least **1 owned recipe** and **1 public recipe** containing at
    least **4 associated reviews**.
-   A system dictionary containing **10 structured ingredients** with
    their measurement units.
-   Exactly **4 favorite recipes** already saved by the logged-in user.

------------------------------------------------------------------------

## 4. Authentication and Release Build

### Identity Management with Credential Manager

Authentication is implemented using Android's modern **Credential
Manager API**, integrating **Google Sign-In (OAuth 2.0)**. To minimize
changes to the UI layer, session management is centralized through the
`SessionManager_Facade` object following the Facade pattern.

### Signed Release APK

A production-ready **signed APK** has been generated using a dedicated
keystore. The **Release SHA-1 fingerprint** has been registered in the
Firebase Console to ensure Google Sign-In works correctly on physical
devices during the project evaluation.

------------------------------------------------------------------------

## 5. Navigation Architecture and Mandatory Constraints

Navigation is implemented using **Jetpack Compose Navigation v2.8+**
with a **Type-Safe** approach based on `@Serializable` classes and
objects.

## 6. Implemented Features

### User Profile and Validation

-   Profile management for the logged-in user (`user101`).
-   Back button interception, form state preservation across
    configuration changes, and strict validation of required fields
    preventing navigation when input is invalid.
-   Avatar loading through **Coil**, with a dynamic text monogram
    fallback whenever no profile image is available.

### Recipe Management, Duplication, and Filters

-   Full CRUD operations for personal recipes. Deletion is protected by
    a `StatelessConfirmationDialog`.
-   **Recipe Fork/Duplication:** Users can duplicate public recipes from
    other authors into their own collection, creating a fully editable
    copy.
-   **Browsing and Dedicated Layouts:** Public recipes
    (`RecipeProposalList`) are displayed in a grid layout for
    exploration, while personal recipes (`OwnedRecipeProposalList`) use
    a list layout.
-   **Multi-Filter Search with Debouncing:** Optimized text search
    implemented using `Flow` operators to reduce unnecessary
    computations during typing, combined with filters for
    **ingredients**, **servings**, **price range**, and **dietary
    restrictions**.

### Favorites and Review System

-   Dedicated screen displaying the favorite recipes of user `101`.
-   Review module supporting ratings, textual notes, and practical
    cooking suggestions. Two sample reviews are included for testing
    purposes (one on a personal recipe and one on another user's
    recipe).

### Cloud Notifications and Feedback

-   In-app notification system based on **Snackbars** managed through
    `SnackbarHostState`.
-   **Implemented triggers:** notifications when another user forks one
    of your recipes, publishes a recipe matching your profile
    preferences, or leaves a review on one of your recipes. Tapping a
    notification opens the related resource through deep links.

### Extra Feature: Social Following & Dynamic Feed

As a project extension, a **user following system** has been
implemented:

-   Users can follow authors directly from their profile page. The
    operation atomically updates the relationship array stored in Cloud
    Firestore.
-   The **Home Page** includes a **personalized dynamic feed** that
    displays newly published recipes from followed users in real time,
    placing them at the top of the screen for a customized browsing
    experience.
