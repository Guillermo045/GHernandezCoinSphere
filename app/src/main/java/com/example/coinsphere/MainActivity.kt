// MainActivity.kt
package com.example.coinsphere

// 1. Imports
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card // Material 3
import androidx.compose.material3.CardDefaults // Material 3
import androidx.compose.material3.MaterialTheme // Material 3
import androidx.compose.material3.Surface // Material 3
import androidx.compose.material3.Text // Material 3
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter // Importación corregida para Coil
import com.example.coinsphere.ui.theme.CoinSphereTheme

// 2. Constantes y Definiciones a nivel de archivo
// Estos colores personalizados se pueden usar directamente o mapear
// a los colores del esquema de MaterialTheme en tu Theme.kt
val BackgroundCustom = Color(0xFF0B1020) // Renombrado para evitar confusión con MaterialTheme.colorScheme.background
val SurfaceColorCustom = Color(0xFF151B2E) // Renombrado
val TextMainCustom = Color(0xFFE8ECF8) // Renombrado
val TextDimCustom = Color(0xFF9AA3B2) // Renombrado

// 3. Modelos de Datos
data class CryptoCurrency(
    val id: Int,
    val name: String,
    val symbol: String,
    val price: String,
    val imageUrl: String
)

// 4. Activity Principal
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoinSphereTheme { // Asegúrate que CoinSphereTheme está configurado para Material 3
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background // Usar color de fondo del tema M3
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

// 5. Composables de Pantalla Principal
@Composable
fun HomeScreen() {
    val marketCap = "$2.18T"
    val fearGreed = "Neutral (54)"
    val altcoinSeason = "No"

    val cryptoList = listOf(
        CryptoCurrency(1, "Bitcoin", "BTC", "$109,797.37", "https://cdn-icons-png.flaticon.com/512/825/825462.png"),
        CryptoCurrency(2, "Ethereum", "ETH", "$4,321.21", "https://cdn-icons-png.flaticon.com/512/825/825463.png"),
        CryptoCurrency(3, "Tether", "USDT", "$1.0000", "https://cryptologos.cc/logos/tether-usdt-logo.png"),
        CryptoCurrency(4, "XRP", "XRP", "$2.8100", "https://cryptologos.cc/logos/xrp-xrp-logo.png"),
        CryptoCurrency(5, "BNB", "BNB", "$845.0000", "https://cryptologos.cc/logos/bnb-bnb-logo.png"),
        CryptoCurrency(6, "Solana", "SOL", "$201.8500", "https://cryptologos.cc/logos/solana-sol-logo.png"),
        CryptoCurrency(7, "USDC", "USDC", "$0.9998", "https://cryptologos.cc/logos/usd-coin-usdc-logo.png"),
        CryptoCurrency(8, "Dogecoin", "DOGE", "$0.1320", "https://cryptologos.cc/logos/dogecoin-doge-logo.png"),
        CryptoCurrency(9, "TRON", "TRX", "$0.3630", "https://cryptologos.cc/logos/tron-trx-logo.png"),
        CryptoCurrency(10, "Cardano", "ADA", "$1.2400", "https://cryptologos.cc/logos/cardano-ada-logo.png")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        AppTitle()
        InfoCardsRow(marketCap, fearGreed, altcoinSeason)
        CryptoListHeader()
        CryptoList(cryptoList)
    }
}

// 6. Composables Reutilizables o Componentes de UI
@Composable
fun AppTitle() {
    Text(
        text = "Coin Sphere",
        color = MaterialTheme.colorScheme.onBackground, // Usar color del tema M3
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        textAlign = TextAlign.Center
    )
}

@Composable
fun InfoCardsRow(marketCap: String, fearGreed: String, altcoinSeason: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        InfoCard(
            title = "Global Market Cap",
            value = marketCap,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        InfoCard(
            title = "Fear & Greed",
            value = fearGreed,
            modifier = Modifier.weight(1f)
        )
        Spacer(modifier = Modifier.width(8.dp))
        InfoCard(
            title = "Altcoin Season",
            value = altcoinSeason,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
fun InfoCard(title: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.height(100.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = SurfaceColorCustom // O usa MaterialTheme.colorScheme.surfaceVariant u otro color del tema
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                color = TextDimCustom, // O usa MaterialTheme.colorScheme.onSurfaceVariant
                fontSize = 12.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                color = TextMainCustom, // O usa MaterialTheme.colorScheme.onSurface
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun CryptoListHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Name",
            color = MaterialTheme.colorScheme.onSurfaceVariant, // Usar color del tema M3
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Price",
            color = MaterialTheme.colorScheme.onSurfaceVariant, // Usar color del tema M3
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun CryptoList(cryptoList: List<CryptoCurrency>) {
    LazyColumn {
        items(cryptoList) { crypto ->
            CryptoItem(crypto = crypto)
        }
    }
}

@Composable
fun CryptoItem(crypto: CryptoCurrency) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${crypto.id}",
                color = MaterialTheme.colorScheme.onSurfaceVariant, // Usar color del tema M3
                modifier = Modifier.width(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Image(
                painter = rememberAsyncImagePainter( // Línea 222 corregida
                    model = crypto.imageUrl,
                ),
                contentDescription = "${crypto.name} logo",
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = crypto.name,
                    color = MaterialTheme.colorScheme.onSurface, // Usar color del tema M3
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = crypto.symbol,
                    color = MaterialTheme.colorScheme.onSurfaceVariant, // Usar color del tema M3
                    fontSize = 12.sp
                )
            }
        }
        Text(
            text = crypto.price,
            color = MaterialTheme.colorScheme.onSurface, // Usar color del tema M3
            fontWeight = FontWeight.Bold
        )
    }
}