package org.twabamgod.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Ink = Color(0xFF100E0A)
private val Panel = Color(0xFF211B10)
private val Gold = Color(0xFFFFC928)
private val GoldSoft = Color(0xFFD6AD55)
private val Cream = Color(0xFFF5EBD8)
private val Muted = Color(0xFFB8AA8F)
private val Green = Color(0xFF6CCB91)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TwabamApp() }
    }
}

@Composable
fun TwabamApp() {
    var signedIn by remember { mutableStateOf(false) }
    var page by remember { mutableStateOf("Home") }
    var accountMode by remember { mutableStateOf("DEMO") }
    var chooseAccount by remember { mutableStateOf(true) }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Gold,
            secondary = GoldSoft,
            background = Ink,
            surface = Panel,
            onPrimary = Ink,
            onBackground = Cream,
            onSurface = Cream
        )
    ) {
        Surface(Modifier.fillMaxSize(), color = Ink) {
            when {
                !signedIn -> LoginScreen {
                    signedIn = true
                    chooseAccount = true
                }
                chooseAccount -> AccountSelectionScreen { selected ->
                    accountMode = selected
                    chooseAccount = false
                    page = "Home"
                }
                else -> AppShell(
                    page = page,
                    onPage = { page = it },
                    onSignOut = {
                        signedIn = false
                        chooseAccount = true
                    },
                    accountMode = accountMode,
                    onChangeAccount = { chooseAccount = true }
                )
            }
        }
    }
}

@Composable
fun BrandHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(82.dp).background(Gold, RoundedCornerShape(22.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Default.AutoAwesome, "TWABAM FOREX", tint = Ink, modifier = Modifier.size(44.dp))
        }
        Spacer(Modifier.height(12.dp))
        Text("TWABAM GOD", color = Gold, fontSize = 29.sp, fontWeight = FontWeight.Black)
        Text("FOREX • TRADING INTELLIGENCE", color = Muted, fontSize = 10.sp, letterSpacing = 2.sp)
    }
}

@Composable
fun LoginScreen(onContinue: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var notice by remember { mutableStateOf("") }

    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BrandHeader()
        Spacer(Modifier.height(28.dp))
        Text("WELCOME TRADER", color = Cream, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text("Your trading workspace starts here", color = Muted, fontSize = 12.sp)
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = email, onValueChange = { email = it },
            label = { Text("Email address") }, singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            modifier = Modifier.fillMaxWidth(), colors = fieldColors()
        )
        Spacer(Modifier.height(10.dp))
        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("Password") }, singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(), colors = fieldColors()
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                notice = if (email.contains("@") && password.length >= 6)
                    "Demo only: secure account sign-in has not been connected."
                else "Enter a valid email and a password of at least 6 characters."
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
        ) { Text("SIGN IN", fontWeight = FontWeight.Bold) }
        TextButton(onClick = onContinue) { Text("CONTINUE TO DEMO", color = Gold) }
        if (notice.isNotBlank()) Text(notice, color = GoldSoft, fontSize = 11.sp)
        Text("Prototype only. Never enter broker credentials here.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun AccountSelectionScreen(onSelect: (String) -> Unit) {
    Column(
        Modifier.fillMaxSize().background(Ink).verticalScroll(rememberScrollState()).padding(22.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BrandHeader()
        Spacer(Modifier.height(22.dp))
        Text("CHOOSE YOUR TRADING ENVIRONMENT", color = Muted, fontSize = 10.sp, letterSpacing = 1.5.sp)
        Spacer(Modifier.height(18.dp))
        Card(
            Modifier.fillMaxWidth().clickable { onSelect("DEMO") },
            colors = CardDefaults.cardColors(containerColor = Color(0xFF173326)),
            shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, Green)
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Icon(Icons.Default.School, null, tint = Green, modifier = Modifier.size(32.dp))
                Text("DEMO ACCOUNT", color = Green, fontSize = 19.sp, fontWeight = FontWeight.Black)
                Text("Practice with virtual funds and test strategies without placing real-money orders.", color = Cream, fontSize = 12.sp)
                Button(
                    onClick = { onSelect("DEMO") }, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Green, contentColor = Ink)
                ) { Text("ENTER DEMO", fontWeight = FontWeight.Bold) }
            }
        }
        Spacer(Modifier.height(14.dp))
        Card(
            Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF33270F)),
            shape = RoundedCornerShape(18.dp), border = BorderStroke(1.dp, Gold)
        ) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                Icon(Icons.Default.AccountBalance, null, tint = Gold, modifier = Modifier.size(32.dp))
                Text("LIVE ACCOUNT", color = Gold, fontSize = 19.sp, fontWeight = FontWeight.Black)
                Text("Live workspace is a placeholder. Broker connection, verification and risk controls are not implemented.", color = Cream, fontSize = 12.sp)
                Button(
                    onClick = { onSelect("LIVE") }, modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
                ) { Text("OPEN LIVE WORKSPACE", fontWeight = FontWeight.Bold) }
            }
        }
        Spacer(Modifier.height(18.dp))
        Text("You can switch environments later from Profile. This prototype does not execute trades.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun AppShell(
    page: String,
    onPage: (String) -> Unit,
    onSignOut: () -> Unit,
    accountMode: String,
    onChangeAccount: () -> Unit
) {
    Scaffold(
        containerColor = Ink,
        bottomBar = {
            NavigationBar(containerColor = Gold, contentColor = Ink) {
                val nav = listOf(
                    Triple("Home", Icons.Default.Home, "Home"),
                    Triple("MetaTrader", Icons.Default.Storage, "MetaTrader"),
                    Triple("Profile", Icons.Default.Person, "Profile"),
                    Triple("Help", Icons.Default.Help, "Help")
                )
                nav.forEach { (label, icon, key) ->
                    NavigationBarItem(
                        selected = page == key, onClick = { onPage(key) },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Ink, selectedTextColor = Ink,
                            indicatorColor = Color.White.copy(alpha = 0.35f),
                            unselectedIconColor = Ink.copy(alpha = 0.65f),
                            unselectedTextColor = Ink.copy(alpha = 0.75f)
                        )
                    )
                }
            }
        }
    ) { padding ->
        when (page) {
            "MetaTrader" -> MetaTraderScreen(Modifier.padding(padding))
            "Profile" -> ProfileScreen(Modifier.padding(padding), onSignOut, accountMode, onChangeAccount)
            "Help" -> HelpScreen(Modifier.padding(padding))
            "Signals", "Chart Scanner", "AI-Algo Bot", "Pair Analysis", "Learn Forex" ->
                FeatureDetailScreen(Modifier.padding(padding), page)
            else -> HomeScreen(Modifier.padding(padding), onPage, accountMode)
        }
    }
}

@Composable
fun HomeScreen(modifier: Modifier = Modifier, onPage: (String) -> Unit, accountMode: String) {
    Column(
        modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("TWABAM GOD", color = Gold, fontSize = 23.sp, fontWeight = FontWeight.Black)
                Text("Your AI trading control centre", color = Muted, fontSize = 11.sp)
            }
            AssistChip(onClick = {}, label = { Text(accountMode, color = if (accountMode == "DEMO") Green else Gold) })
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Metric("USD SENTIMENT", "UNASSESSED", Modifier.weight(1f))
            Metric("EA STATUS", "STOPPED", Modifier.weight(1f))
        }
        Section("ROBOT CONTROL") {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GoldButton("START", Icons.Default.PlayArrow, Modifier.weight(1f)) { }
                GoldButton("SYMBOLS", Icons.Default.Visibility, Modifier.weight(1f)) { onPage("Pair Analysis") }
                GoldButton("SIGNALS", Icons.Default.ShowChart, Modifier.weight(1f)) { onPage("Signals") }
            }
            Text("Stopped • all pairs • $accountMode mode", color = Muted, fontSize = 11.sp)
            Text("Robot execution is not connected in this prototype.", color = GoldSoft, fontSize = 10.sp)
        }
        Text("SELECT EA TO START", color = Cream, fontWeight = FontWeight.Bold, fontSize = 17.sp)
        FeatureCard("AI Chart Scanner", "Scan a chart screenshot and request trend analysis", Icons.Default.Psychology, "Image analysis not connected yet") { onPage("Chart Scanner") }
        FeatureCard("AI-Algo Bot", "Choose a market and strategy for demo testing", Icons.Default.Bolt, "Automated trading is disabled") { onPage("AI-Algo Bot") }
        FeatureCard("Pair Analysis", "Review market structure and technical conditions", Icons.Default.TrendingUp, "Live price feed is not connected") { onPage("Pair Analysis") }
        FeatureCard("Learn Forex", "Learn trading concepts and risk management", Icons.Default.School, "Learning module planned") { onPage("Learn Forex") }
        Section("LIVE CHART AI • PREMIUM CONCEPT") {
            Text("Pick a pair, view its chart and request an AI trade-plan explanation.", color = Muted, fontSize = 12.sp)
        }
        Text("Prototype only: connect verified data sources before relying on analysis or signals.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun FeatureDetailScreen(modifier: Modifier = Modifier, feature: String) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        BrandHeader()
        ScreenTitle(feature.uppercase(), "TWABAM GOD feature workspace")
        Section("FEATURE STATUS") {
            Text("$feature is currently a user-interface prototype.", color = Cream)
            Text("Its AI service, live market feed, broker integration or trading engine still needs to be developed and connected.", color = Muted)
        }
        Section("SAFE TESTING") {
            Text("Use demo environments while testing. Do not rely on unconnected screens for trading decisions.", color = Cream)
        }
    }
}

@Composable
fun MetaTraderScreen(modifier: Modifier = Modifier) {
    var method by remember { mutableStateOf("Web Terminal") }
    var platform by remember { mutableStateOf("MT5") }
    var server by remember { mutableStateOf("") }
    var login by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("Not connected") }

    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(13.dp)) {
        ScreenTitle("METATRADER CONNECTION", "Broker connection workspace")
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.CandlestickChart, null, tint = Gold, modifier = Modifier.size(54.dp))
                Text("Connect your MetaTrader account", color = Gold, fontWeight = FontWeight.Bold)
            }
        }
        Text("CONNECTION METHOD", color = GoldSoft, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MethodCard("Web Terminal", "Broker web terminal", method == "Web Terminal", Modifier.weight(1f)) { method = "Web Terminal" }
            MethodCard("API Connection", "MT4 / MT5 bridge", method == "API Connection", Modifier.weight(1f)) { method = "API Connection" }
        }
        Text(if (method == "Web Terminal") "Web terminal integration is planned; broker support must be verified." else "A secure broker bridge is required. Do not send credentials to an unknown service.", color = Muted, fontSize = 11.sp)
        Text("SELECT PLATFORM", color = GoldSoft, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("MT4", "MT5").forEach { p ->
                FilterChip(selected = platform == p, onClick = { platform = p }, label = { Text(p) })
            }
        }
        InputField("SERVER NAME", server, { server = it }, "Example: Broker-Live")
        InputField("LOGIN ID", login, { login = it }, "Trading account number")
        OutlinedTextField(
            value = password, onValueChange = { password = it },
            label = { Text("PASSWORD (do not save in prototype)") },
            singleLine = true, visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(), colors = fieldColors()
        )
        Button(
            onClick = { status = "Connection test is not available until a secure $platform bridge is implemented." },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
        ) { Icon(Icons.Default.Link, null); Spacer(Modifier.width(8.dp)); Text("TEST CONNECTION") }
        OutlinedButton(
            onClick = { status = "No credentials saved. Secure connection is not implemented." },
            modifier = Modifier.fillMaxWidth()
        ) { Text("SAVE CONNECTION DETAILS", color = Gold) }
        Text(status, color = GoldSoft, fontSize = 11.sp)
        Text("Security: this prototype does not transmit or store your login or password. Never share your trading password in chat or screenshots.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier, onSignOut: () -> Unit, accountMode: String, onChangeAccount: () -> Unit) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        BrandHeader()
        ScreenTitle("PROFILE", "Your TWABAM GOD account")
        Section("ACCOUNT DETAILS") {
            Text("Email login • backend not connected", color = Cream)
            Text("Selected environment: $accountMode", color = Gold)
            Text("Licence: Not activated", color = Muted)
        }
        Section("LICENCE PLAN") {
            Text("Free Lifetime", color = Green)
            Text("Premium Lifetime", color = Gold)
            Text("Licence issuing and verification are planned.", color = Muted, fontSize = 11.sp)
        }
        OutlinedButton(onClick = onChangeAccount, modifier = Modifier.fillMaxWidth()) { Text("SWITCH DEMO / LIVE", color = Gold) }
        OutlinedButton(onClick = onSignOut, modifier = Modifier.fillMaxWidth()) { Text("SIGN OUT", color = Gold) }
    }
}

@Composable
fun HelpScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        BrandHeader()
        ScreenTitle("HELP & SUPPORT", "TWABAM GOD getting started")
        Section("APP STATUS") {
            Text("Version 0.3.0 • Android prototype", color = Cream)
            Text("News AI, screenshot scanning, live prices, broker connectivity, licence services and MT5 execution are not connected yet.", color = Muted)
        }
        Section("SAFE USE") {
            Text("Use demo trading while testing. AI outputs can be wrong. Always check market data, spreads, event risk and position size.", color = Cream)
        }
    }
}

@Composable
fun Metric(title: String, value: String, modifier: Modifier = Modifier) {
    Card(modifier, colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(14.dp)) {
        Column(Modifier.padding(13.dp)) {
            Text(title, color = Muted, fontSize = 9.sp, fontWeight = FontWeight.Bold)
            Text(value, color = Gold, fontSize = 17.sp, fontWeight = FontWeight.Black)
        }
    }
}

@Composable
fun Section(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(15.dp)) {
        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text(title, color = Gold, fontWeight = FontWeight.Bold, fontSize = 11.sp, letterSpacing = 1.sp)
            content()
        }
    }
}

@Composable
fun FeatureCard(title: String, subtitle: String, icon: ImageVector, detail: String, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick), colors = CardDefaults.cardColors(containerColor = Panel), shape = RoundedCornerShape(16.dp)) {
        Row(Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(54.dp).background(Color(0xFF102D35), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                Icon(icon, null, tint = Gold, modifier = Modifier.size(28.dp))
            }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(title, color = Cream, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Text(subtitle, color = Muted, fontSize = 11.sp)
                Text(detail, color = GoldSoft, fontSize = 10.sp)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Gold)
        }
    }
}

@Composable
fun MethodCard(title: String, subtitle: String, selected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Card(
        modifier.clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = if (selected) Color(0xFF10313C) else Panel),
        shape = RoundedCornerShape(13.dp),
        border = if (selected) BorderStroke(1.dp, Gold) else null
    ) {
        Column(Modifier.padding(12.dp)) {
            Text(title, color = if (selected) Gold else Cream, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun InputField(label: String, value: String, onValue: (String) -> Unit, hint: String) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Text(label, color = GoldSoft, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        OutlinedTextField(value, onValue, placeholder = { Text(hint) }, singleLine = true, modifier = Modifier.fillMaxWidth(), colors = fieldColors())
    }
}

@Composable
fun GoldButton(label: String, icon: ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick, modifier = modifier,
        contentPadding = PaddingValues(horizontal = 5.dp, vertical = 9.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Gold, contentColor = Ink)
    ) {
        Icon(icon, null, modifier = Modifier.size(16.dp))
        Spacer(Modifier.width(4.dp))
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ScreenTitle(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, color = Gold, fontSize = 22.sp, fontWeight = FontWeight.Black)
        Text(subtitle, color = Muted, fontSize = 12.sp)
    }
}

@Composable
fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = Gold, unfocusedBorderColor = GoldSoft,
    focusedLabelColor = Gold, unfocusedLabelColor = Muted,
    cursorColor = Gold, focusedTextColor = Cream, unfocusedTextColor = Cream
)
