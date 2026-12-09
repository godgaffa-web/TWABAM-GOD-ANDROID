
package org.twabamgod.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF100E0A)
private val Panel = Color(0xFF211B10)
private val Gold = Color(0xFFFFC928)
private val Cream = Color(0xFFF5EBD8)
private val Muted = Color(0xFFB8AA8F)
private val Green = Color(0xFF6CCB91)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TwabamApp()
        }
    }
}

@Composable
fun TwabamApp() {
    var page by remember { mutableStateOf("Home") }
    var running by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            background = Ink,
            surface = Panel,
            onPrimary = Ink,
            onBackground = Cream,
            onSurface = Cream
        )
    ) {
        Scaffold(
            containerColor = Ink,
            bottomBar = {
                NavigationBar(
                    containerColor = Panel
                ) {
                    val items = listOf(
                        Triple("Home", Icons.Default.Home, "Home"),
                        Triple("Markets", Icons.Default.ShowChart, "Markets"),
                        Triple("Signals", Icons.Default.Bolt, "Signals"),
                        Triple("Profile", Icons.Default.Person, "Profile")
                    )

                    items.forEach { (name, icon, key) ->
                        NavigationBarItem(
                            selected = page == key,
                            onClick = { page = key },
                            icon = {
                                Icon(icon, contentDescription = name)
                            },
                            label = { Text(name) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Gold,
                                selectedTextColor = Gold,
                                indicatorColor = Ink,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->

            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "TWABAM GOD",
                            color = Gold,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            "FOREX TRADING INTELLIGENCE",
                            color = Muted,
                            fontSize = 10.sp
                        )
                    }

                    Text(
                        "● DEMO",
                        color = Green,
                        fontWeight = FontWeight.Bold
                    )
                }

                if (page == "Home") {

                    BrandPanel()

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Metric(
                            "USD SENTIMENT",
                            "UNASSESSED",
                            Modifier.weight(1f)
                        )
                        Metric(
                            "EA STATUS",
                            if (running) "RUNNING" else "STOPPED",
                            Modifier.weight(1f)
                        )
                    }

                    Section("ROBOT CONTROL") {

                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            ActionButton(
                                "START",
                                Icons.Default.PlayArrow,
                                Modifier.weight(1f)
                            ) {
                                running = !running
                            }

                            ActionButton(
                                "SYMBOLS",
                                Icons.Default.Visibility,
                                Modifier.weight(1f)
                            ) {
                                page = "Markets"
                            }

                            ActionButton(
                                "SIGNALS",
                                Icons.Default.ShowChart,
                                Modifier.weight(1f)
                            ) {
                                page = "Signals"
                            }
                        }

                        Text(
                            if (running)
                                "Demo interface active"
                            else
                                "Stopped • all pairs",
                            color = Muted,
                            fontSize = 12.sp
                        )

                        Text(
                            "Automated trading is not connected.",
                            color = Gold,
                            fontSize = 10.sp
                        )
                    }

                    Text(
                        "SELECT EA TO START",
                        color = Cream,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    FeatureCard(
                        "AI Chart Scanner",
                        "Analyse chart screenshots",
                        Icons.Default.Psychology
                    ) {
                        page = "Chart Scanner"
                    }

                    FeatureCard(
                        "AI-Algo Bot",
                        "Explore trading strategies",
                        Icons.Default.Bolt
                    ) {
                        page = "AI-Algo Bot"
                    }

                    FeatureCard(
                        "Pair Analysis",
                        "Explore Forex market conditions",
                        Icons.Default.TrendingUp
                    ) {
                        page = "Pair Analysis"
                    }

                    FeatureCard(
                        "Learn Forex",
                        "Trading education and risk management",
                        Icons.Default.School
                    ) {
                        page = "Learn Forex"
                    }

                } else {

                    Text(
                        page.uppercase(),
                        color = Gold,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black
                    )

                    Section("TWABAM GOD WORKSPACE") {
                        Text(
                            "$page is ready for development.",
                            color = Cream
                        )
                        Text(
                            "Connect verified data and services before using this feature.",
                            color = Muted,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BrandPanel() {
    Column(
        Modifier
            .fillMaxWidth()
            .height(210.dp)
            .background(
                Panel,
                RoundedCornerShape(20.dp)
            )
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            Modifier
                .size(75.dp)
                .background(Gold, RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.AutoAwesome,
                contentDescription = "TWABAM GOD logo",
                tint = Ink,
                modifier = Modifier.size(42.dp)
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            "TWABAM GOD",
            color = Gold,
            fontSize = 26.sp,
            fontWeight = FontWeight.Black
        )

        Text(
            "POWERED BY INTELLIGENCE",
            color = Muted,
            fontSize = 10.sp
        )
    }
}

@Composable
fun Metric(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier,
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Column(Modifier.padding(13.dp)) {
            Text(
                title,
                color = Muted,
                fontSize = 9.sp
            )
            Text(
                value,
                color = Gold,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun Section(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            Modifier.padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                title,
                color = Gold,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp
            )
            content()
        }
    }
}

@Composable
fun ActionButton(
    label: String,
    icon: ImageVector,
    modifier: Modifier,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        contentPadding = PaddingValues(5.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Gold,
            contentColor = Ink
        )
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, contentDescription = label)
            Text(label, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun FeatureCard(
    title: String,
    description: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Card(
        Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = title,
                tint = Gold,
                modifier = Modifier.size(35.dp)
            )

            Spacer(Modifier.width(14.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    title,
                    color = Cream,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    description,
                    color = Muted,
                    fontSize = 11.sp
                )
            }

            Icon(
                Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Gold
            )
        }
    }
}
