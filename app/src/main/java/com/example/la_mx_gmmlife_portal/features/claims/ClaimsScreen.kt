package com.example.la_mx_gmmlife_portal.features.claims

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.la_mx_gmmlife_portal.core.network.Claim
import com.example.la_mx_gmmlife_portal.core.network.Policy
import android.net.Uri

@Composable
fun ClaimsScreen(
    initialTab: Int = 0,
    viewModel: ClaimsViewModel = viewModel()
) {
    var selectedTab by remember { mutableIntStateOf(initialTab) }
    val tabs = listOf("Submit Claim", "Track Status")

    Column(modifier = Modifier.fillMaxSize()) {
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        when (selectedTab) {
            0 -> SubmitClaimForm(viewModel)
            1 -> ClaimStatusList(viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubmitClaimForm(viewModel: ClaimsViewModel) {
    val uiState by viewModel.uiState.collectAsState()
    val policies by viewModel.policies.collectAsState()

    var selectedPolicy by remember { mutableStateOf<Policy?>(null) }
    var description by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Policy Selection Dropdown
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded },
            modifier = Modifier.fillMaxWidth()
        ) {
            OutlinedTextField(
                value = selectedPolicy?.let { "${it.type} (${it.id})" } ?: "Select Policy",
                onValueChange = {},
                readOnly = true,
                label = { Text("Policy") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor().fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                policies.forEach { policy ->
                    DropdownMenuItem(
                        text = { Text("${policy.type} (${policy.id})") },
                        onClick = {
                            selectedPolicy = policy
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Claim Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Estimated Amount ($)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Spacer(modifier = Modifier.height(16.dp))

        var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
        val launcher = rememberLauncherForActivityResult(
            contract = ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            selectedFileUri = uri
        }
        
        OutlinedCard(
            modifier = Modifier.fillMaxWidth(),
            onClick = { launcher.launch("*/*") }
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = selectedFileUri?.lastPathSegment ?: "Upload Evidence (PDF/Image)",
                    modifier = Modifier.weight(1f)
                )
                if (selectedFileUri != null) {
                    TextButton(onClick = { selectedFileUri = null }) {
                        Text("Remove")
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        if (uiState is ClaimsUiState.Error) {
            Text(
                text = (uiState as ClaimsUiState.Error).message,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        if (uiState is ClaimsUiState.Success) {
            Text(
                text = (uiState as ClaimsUiState.Success).message,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            Button(onClick = { 
                viewModel.resetState()
                description = ""
                amount = ""
                selectedPolicy = null
                selectedFileUri = null
            }) {
                Text("Submit Another Claim")
            }
        } else {
            Button(
                onClick = { 
                    selectedPolicy?.id?.let { id ->
                        viewModel.submitClaim(id, description, amount.toDoubleOrNull() ?: 0.0)
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = uiState !is ClaimsUiState.Loading && selectedPolicy != null
            ) {
                if (uiState is ClaimsUiState.Loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Submit Claim")
                }
            }
        }
    }
}

@Composable
fun ClaimStatusList(viewModel: ClaimsViewModel) {
    val claims by viewModel.claims.collectAsState()

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(claims) { claim ->
            ClaimCard(claim)
        }
    }
}

@Composable
fun ClaimCard(claim: Claim) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = "Claim ID: ${claim.id}", style = MaterialTheme.typography.titleMedium)
                ClaimStatusBadge(status = claim.status)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Policy: ${claim.policyId}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Description: ${claim.description}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Amount: $${claim.amount}", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun ClaimStatusBadge(status: String) {
    val color = when (status) {
        "Approved" -> Color(0xFF4CAF50)
        "Pending" -> Color(0xFFFFC107)
        "Rejected" -> Color(0xFFF44336)
        else -> Color.Gray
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
