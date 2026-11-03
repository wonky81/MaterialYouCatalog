package wonky.product.materialyoucatalog.ui.screen.showcases.space

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import wonky.product.materialyoucatalog.R

private data class CelestialBody(
    val name: String,
    val kind: String,
    val distance: String,
    val description: String,
    val accent: Color
)

private val celestialBodies = listOf(
    CelestialBody("The Moon", "Natural satellite", "384,400 km", "Our closest neighbor. Explore its ancient craters and the quiet Sea of Tranquility.", Color(0xFFC7C9E8)),
    CelestialBody("Mars", "Terrestrial planet", "225 million km", "A rust-colored world with the tallest volcano in the solar system.", Color(0xFFFF9B73)),
    CelestialBody("Saturn", "Gas giant", "1.4 billion km", "A giant world surrounded by rings of ice, dust, and rocky fragments.", Color(0xFFE9CB86)),
    CelestialBody("Europa", "Icy moon", "628 million km", "A bright moon with a frozen crust and a hidden ocean beneath its surface.", Color(0xFF92D8D1))
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SpaceExplorerScreen() {
    var selectedBody by remember { mutableStateOf<CelestialBody?>(null) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surface).verticalScroll(rememberScrollState())
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(360.dp)) {
            Image(
                painter = painterResource(R.drawable.universe),
                contentDescription = "Stars and distant galaxies",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(Color(0x22071325), Color(0xEE071325)))))
            Column(Modifier.align(Alignment.BottomStart).padding(horizontal = 22.dp, vertical = 24.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Explore, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    Text("  FIELD NOTES · 01", style = MaterialTheme.typography.labelMedium, color = Color.White)
                }
                Text("Beyond the\nknown sky", style = MaterialTheme.typography.displaySmall, color = Color.White, fontWeight = FontWeight.Bold)
                Text("A little closer to the cosmos", style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = .86f))
            }
            Surface(
                modifier = Modifier.align(Alignment.TopEnd).padding(18.dp),
                color = Color.White.copy(alpha = .15f),
                shape = CircleShape
            ) {
                Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                    Text("  4.8", style = MaterialTheme.typography.labelLarge, color = Color.White)
                }
            }
        }

        Column(Modifier.padding(top = 22.dp, bottom = 28.dp)) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                Column {
                    Text("Choose your horizon", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                    Text("Four worlds, countless questions", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Icon(Icons.Default.ArrowForward, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            }
            Row(
                modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                celestialBodies.forEach { body ->
                    CelestialCard(body = body, onClick = { selectedBody = body })
                }
            }
            Card(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)
            ) {
                Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("✦", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.tertiary)
                    Column(Modifier.padding(start = 14.dp)) {
                        Text("Tonight's sky", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("Look up after sunset and find the Moon in the southwest.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onTertiaryContainer)
                    }
                }
            }
        }
    }

    selectedBody?.let { body ->
        ModalBottomSheet(onDismissRequest = { selectedBody = null }) {
            Column(Modifier.fillMaxWidth().padding(horizontal = 24.dp).padding(bottom = 28.dp)) {
                Surface(shape = CircleShape, color = body.accent.copy(alpha = .25f)) {
                    Box(Modifier.size(68.dp), contentAlignment = Alignment.Center) {
                        Text("✦", style = MaterialTheme.typography.headlineLarge, color = body.accent)
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(body.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                Text(body.kind, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(12.dp))
                Text(body.description, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(14.dp))
                Text("DISTANCE FROM EARTH", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(body.distance, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

@Composable
private fun CelestialCard(body: CelestialBody, onClick: () -> Unit) {
    Card(
        modifier = Modifier.width(210.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh)
    ) {
        Column(Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier.size(76.dp).clip(CircleShape).background(Brush.radialGradient(listOf(body.accent, body.accent.copy(alpha = .2f), Color.Transparent))),
                contentAlignment = Alignment.Center
            ) {
                Surface(modifier = Modifier.size(40.dp), shape = CircleShape, color = body.accent) {}
            }
            Text(body.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 14.dp))
            Text(body.kind, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(body.distance, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(top = 10.dp))
        }
    }
}
