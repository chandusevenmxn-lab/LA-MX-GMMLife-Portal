package com.example.la_mx_gmmlife_portal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.la_mx_gmmlife_portal.ui.theme.LAMXGMMLifePortalTheme

import androidx.compose.runtime.collectAsState
import com.example.la_mx_gmmlife_portal.core.auth.AuthRepository
import com.example.la_mx_gmmlife_portal.features.auth.LoginScreen
import com.example.la_mx_gmmlife_portal.features.policy.PolicyScreen
import com.example.la_mx_gmmlife_portal.features.claims.ClaimsScreen
import com.example.la_mx_gmmlife_portal.features.home.HomeScreen

import com.example.la_mx_gmmlife_portal.core.telemetry.TelemetryManager
import androidx.compose.runtime.LaunchedEffect

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LAMXGMMLifePortalTheme {
                val authToken by AuthRepository.authToken.collectAsState()

                if (authToken == null) {
                    LoginScreen(onLoginSuccess = {
                        // Navigation handled by StateFlow update
                    })
                } else {
                    LAMXGMMLifePortalApp()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@PreviewScreenSizes
@Composable
fun LAMXGMMLifePortalApp() {
    var currentDestination by rememberSaveable { mutableStateOf(AppDestinations.HOME) }
    var claimsInitialTab by rememberSaveable { mutableStateOf(0) }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            AppDestinations.entries.forEach {
                item(
                    icon = {
                        Icon(
                            painterResource(it.icon),
                            contentDescription = it.label
                        )
                    },
                    label = { Text(it.label) },
                    selected = it == currentDestination,
                    onClick = { 
                        currentDestination = it
                        if (it == AppDestinations.CLAIMS) claimsInitialTab = 0
                    }
                )
            }
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Zurich Life Portal") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        titleContentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
            }
        ) { innerPadding ->
            LaunchedEffect(currentDestination) {
                TelemetryManager.logPageView(currentDestination.name)
            }
            // Routing logic based on the ecosystem's services
            Box(modifier = Modifier.padding(innerPadding)) {
                when (currentDestination) {
                    AppDestinations.HOME -> HomeScreen(
                        onNavigateToPolicies = { currentDestination = AppDestinations.POLICIES },
                        onNavigateToClaims = { 
                            claimsInitialTab = 0
                            currentDestination = AppDestinations.CLAIMS 
                        },
                        onNavigateToTrackClaims = {
                            claimsInitialTab = 1
                            currentDestination = AppDestinations.CLAIMS
                        },
                        onNavigateToProfile = { currentDestination = AppDestinations.PROFILE }
                    )
                    AppDestinations.POLICIES -> PolicyScreen()
                    AppDestinations.CLAIMS -> ClaimsScreen(initialTab = claimsInitialTab)
                    AppDestinations.PROFILE -> ProfileScreen()
                }
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("User Profile", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { AuthRepository.logout() }) {
            Text("Logout")
        }
    }
}

// Aligned with the suggested Microservices feature set
enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    POLICIES("Policies", R.drawable.ic_policy),
    CLAIMS("Claims", R.drawable.ic_assignment),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Welcome to $name",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LAMXGMMLifePortalTheme {
        Greeting("Android")
    }
}
