package se.mkk.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.Business
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF07152E)
private val Blue = Color(0xFF1769E0)
private val Panel = Color(0xFF102342)
private val Muted = Color(0xFFB8C7DC)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MittMkkApp() }
    }
}

private data class Tab(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
private fun MittMkkApp() {
    val tabs = listOf(
        Tab("Hem", Icons.Default.Home),
        Tab("MKP", Icons.Default.AccountBalanceWallet),
        Tab("Kort", Icons.Default.CreditCard),
        Tab("Butik", Icons.Default.Store),
        Tab("Tjänster", Icons.Default.Business)
    )
    var selected by remember { mutableStateOf("Hem") }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF80B7FF),
        background = Navy,
        surface = Panel,
        onBackground = Color.White,
        onSurface = Color.White
    )) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = selected == tab.title,
                            onClick = { selected = tab.title },
                            icon = { Icon(tab.icon, contentDescription = tab.title) },
                            label = { Text(tab.title) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 18.dp),
                contentPadding = PaddingValues(top = 22.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text("MITT MKK", color = Color(0xFF80B7FF), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(selected, color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
                when (selected) {
                    "Hem" -> {
                        item {
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(containerColor = Blue)
                            ) {
                                Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(9.dp)) {
                                    Text("MARSVINSPAY · MKP", color = Color.White, fontWeight = FontWeight.Bold)
                                    Text("Tillgängligt saldo", color = Color.White.copy(alpha = .8f))
                                    Text("— MKP", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Bold)
                                    Text("Inget konto är anslutet.", color = Color.White.copy(alpha = .9f))
                                }
                            }
                        }
                        item { FeatureCard("MKK Alert", "Aviseringar och viktiga meddelanden.") }
                        item { FeatureCard("MKK Store", "Butik, produkter och beställningar.") }
                        item { FeatureCard("Företag", "Företagsöversikt och terminalhantering.") }
                    }
                    "MKP" -> {
                        item { FeatureCard("Marsvinspay", "Saldo och transaktioner visas först när en säker MKP-tjänst är ansluten.") }
                        item { FeatureCard("Transaktioner", "Ingen transaktionshistorik är tillgänglig.") }
                    }
                    "Kort" -> {
                        item { FeatureCard("Mitt MKK-kort", "Kortöversikt och kortinställningar.") }
                        item { FeatureCard("Kontaktlös betalning", "NFC-betalning är avstängd tills en godkänd betalningsleverantör och säker kortlösning finns.") }
                    }
                    "Butik" -> {
                        item { FeatureCard("MKK Store", "Produktkatalog och beställningar.") }
                        item { FeatureCard("Mina beställningar", "Dina beställningar visas här när butikstjänsten är ansluten.") }
                    }
                    "Tjänster" -> {
                        item { FeatureCard("Försäkringskassan", "VAB och sjukanmälan. Kräver säker officiell inloggning och godkänd integration.") }
                        item { FeatureCard("Skatteverket", "Skatteärenden och företagsinformation. Kräver säker officiell inloggning och godkänd integration.") }
                        item { FeatureCard("MKK Företag", "Företagsprofil, personal och terminalöversikt.") }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(Modifier.padding(19.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
            Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = Muted, fontSize = 14.sp)
        }
    }
}
