package com.example.la_mx_gmmlife_portal.features.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.la_mx_gmmlife_portal.R

@Composable
fun HomeScreen(
    onNavigateToPolicies: () -> Unit,
    onNavigateToClaims: () -> Unit,
    onNavigateToTrackClaims: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Welcome, Customer",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = "Manage your insurance at your fingertips",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HomeCard(
                    title = "View Policies",
                    icon = R.drawable.ic_policy,
                    onClick = onNavigateToPolicies
                )
            }
            item {
                HomeCard(
                    title = "Submit Claims",
                    icon = R.drawable.ic_assignment,
                    onClick = onNavigateToClaims
                )
            }
            item {
                HomeCard(
                    title = "Track Claims",
                    icon = R.drawable.ic_assignment, // Reusing icon for now
                    onClick = onNavigateToTrackClaims
                )
            }
            item {
                HomeCard(
                    title = "Renew Policies",
                    icon = R.drawable.ic_policy,
                    onClick = onNavigateToPolicies
                )
            }
            item {
                HomeCard(
                    title = "My Profile",
                    icon = R.drawable.ic_account_box,
                    onClick = onNavigateToProfile
                )
            }
        }
    }
}

@Composable
fun HomeCard(title: String, icon: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(140.dp)
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                painter = painterResource(id = icon),
                contentDescription = title,
                modifier = Modifier.size(48.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium)
        }
    }
}
