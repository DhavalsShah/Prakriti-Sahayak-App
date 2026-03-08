package com.prakriti.sahayak.presentation.timeline

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import java.time.LocalDate
import java.time.temporal.ChronoUnit

// Custom dark green color scheme
private val DarkGreen = Color(0xFF1B3A1B)
private val MediumGreen = Color(0xFF2D5A2D)
private val LightGreen = Color(0xFF4CAF50)
private val AccentGreen = Color(0xFF8BC34A)
private val CardGreen = Color(0xFF234023)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineDashboardScreen(
    onNavigateToCalculator: () -> Unit,
    onNavigateToAI: () -> Unit,
    viewModel: TimelineViewModel = hiltViewModel()
) {
    val timelineState by viewModel.timelineState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGreen)
    ) {
        when (val state = timelineState) {
            is TimelineState.Loading -> {
                CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center),
                    color = AccentGreen
                )
            }
            is TimelineState.Success -> {
                TimelineContent(
                    timeline = state.timeline,
                    onNavigateToCalculator = onNavigateToCalculator,
                    onNavigateToAI = onNavigateToAI,
                    onYearUpdate = { year -> viewModel.updateConversionYear(year) }
                )
            }
            is TimelineState.Error -> {
                Column(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Error: ${state.message}",
                        fontSize = 16.sp,
                        color = Color.Red
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { viewModel.loadTimeline() },
                        modifier = Modifier.heightIn(min = 48.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightGreen
                        )
                    ) {
                        Text("Retry", fontSize = 16.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun TimelineContent(
    timeline: com.prakriti.sahayak.domain.entities.Timeline,
    onNavigateToCalculator: () -> Unit,
    onNavigateToAI: () -> Unit,
    onYearUpdate: (Int) -> Unit
) {
    val scrollState = rememberScrollState()
    
    // Calculate months completed (assuming 12 months per year)
    val monthsCompleted = (timeline.currentYear - 1) * 12 + 4 // Example: 4 months into current year
    val totalMonths = 36
    val completionPercentage = (monthsCompleted.toFloat() / totalMonths * 100).toInt()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp)
    ) {
        // Header with profile and notification
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(LightGreen),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(12.dp))
                
                Column {
                    Text(
                        text = "NAMASTE",
                        fontSize = 12.sp,
                        color = AccentGreen,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = "Rajesh Kumar",
                        fontSize = 18.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            // Notification icon
            IconButton(onClick = { /* Handle notification */ }) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.White
                )
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        // Circular Progress Indicator
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressWithLabel(
                progress = monthsCompleted.toFloat() / totalMonths,
                monthsCompleted = monthsCompleted,
                totalMonths = totalMonths,
                phaseLabel = timeline.phaseLabel
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Completion percentage text
        Text(
            text = "Your organic transition is $completionPercentage% complete",
            fontSize = 14.sp,
            color = Color.White.copy(alpha = 0.7f),
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Soil Carbon Improvement Card
        SoilMetricCard(
            title = "Soil Carbon Improvement",
            value = "+1.2%",
            change = "+0.05%",
            lastUpdated = "2 DAYS AGO",
            region = "KARNATAKA"
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Soil Moisture and Biomass Index
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SmallMetricCard(
                title = "Soil Moisture",
                value = "24%",
                modifier = Modifier.weight(1f)
            )
            SmallMetricCard(
                title = "Biomass Index",
                value = "0.82",
                modifier = Modifier.weight(1f)
            )
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Upcoming Tasks Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Upcoming Tasks",
                fontSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            TextButton(onClick = { /* View calendar */ }) {
                Text(
                    text = "View Calendar",
                    color = AccentGreen,
                    fontSize = 14.sp
                )
            }
        }
        
        Spacer(modifier = Modifier.height(12.dp))
        
        // Task Card
        TaskCard(
            title = "Quarterly Soil Test",
            dueDate = "Due in 4 days",
            onLogClick = { /* Handle log */ }
        )
        
        Spacer(modifier = Modifier.height(16.dp)) // Reduced space for bottom navigation
    }
}

@Composable
fun CircularProgressWithLabel(
    progress: Float,
    monthsCompleted: Int,
    totalMonths: Int,
    phaseLabel: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(240.dp)
    ) {
        // Background circle
        Canvas(modifier = Modifier.size(240.dp)) {
            drawArc(
                color = MediumGreen,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round),
                size = Size(size.width, size.height)
            )
        }
        
        // Progress arc
        Canvas(modifier = Modifier.size(240.dp)) {
            drawArc(
                color = AccentGreen,
                startAngle = -90f,
                sweepAngle = 360f * progress,
                useCenter = false,
                style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round),
                size = Size(size.width, size.height)
            )
        }
        
        // Center content
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "$monthsCompleted",
                fontSize = 64.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "OF $totalMonths MONTHS",
                fontSize = 14.sp,
                color = Color.White.copy(alpha = 0.6f),
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* Handle transition phase */ },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MediumGreen
                ),
                shape = RoundedCornerShape(20.dp),
                contentPadding = PaddingValues(horizontal = 24.dp, vertical = 8.dp)
            ) {
                Text(
                    text = phaseLabel.uppercase(),
                    fontSize = 12.sp,
                    color = AccentGreen,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun SoilMetricCard(
    title: String,
    value: String,
    change: String,
    lastUpdated: String,
    region: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardGreen
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        text = title,
                        fontSize = 14.sp,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = value,
                        fontSize = 32.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Change indicator
                Surface(
                    color = LightGreen.copy(alpha = 0.2f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "↗",
                            color = LightGreen,
                            fontSize = 14.sp
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = change,
                            color = LightGreen,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Simple trend graph
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
            ) {
                val path = Path()
                val points = listOf(0.2f, 0.4f, 0.3f, 0.6f, 0.5f, 0.8f, 0.7f)
                val stepX = size.width / (points.size - 1)
                
                points.forEachIndexed { index, value ->
                    val x = index * stepX
                    val y = size.height * (1 - value)
                    if (index == 0) {
                        path.moveTo(x, y)
                    } else {
                        path.lineTo(x, y)
                    }
                }
                
                drawPath(
                    path = path,
                    color = LightGreen,
                    style = Stroke(width = 3.dp.toPx())
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = "LAST UPDATED: $lastUpdated • REGION: $region",
                fontSize = 11.sp,
                color = Color.White.copy(alpha = 0.5f)
            )
        }
    }
}

@Composable
fun SmallMetricCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = CardGreen
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            // Icon placeholder
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(LightGreen.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (title.contains("Moisture")) "💧" else "🌿",
                    fontSize = 18.sp
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Text(
                text = title,
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.7f)
            )
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = value,
                fontSize = 24.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TaskCard(
    title: String,
    dueDate: String,
    onLogClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = CardGreen
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Icon
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(LightGreen.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🧪",
                        fontSize = 20.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = title,
                        fontSize = 16.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = dueDate,
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.6f)
                    )
                }
            }
            
            Button(
                onClick = onLogClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightGreen
                ),
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
            ) {
                Text(
                    text = "LOG",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
