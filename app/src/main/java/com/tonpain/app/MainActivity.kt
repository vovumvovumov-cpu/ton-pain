package com.tonpain.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Page = Color(0xFF080D18)
private val Panel = Color(0xFF111B2D)
private val Blue = Color(0xFF319CFF)
private val Muted = Color(0xFF8D9BB2)
private val White = Color(0xFFF4F7FC)
private val Green = Color(0xFF43D6A0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { TonPainApp() }
    }
}

@Composable
fun TonPainApp() {
    var selectedTab by remember { mutableStateOf(0) }
    var mining by remember { mutableStateOf(false) }
    var selectedServer by remember { mutableStateOf("Europe 01") }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = Page,
            surface = Panel,
            primary = Blue,
            onPrimary = White,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Page,
            bottomBar = {
                NavigationBar(containerColor = Color(0xFF0D1524), contentColor = White) {
                    listOf("Home", "Servers", "Stats", "Profile").forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            icon = {
                                Text(
                                    listOf("⌂", "▦", "▥", "●")[index],
                                    fontSize = 19.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Blue,
                                selectedTextColor = Blue,
                                indicatorColor = Blue.copy(alpha = 0.14f),
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (selectedTab) {
                0 -> HomeScreen(mining, { mining = !mining }, selectedServer, Modifier.padding(padding))
                1 -> ServersScreen(selectedServer, { selectedServer = it }, Modifier.padding(padding))
                2 -> StatsScreen(Modifier.padding(padding))
                else -> ProfileScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
private fun HomeScreen(mining: Boolean, onToggle: () -> Unit, server: String, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxSize().padding(horizontal = 20.dp),
        contentPadding = PaddingValues(top = 22.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Column {
                    Text("TON PAIN", color = White, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 2.sp)
                    Text("Your personal dashboard", color = Muted, fontSize = 12.sp)
                }
                Box(Modifier.size(42.dp).background(Blue.copy(alpha = .16f), CircleShape), contentAlignment = Alignment.Center) {
                    Text("T", color = Blue, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
        item {
            Box(
                Modifier.fillMaxWidth().background(
                    Brush.linearGradient(listOf(Color(0xFF153E70), Color(0xFF172443), Color(0xFF111B2D))),
                    RoundedCornerShape(24.dp)
                ).padding(22.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("TOTAL BALANCE", color = Color(0xFFB7C8E2), fontSize = 11.sp, letterSpacing = 1.5.sp)
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text("125.80", color = White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(8.dp))
                        Text("TON", color = Blue, fontSize = 15.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 7.dp))
                    }
                    Text("≈ sample balance · demo only", color = Color(0xFFB7C8E2), fontSize = 11.sp)
                    Divider(color = White.copy(alpha = .12f), modifier = Modifier.padding(vertical = 5.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column { Text("Today's reward", color = Muted, fontSize = 11.sp); Text("+0.42 TON", color = Green, fontWeight = FontWeight.SemiBold) }
                        Column(horizontalAlignment = Alignment.End) { Text("Mining rate", color = Muted, fontSize = 11.sp); Text("0.018 / h", color = White, fontWeight = FontWeight.SemiBold) }
                    }
                }
            }
        }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(20.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Mining session", fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(7.dp).background(if (mining) Green else Muted, CircleShape))
                        Spacer(Modifier.width(6.dp))
                        Text(if (mining) "ACTIVE (DEMO)" else "STOPPED", color = if (mining) Green else Muted, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Text(if (mining) "Demo session is running" else "Your demo session is paused", color = Muted, fontSize = 12.sp)
                Button(
                    onClick = onToggle,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = if (mining) Color(0xFF26364D) else Blue)
                ) {
                    Text(if (mining) "Stop demo" else "Start demo", fontWeight = FontWeight.Bold)
                }
                Text("This button only changes the prototype screen. No real mining takes place.", color = Muted, fontSize = 10.sp)
            }
        }
        item {
            Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(20.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Connected server", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column { Text(server, color = White, fontWeight = FontWeight.SemiBold); Text("Ping  ·  24 ms", color = Muted, fontSize = 11.sp) }
                    Text("● Online", color = Green, fontSize = 11.sp)
                }
            }
        }
        item { Text("Prototype preview · all figures are fictional sample data", color = Muted, fontSize = 10.sp) }
    }
}

@Composable
private fun ServersScreen(selected: String, onSelect: (String) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Servers", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Text("Choose a demo server", color = Muted, fontSize = 13.sp)
        listOf("Europe 01", "Asia 01", "America 01").forEachIndexed { index, name ->
            Row(
                Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).clickable { onSelect(name) }.padding(18.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(name, fontWeight = FontWeight.SemiBold)
                    Text("Ping · ${listOf(24, 86, 112)[index]} ms", color = Muted, fontSize = 11.sp)
                }
                Text(if (selected == name) "Selected ✓" else "Select", color = if (selected == name) Green else Blue, fontSize = 12.sp)
            }
        }
        Text("Server selection is local demo state only.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun StatsScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Statistics", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        StatCard("Total demo earnings", "12.45 TON", "+2.4% this week")
        StatCard("Average demo rate", "0.018 TON/h", "Sample value")
        StatCard("Session uptime", "08h 24m", "Illustrative only")
        Text("Charts and figures will be connected to real app data in a later version.", color = Muted, fontSize = 11.sp)
    }
}

@Composable
private fun StatCard(title: String, value: String, note: String) {
    Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
        Text(title, color = Muted, fontSize = 12.sp)
        Text(value, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(note, color = Green, fontSize = 11.sp)
    }
}

@Composable
private fun ProfileScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Profile", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Box(Modifier.size(76.dp).background(Blue.copy(alpha = .18f), CircleShape), contentAlignment = Alignment.Center) {
            Text("T", color = Blue, fontSize = 34.sp, fontWeight = FontWeight.Bold)
        }
        Text("Guest user", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        Text("Wallet not connected", color = Muted, fontSize = 12.sp)
        Column(Modifier.fillMaxWidth().background(Panel, RoundedCornerShape(18.dp)).padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("App version                         1.0.0", color = White, fontSize = 13.sp)
            Divider(color = White.copy(alpha = .08f))
            Text("Network                              Demo mode", color = White, fontSize = 13.sp)
        }
        Text("No wallet connection or transactions are enabled in this prototype.", color = Muted, fontSize = 11.sp)
    }
}
