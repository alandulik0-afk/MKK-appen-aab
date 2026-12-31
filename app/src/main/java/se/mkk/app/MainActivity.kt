package se.mkk.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Store
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF07152E)
private val Blue = Color(0xFF1769E0)
private val SurfaceDark = Color(0xFF102342)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MittMkkApp() }
    }
}

@Composable
private fun MittMkkApp() {
    var selected by remember { mutableStateOf("Hem") }
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Color(0xFF69A7FF),
            background = Navy,
            surface = SurfaceDark,
            onBackground = Color.White,
            onSurface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(containerColor = SurfaceDark) {
                    val tabs = listOf(
                        Triple("Hem", Icons.Default.Home, "Hem"),
                        Triple("MKP", Icons.Default.AccountBalanceWallet, "MKP"),
                        Triple("Kort", Icons.Default.CreditCard, "Kort"),
                        Triple("Butik", Icons.Default.Store, "Butik")
                    )
                    tabs.forEach { (label, icon, route) ->
                        NavigationBarItem(
                            selected = selected == route,
                            onClick = { selected = route },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("MITT MKK", color = Color(0xFF80B7FF), fontSize = 13.sp, fontWeight = FontWeight.Bold)
                    Text(selected, color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                }
                when (selected) {
                    "Hem" -> {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = Blue),
                                shape = RoundedCornerShape(24.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(Modifier.padding(22.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                    Text("Marsvinspay · MKP", color = Color.White)
                                    Text("Ditt saldo", color = Color.White.copy(alpha = .8f))
                                    Text("— MKP", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
                                    Text("Saldo visas när ett riktigt konto är anslutet.", color = Color.White.copy(alpha = .9f))
                                }
                            }
                        }
                        item { FeatureCard("Marsvinspay", "Kort och betalningsfunktioner") }
                        item { FeatureCard("MKK Alert", "Viktiga meddelanden och aviseringar") }
                        item { FeatureCard("MKK Store", "Tjänster och produkter") }
                    }
                    "MKP" -> item { FeatureCard("MKP – Marsvinspay", "Saldo och transaktioner visas när en säker kontotjänst är ansluten.") }
                    "Kort" -> item { FeatureCard("Mitt MKK-kort", "Kortgränssnittet byggs här. Riktiga NFC-betalningar kräver en godkänd betalningsleverantör.") }
                    "Butik" -> item { FeatureCard("MKK Store", "Butikens sortiment och beställningar kommer här.") }
                }
            }
        }
    }
}

@Composable
private fun FeatureCard(title: String, description: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = SurfaceDark),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(title, color = Color.White, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text(description, color = Color(0xFFB8C7DC), fontSize = 14.sp)
        }
    }
}
