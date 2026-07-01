package com.example.la_mx_gmmlife_portal.features.policy

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.la_mx_gmmlife_portal.core.network.Policy

@Composable
fun PolicyScreen(
    viewModel: PolicyViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        when (val state = uiState) {
            is PolicyUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }
            is PolicyUiState.Success -> {
                PolicyList(
                    policies = state.policies,
                    onRenew = { viewModel.renewPolicy(it) }
                )
            }
            is PolicyUiState.Error -> {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}

@Composable
fun PolicyList(policies: List<Policy>, onRenew: (String) -> Unit) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "My Policies",
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        items(policies) { policy ->
            PolicyCard(policy, onRenew)
        }
    }
}

@Composable
fun PolicyCard(policy: Policy, onRenew: (String) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = policy.type, style = MaterialTheme.typography.titleMedium)
                StatusBadge(status = policy.status)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "ID: ${policy.id}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Premium: $${policy.premium}", style = MaterialTheme.typography.bodyLarge)
            
            if (policy.status == "Active" || policy.status == "Expired") {
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    if (policy.status == "Active") {
                        OutlinedButton(
                            onClick = { /* Download PDF logic */ },
                            modifier = Modifier.padding(end = 8.dp),
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp)
                        ) {
                            Text("Certificate", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                    Button(
                        onClick = { onRenew(policy.id) },
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 0.dp)
                    ) {
                        Text("Renew Now", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun StatusBadge(status: String) {
    val color = when (status) {
        "Active" -> Color(0xFF4CAF50)
        "Pending" -> Color(0xFFFFC107)
        else -> Color(0xFFF44336)
    }
    Surface(
        color = color.copy(alpha = 0.1f),
        contentColor = color,
        shape = MaterialTheme.shapes.small
    ) {
        Text(
            text = status,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall
        )
    }
}
