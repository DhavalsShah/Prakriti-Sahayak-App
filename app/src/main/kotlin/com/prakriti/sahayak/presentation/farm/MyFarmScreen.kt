package com.prakriti.sahayak.presentation.farm

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.prakriti.sahayak.domain.entities.FarmerProfile

private val DarkGreen = Color(0xFF1B3A1B)
private val AccentGreen = Color(0xFF8BC34A)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyFarmScreen(
    viewModel: MyFarmViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val isEditing by viewModel.isEditing.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("My Farm") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = DarkGreen,
                    titleContentColor = Color.White
                ),
                actions = {
                    when (uiState) {
                        is MyFarmUiState.Success -> {
                            if (isEditing) {
                                TextButton(onClick = { viewModel.cancelEditing() }) {
                                    Text("Cancel", color = Color.White)
                                }
                            } else {
                                IconButton(onClick = { viewModel.startEditing() }) {
                                    Icon(
                                        imageVector = Icons.Default.Edit,
                                        contentDescription = "Edit Profile",
                                        tint = Color.White
                                    )
                                }
                            }
                        }
                        else -> {}
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(DarkGreen)
                .padding(paddingValues)
        ) {
            when (val state = uiState) {
                is MyFarmUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = AccentGreen
                    )
                }
                is MyFarmUiState.Saving -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center),
                        color = AccentGreen
                    )
                }
                is MyFarmUiState.NoProfile -> {
                    NoProfileContent()
                }
                is MyFarmUiState.Success -> {
                    if (isEditing) {
                        EditProfileContent(
                            profile = state.profile,
                            onSave = { viewModel.saveProfile(it) }
                        )
                    } else {
                        ProfileDisplayContent(profile = state.profile)
                    }
                }
                is MyFarmUiState.Error -> {
                    ErrorContent(
                        message = state.message,
                        onRetry = { viewModel.loadFarmerProfile() }
                    )
                }
            }
        }
    }
}

@Composable
private fun NoProfileContent() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Person,
            contentDescription = null,
            tint = AccentGreen,
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "No Profile Found",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Please complete onboarding first",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.7f)
        )
    }
}

@Composable
private fun ErrorContent(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(80.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Error",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.7f)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(
                containerColor = AccentGreen
            )
        ) {
            Text("Retry")
        }
    }
}

@Composable
private fun ProfileDisplayContent(profile: FarmerProfile) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Personal Information Card
        ProfileCard(title = "Personal Information") {
            ProfileItem(label = "Name", value = profile.name)
            ProfileItem(label = "Language", value = profile.language)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Location Card
        ProfileCard(title = "Location") {
            ProfileItem(label = "Village", value = profile.location.village)
            ProfileItem(label = "District", value = profile.location.district)
            ProfileItem(label = "State", value = profile.location.state)
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Farm Details Card
        ProfileCard(title = "Farm Details") {
            ProfileItem(label = "Total Land", value = "${profile.totalLandAcres} acres")
            ProfileItem(label = "Cow Count", value = profile.cowCount.toString())
            ProfileItem(label = "Buffalo Count", value = profile.buffaloCount.toString())
        }
    }
}

@Composable
private fun ProfileCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.1f)
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = AccentGreen
            )
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun ProfileItem(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.7f)
        )
        Text(
            text = value,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color.White
        )
    }
}


@Composable
private fun EditProfileContent(
    profile: FarmerProfile,
    onSave: (FarmerProfile) -> Unit
) {
    var name by remember { mutableStateOf(profile.name) }
    var village by remember { mutableStateOf(profile.location.village) }
    var district by remember { mutableStateOf(profile.location.district) }
    var state by remember { mutableStateOf(profile.location.state) }
    var totalLand by remember { mutableStateOf(profile.totalLandAcres.toString()) }
    var cowCount by remember { mutableStateOf(profile.cowCount.toString()) }
    var buffaloCount by remember { mutableStateOf(profile.buffaloCount.toString()) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        // Personal Information
        Text(
            text = "Personal Information",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AccentGreen,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Name") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Location
        Text(
            text = "Location",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AccentGreen,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        OutlinedTextField(
            value = village,
            onValueChange = { village = it },
            label = { Text("Village") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = district,
            onValueChange = { district = it },
            label = { Text("District") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = state,
            onValueChange = { state = it },
            label = { Text("State") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Farm Details
        Text(
            text = "Farm Details",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = AccentGreen,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        OutlinedTextField(
            value = totalLand,
            onValueChange = { totalLand = it },
            label = { Text("Total Land (acres)") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = cowCount,
            onValueChange = { cowCount = it },
            label = { Text("Cow Count") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(12.dp))
        
        OutlinedTextField(
            value = buffaloCount,
            onValueChange = { buffaloCount = it },
            label = { Text("Buffalo Count") },
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = AccentGreen,
                unfocusedBorderColor = Color.White.copy(alpha = 0.5f),
                focusedLabelColor = AccentGreen,
                unfocusedLabelColor = Color.White.copy(alpha = 0.7f)
            )
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Save Button
        Button(
            onClick = {
                val updatedProfile = profile.copy(
                    name = name,
                    location = profile.location.copy(
                        village = village,
                        district = district,
                        state = state
                    ),
                    totalLandAcres = totalLand.toDoubleOrNull() ?: profile.totalLandAcres,
                    cowCount = cowCount.toIntOrNull() ?: profile.cowCount,
                    buffaloCount = buffaloCount.toIntOrNull() ?: profile.buffaloCount
                )
                onSave(updatedProfile)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = AccentGreen,
                contentColor = DarkGreen
            )
        ) {
            Text(
                text = "Save Changes",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
    }
}
