package com.prakriti.sahayak.presentation.calculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalculatorScreen(
    onNavigateBack: () -> Unit,
    viewModel: CalculatorViewModel = hiltViewModel()
) {
    val calculatorState by viewModel.calculatorState.collectAsState()
    val cowCount by viewModel.cowCount.collectAsState()
    val buffaloCount by viewModel.buffaloCount.collectAsState()
    val landSizeAcres by viewModel.landSizeAcres.collectAsState()

    var cowCountText by remember { mutableStateOf("0") }
    var buffaloCountText by remember { mutableStateOf("0") }
    var landSizeText by remember { mutableStateOf("0.0") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jeevamrut Calculator", fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Enter your farm details:",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 20.sp
            )

            // Cow Count Input
            OutlinedTextField(
                value = cowCountText,
                onValueChange = { 
                    cowCountText = it
                    it.toIntOrNull()?.let { count -> viewModel.updateCowCount(count) }
                },
                label = { Text("Number of Cows", fontSize = 16.sp) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
            )

            // Buffalo Count Input
            OutlinedTextField(
                value = buffaloCountText,
                onValueChange = { 
                    buffaloCountText = it
                    it.toIntOrNull()?.let { count -> viewModel.updateBuffaloCount(count) }
                },
                label = { Text("Number of Buffaloes", fontSize = 16.sp) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
            )

            // Land Size Input
            OutlinedTextField(
                value = landSizeText,
                onValueChange = { 
                    landSizeText = it
                    it.toDoubleOrNull()?.let { acres -> viewModel.updateLandSize(acres) }
                },
                label = { Text("Land Size (acres)", fontSize = 16.sp) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp),
                textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
            )

            // Calculate Button
            Button(
                onClick = { viewModel.calculateRecipe() },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
            ) {
                Text("Calculate Recipe", fontSize = 18.sp)
            }

            // Results Display
            when (val state = calculatorState) {
                is CalculatorState.Loading -> {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
                is CalculatorState.Success -> {
                    RecipeResultCard(recipe = state.recipe)
                }
                is CalculatorState.Error -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = "Error: ${state.message}",
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onErrorContainer,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }
                is CalculatorState.Initial -> {
                    // No results yet
                }
            }
        }
    }
}

@Composable
fun RecipeResultCard(recipe: com.prakriti.sahayak.domain.entities.JeevamrutRecipe) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Jeevamrut Recipe",
                style = MaterialTheme.typography.titleLarge,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.primary
            )

            Divider()

            RecipeIngredient("Cow Dung", "${recipe.cowDungKg} kg")
            RecipeIngredient("Cow Urine", "${recipe.cowUrineLiters} liters")
            RecipeIngredient("Jaggery", "${recipe.jaggeryKg} kg")
            RecipeIngredient("Pulse Flour", "${recipe.pulseFlourKg} kg")
            RecipeIngredient("Soil", "${recipe.soilKg} kg")
            RecipeIngredient("Water", "${recipe.waterLiters} liters")
        }
    }
}

@Composable
fun RecipeIngredient(name: String, amount: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = name,
            fontSize = 16.sp,
            style = MaterialTheme.typography.bodyLarge
        )
        Text(
            text = amount,
            fontSize = 16.sp,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.primary
        )
    }
}
