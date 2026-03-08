package com.prakriti.sahayak.presentation.onboarding.steps

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.prakriti.sahayak.presentation.onboarding.components.*

@Composable
fun LandSizeStep(
    landSize: Double,
    onLandSizeChanged: (Double) -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit,
    onBack: () -> Unit,
    progress: Pair<Int, Int>
) {
    OnboardingCard {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProgressIndicator(progress.first, progress.second)
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "📏 How much land do you farm?",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "Tap to select or enter custom amount",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LandSizeCard("🌾", "1-2\nacres", 1.5, landSize == 1.5) {
                    onLandSizeChanged(1.5)
                }
                LandSizeCard("🌾🌾", "3-5\nacres", 4.0, landSize == 4.0) {
                    onLandSizeChanged(4.0)
                }
                LandSizeCard("🌾🌾🌾", "5-10\nacres", 7.5, landSize == 7.5) {
                    onLandSizeChanged(7.5)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LandSizeCard("🌾🌾🌾🌾", "10+\nacres", 15.0, landSize == 15.0) {
                    onLandSizeChanged(15.0)
                }
                
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .height(100.dp)
                        .padding(horizontal = 4.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White.copy(alpha = 0.9f)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Custom",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1B5E20)
                        )
                        OutlinedTextField(
                            value = if (landSize > 0 && landSize !in listOf(1.5, 4.0, 7.5, 15.0)) landSize.toString() else "",
                            onValueChange = { 
                                it.toDoubleOrNull()?.let { value -> onLandSizeChanged(value) }
                            },
                            modifier = Modifier
                                .width(80.dp)
                                .height(40.dp),
                            textStyle = MaterialTheme.typography.bodySmall,
                            singleLine = true,
                            placeholder = { Text("acres", fontSize = 10.sp) }
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onSkip) {
                    Text("Skip", color = Color.White)
                }
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Composable
fun LivestockStep(
    cowCount: Int,
    buffaloCount: Int,
    goatCount: Int,
    chickenCount: Int,
    onCowCountChanged: (Int) -> Unit,
    onBuffaloCountChanged: (Int) -> Unit,
    onGoatCountChanged: (Int) -> Unit,
    onChickenCountChanged: (Int) -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit,
    onBack: () -> Unit,
    progress: Pair<Int, Int>
) {
    OnboardingCard {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProgressIndicator(progress.first, progress.second)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "🐄 Do you have any livestock?",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Tap the animals you have:",
                fontSize = 16.sp,
                color = Color.White.copy(alpha = 0.9f)
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LivestockCard("🐄", "Cows", cowCount, onCowCountChanged)
                LivestockCard("🐃", "Buffaloes", buffaloCount, onBuffaloCountChanged)
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                LivestockCard("🐐", "Goats", goatCount, onGoatCountChanged)
                LivestockCard("🐔", "Chickens", chickenCount, onChickenCountChanged)
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "Or say: \"I have 2 cows\" 🎤",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onSkip) {
                    Text("Skip", color = Color.White)
                }
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Text("Next")
                }
            }
        }
    }
}

@Composable
fun FarmingTypeStep(
    farmingType: String,
    onFarmingTypeSelected: (String) -> Unit,
    onNext: () -> Unit,
    onSkip: () -> Unit,
    onBack: () -> Unit,
    progress: Pair<Int, Int>
) {
    OnboardingCard {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProgressIndicator(progress.first, progress.second)
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text(
                text = "🌱 What type of farming do you\ncurrently practice?",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            FarmingTypeCard(
                emoji = "🧪",
                title = "Chemical Farming",
                description = "Using fertilizers/pesticides",
                isSelected = farmingType == "Chemical",
                onClick = { onFarmingTypeSelected("Chemical") }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            FarmingTypeCard(
                emoji = "🌿",
                title = "Mixed",
                description = "Some organic, some chemical",
                isSelected = farmingType == "Mixed",
                onClick = { onFarmingTypeSelected("Mixed") }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            FarmingTypeCard(
                emoji = "✅",
                title = "Already Organic",
                description = "Fully organic farming",
                isSelected = farmingType == "Organic",
                onClick = { onFarmingTypeSelected("Organic") }
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "🎤 Or just tell me",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                TextButton(onClick = onSkip) {
                    Text("Skip", color = Color.White)
                }
                Button(
                    onClick = onNext,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF4CAF50)
                    )
                ) {
                    Text("Next")
                }
            }
        }
    }
}
