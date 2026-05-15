// File: app/src/main/java/com/example/suryashakti/solarmonitor/ui/screens/DashboardScreen.kt

package com.suryashakti.solarmonitor.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.SolarPower
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.suryashakti.solarmonitor.viewmodel.DashboardUiState
import com.suryashakti.solarmonitor.viewmodel.EnergyViewModel
import com.suryashakti.solarmonitor.ui.componets.InputDialog
import com.suryashakti.solarmonitor.data.local.EnergyEntity
import com.suryashakti.solarmonitor.data.remote.SunLevel
import com.suryashakti.solarmonitor.data.remote.WeatherState
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: EnergyViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val weatherState by viewModel.weatherState.collectAsState()
    val energyList by viewModel.energyList.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    var selectedTab by remember { mutableIntStateOf(0) }

    LaunchedEffect(uiState.snackbarMessage) {
        uiState.snackbarMessage?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSnackbar()
        }
    }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Filled.SolarPower,
                            contentDescription = null,
                            tint = Color(0xFFFFB300),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = "Surya-Shakti",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Solar Energy Monitor",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.Gray
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                    titleContentColor = Color.White
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.Black,
                tonalElevation = 0.dp
            ) {
                NavigationBarItem(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFFFB300),
                        selectedTextColor = Color(0xFFFFB300),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Filled.Analytics, contentDescription = "Analytics") },
                    label = { Text("Analytics") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFFFB300),
                        selectedTextColor = Color(0xFFFFB300),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Transparent
                    )
                )
                NavigationBarItem(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Filled.Lightbulb, contentDescription = "Suggestions") },
                    label = { Text("Suggestions") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color(0xFFFFB300),
                        selectedTextColor = Color(0xFFFFB300),
                        unselectedIconColor = Color.Gray,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Transparent
                    )
                )
            }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Box(modifier = Modifier.padding(paddingValues).fillMaxSize().background(Color.Black)) {
            when (selectedTab) {
                0 -> HomeScreen(uiState, energyList, viewModel)
                1 -> AnalyticsScreen(uiState)
                2 -> SuggestionsScreen(uiState, weatherState)
            }
        }
    }

    if (uiState.showInputDialog) {
        InputDialog(
            isSaving = uiState.isInsertingData,
            onDismiss = { viewModel.dismissInputDialog() },
            onSave = { gen, con, rate ->
                viewModel.insertEnergyData(gen, con, rate)
            }
        )
    }
}

@Composable
fun HomeScreen(state: DashboardUiState, energyList: List<EnergyEntity>, viewModel: EnergyViewModel) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            MainGaugeCard(state)
        }

        item {
            ProsumerStatusCard(state)
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Solar Generated",
                    value = "${"%.1f".format(state.totalGeneration)} kWh",
                    icon = Icons.Filled.SolarPower
                )
                MetricCard(
                    modifier = Modifier.weight(1f),
                    title = "Consumed",
                    value = "${"%.1f".format(state.totalConsumption)} kWh",
                    icon = Icons.Filled.Bolt
                )
            }
        }

        item {
            NetSavingsCard(state)
        }

        item {
            Button(
                onClick = { viewModel.showInputDialog() },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFB300))
            ) {
                Icon(Icons.Filled.Add, contentDescription = null, tint = Color.Black)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Add Today's Data", color = Color.Black, fontWeight = FontWeight.Bold)
            }
        }
        
        item {
            Text(
                "Recent History",
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        items(energyList.take(5)) { entry ->
            EnergyHistoryCard(entry) { viewModel.deleteEntry(entry.id) }
        }
    }
}

@Composable
fun MainGaugeCard(state: DashboardUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFB300))
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(200.dp),
                contentAlignment = Alignment.Center
            ) {
                val total = state.totalGeneration + state.totalConsumption
                val solarPercentage = if (total > 0) {
                    (state.totalGeneration / total * 100).coerceIn(0.0, 100.0)
                } else 0.0

                Canvas(modifier = Modifier.fillMaxSize()) {
                    drawArc(
                        color = Color.Black.copy(alpha = 0.1f),
                        startAngle = 135f,
                        sweepAngle = 270f,
                        useCenter = false,
                        style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round)
                    )
                    drawArc(
                        color = Color.Black,
                        startAngle = 135f,
                        sweepAngle = (270 * (solarPercentage / 100)).toFloat(),
                        useCenter = false,
                        style = Stroke(width = 20.dp.toPx(), cap = StrokeCap.Round)
                    )
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "${solarPercentage.toInt()}%",
                        style = MaterialTheme.typography.displayMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = "Solar Power",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Black.copy(alpha = 0.7f)
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
            
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.Black.copy(alpha = 0.1f)))
            
            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                val total = state.totalGeneration + state.totalConsumption
                val gridPercent = if (total > 0) {
                    (state.totalConsumption / total * 100).coerceIn(0.0, 100.0)
                } else 0.0
                val indepPercent = if (total > 0) {
                    (state.totalGeneration / total * 100).coerceIn(0.0, 100.0)
                } else 0.0

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Grid Usage", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.6f))
                    Text("${gridPercent.toInt()}%", fontWeight = FontWeight.Bold, color = Color.Black)
                }
                Box(modifier = Modifier.width(1.dp).height(30.dp).background(Color.Black.copy(alpha = 0.1f)))
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Independence", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.6f))
                    Text("${indepPercent.toInt()}%", fontWeight = FontWeight.Bold, color = Color.Black)
                }
            }
        }
    }
}

@Composable
fun ProsumerStatusCard(state: DashboardUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Filled.TrendingUp, contentDescription = null, tint = Color(0xFFFFB300), modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (state.isProsumer) "You are a PROSUMER" else "You are a CONSUMER",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            Text(
                text = if (state.isProsumer) "Generating more than consuming!" else "Consuming more than generating",
                style = MaterialTheme.typography.labelSmall,
                color = Color.Gray
            )
        }
    }
}

@Composable
fun MetricCard(modifier: Modifier, title: String, value: String, icon: ImageVector) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = Color.Black, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(title, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}

@Composable
fun NetSavingsCard(state: DashboardUiState) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFB300))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Net Savings Today", style = MaterialTheme.typography.labelMedium, color = Color.Black.copy(alpha = 0.7f))
                Text("₹", fontWeight = FontWeight.Bold, color = Color.Black)
            }
            Text("₹${"%.2f".format(state.totalSavings)}", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = Color.Black)
            Text("${"%.1f".format(state.netEnergy)} kWh saved ↗ Exporting to Grid", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.6f))
        }
    }
}

@Composable
fun AnalyticsScreen(state: DashboardUiState) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Analytics", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
            Text("30-Day Energy Overview", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Daily Generation vs Consumption", fontWeight = FontWeight.Bold, color = Color.Black)
                    Spacer(modifier = Modifier.height(16.dp))
                    Box(modifier = Modifier.fillMaxWidth().height(200.dp).background(Color(0xFFF5F5F5))) {
                         Canvas(modifier = Modifier.fillMaxSize().padding(8.dp)) {
                             val barWidth = size.width / 10
                             for (i in 0..7) {
                                 drawRect(
                                     color = Color(0xFFFFB300),
                                     topLeft = androidx.compose.ui.geometry.Offset(i * barWidth * 1.2f, size.height * (0.3f + i * 0.05f)),
                                     size = androidx.compose.ui.geometry.Size(barWidth, size.height - size.height * (0.3f + i * 0.05f))
                                 )
                             }
                         }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Days", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, style = MaterialTheme.typography.labelSmall, color = Color.Gray)
                }
            }
        }

        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFB300))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("30-Day Summary", fontWeight = FontWeight.Bold, color = Color.Black)
                        Surface(shape = CircleShape, color = Color.Black.copy(alpha = 0.1f)) {
                            Text("↗ +12.3%", modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp), style = MaterialTheme.typography.labelSmall, color = Color.Black)
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Total Savings", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.7f))
                    Text("₹${"%.2f".format(state.totalSavings * 30)}", style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.Bold, color = Color.Black)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth()) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Avg Daily Savings", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.7f))
                            Text("₹${"%.2f".format(state.totalSavings)}", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Trend", style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.7f))
                            Text("Increasing", fontWeight = FontWeight.Bold, color = Color.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SuggestionsScreen(state: DashboardUiState, weatherState: WeatherState) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Smart Suggestions", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
            Text("Real-time energy insights", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        }

        item {
            SuggestionCard(
                title = "Current Status",
                content = "${"%.1f".format(state.totalGeneration)} kWh",
                subContent = "Peak generation • 12:30 PM",
                containerColor = Color(0xFFFFB300),
                icon = Icons.Filled.SolarPower
            )
        }

        item {
            SuggestionCard(
                title = "High Sun: Perfect Time!",
                content = "Solar generation at peak (${"%.1f".format(state.totalGeneration)} kWh). Ideal time to run washing machine, iron, or water heater.",
                containerColor = Color(0xFFFFE082),
                icon = Icons.Filled.Refresh
            )
        }

        item {
            SuggestionCard(
                title = "You're a Prosumer Today!",
                content = "Generating ${"%.1f".format(state.netEnergy.coerceAtLeast(0.0))} kWh excess energy. This surplus is being exported to the grid.",
                containerColor = Color(0xFFFFB300),
                icon = Icons.Filled.TrendingUp
            )
        }

        item {
            Text("Energy Tips", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
        }

        item {
            TipItem(
                title = "Best Time: 11 AM - 3 PM",
                description = "Use heavy appliances during peak sunlight to maximize solar usage and minimize grid dependency.",
                icon = Icons.Filled.Timeline
            )
        }

        item {
            TipItem(
                title = "Reduce Evening Usage",
                description = "Your evening consumption is high. Pre-cool home or heat water during solar hours.",
                icon = Icons.Filled.Bolt
            )
        }
        
        item {
             TipItem(
                title = "Weather Forecast: ${weatherState.condition}",
                description = "Expect ${weatherState.condition.lowercase()} today. Solar efficiency might be ${if (weatherState.sunLevel == SunLevel.HIGH) "excellent" else "reduced"}.",
                icon = Icons.Filled.WaterDrop
            )
        }
    }
}

@Composable
fun SuggestionCard(title: String, content: String, subContent: String? = null, containerColor: Color, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Icon(icon, contentDescription = null, tint = Color.Black, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, style = MaterialTheme.typography.labelMedium, color = Color.Black.copy(alpha = 0.7f))
                Text(content, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.Black)
                subContent?.let {
                    Text(it, style = MaterialTheme.typography.labelSmall, color = Color.Black.copy(alpha = 0.6f))
                }
            }
        }
    }
}

@Composable
fun TipItem(title: String, description: String, icon: ImageVector) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFFDE7))
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier.size(32.dp).background(Color(0xFFFFB300), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = Color.Black, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold, color = Color.Black)
                Text(description, style = MaterialTheme.typography.bodySmall, color = Color.DarkGray)
            }
        }
    }
}

@Composable
fun EnergyHistoryCard(entry: EnergyEntity, onDelete: () -> Unit) {
    val dateStr = SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(entry.date))
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF1A1A1A))
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(dateStr, color = Color.Gray, style = MaterialTheme.typography.labelSmall)
                Text("Solar: ${entry.generation} kWh", color = Color.White, fontWeight = FontWeight.Bold)
                Text("Grid: ${entry.consumption} kWh", color = Color.Gray, style = MaterialTheme.typography.bodySmall)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = Color.DarkGray)
            }
        }
    }
}
