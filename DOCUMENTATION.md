# LA-MX-GMMLife-Portal Android Project Documentation

## 1. Architecture Overview
The project follows a **Clean Architecture** approach using **MVVM (Model-View-ViewModel)** with a feature-based folder structure. It is designed to mirror the backend microservices ecosystem.

### Key Layers:
*   **UI Layer (Jetpack Compose)**: Implementation of the **Zurich Design System** using a custom Material3 theme.
*   **Domain Layer (Repositories)**: Decouples UI logic from data sources (API, Local Storage, SAF).
*   **Data Layer (Retrofit/OkHttp)**: Handles REST operations and secure communication.

---

## 2. Feature Modules

### Identity & Access Management (IAM)
*   **Integration**: Okta OIDC SDK (`com.okta.android:okta-oidc-android`).
*   **Components**: 
    *   `OktaConfig.kt`: Manages OIDC configuration (Client ID, Redirect URIs).
    *   `AuthRepository.kt`: Handles token lifecycle and login states.
*   **Security**: `AuthInterceptor.kt` automatically adds JWT Bearer tokens to all API requests.

### Policy Service
*   **Functionality**: Fetching policies and renewing active/expired policies.
*   **Components**: 
    *   `PolicyRepository.kt`: Bridge to the Policy microservice.
    *   `PolicyViewModel.kt`: Manages policy list and renewal states.
*   **UI**: `PolicyScreen.kt` with Zurich-branded cards and status badges.

### Claims Service
*   **Functionality**: Claim submission and status tracking.
*   **Components**:
    *   `ClaimsRepository.kt`: Handles submission via REST POST operations.
    *   `ClaimsScreen.kt`: A dual-tab interface for "Submit" and "Track".
*   **Document Upload**: Uses Android **Storage Access Framework (SAF)** to browse and upload evidence (PDFs/Images).

### Payment Service
*   **Functionality**: Processing premium payments during renewal.
*   **Integration**: `PaymentRepository.kt` simulates transactions and reports to telemetry.

---

## 3. Core Utilities

### Telemetry & Monitoring
*   **Component**: `TelemetryManager.kt`.
*   **Implementation**: Ready for **Azure Monitor / Dynatrace**.
*   **Tracking**: 
    *   Page views (via `LaunchedEffect` in `MainActivity`).
    *   Critical events (Payment, Claim Submission).
    *   Exception/Error tracking across all repositories.

### Network Stack
*   **Stack**: Retrofit 2 + OkHttp 4 + GSON.
*   **Base URL**: Configured in `NetworkModule.kt`.
*   **Logging**: `HttpLoggingInterceptor` included for debug builds.

---

## 4. Testing Strategy
*   **Frameworks**: JUnit 4 + MockK.
*   **Strategy**: Unit testing repositories to ensure business logic integrity.
*   **Example**: `PolicyRepositoryTest.kt` verifies successful data fetching and renewal logic.

---

## 5. Build Configuration
*   **SDK Versions**: `compileSdk 36`, `minSdk 24`.
*   **Dependency Management**: Centralized in `gradle/libs.versions.toml`.
*   **Manifest Placeholders**: `appAuthRedirectScheme` configured for Okta browser redirects.

---

## 6. Zurich Design System Integration
*   **Colors**: Defined in `Color.kt` (ZurichBlue, ZurichLightBlue, ZurichGray).
*   **Theme**: Applied in `Theme.kt` to ensure brand consistency across Dark and Light modes.
