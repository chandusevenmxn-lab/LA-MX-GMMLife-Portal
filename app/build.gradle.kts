import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.la_mx_gmmlife_portal"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.la_mx_gmmlife_portal"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        val secrets = Properties()
        val secretsFile = rootProject.file("secrets.properties")
        if (secretsFile.exists()) {
            secrets.load(secretsFile.inputStream())
        }

        buildConfigField("String", "OKTA_CLIENT_ID", "\"${secrets.getProperty("OKTA_CLIENT_ID") ?: ""}\"")
        buildConfigField("String", "OKTA_DISCOVERY_URI", "\"${secrets.getProperty("OKTA_DISCOVERY_URI") ?: ""}\"")
        buildConfigField("String", "OKTA_REDIRECT_URI", "\"${secrets.getProperty("OKTA_REDIRECT_URI") ?: ""}\"")
        buildConfigField("String", "OKTA_LOGOUT_URI", "\"${secrets.getProperty("OKTA_LOGOUT_URI") ?: ""}\"")

        manifestPlaceholders["appAuthRedirectScheme"] = "com.example.la.mx.gmmlife.portal"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material3.adaptive.navigation.suite)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.okta.oidc)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}