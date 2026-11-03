package wonky.product.materialyoucatalog.ui.screen.showcases.travel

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
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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

private enum class DestinationType(val label: String) {
    Beach("Beach"),
    Mountain("Mountain")
}

private data class Destination(
    val id: String,
    val name: String,
    val region: String,
    val description: String,
    val type: DestinationType,
    val rating: String,
    val duration: String,
    val price: String,
    val imageRes: Int
)

private val destinations = listOf(
    Destination(
        id = "amalfi",
        name = "Amalfi Coast",
        region = "Campania, Italy",
        description = "Cliffside villages, quiet coves, and long afternoons by the sea.",
        type = DestinationType.Beach,
        rating = "4.9",
        duration = "5 days",
        price = "From $840",
        imageRes = R.drawable.sea
    ),
    Destination(
        id = "nusa-penida",
        name = "Nusa Penida",
        region = "Bali, Indonesia",
        description = "A slower island escape with turquoise water and dramatic coastlines.",
        type = DestinationType.Beach,
        rating = "4.8",
        duration = "4 days",
        price = "From $620",
        imageRes = R.drawable.sea
    ),
    Destination(
        id = "lake-bled",
        name = "Lake Bled",
        region = "Upper Carniola, Slovenia",
        description = "Alpine trails, a lakeside village, and a small island to explore.",
        type = DestinationType.Mountain,
        rating = "4.9",
        duration = "3 days",
        price = "From $510",
        imageRes = R.drawable.mountain
    ),
    Destination(
        id = "dolomites",
        name = "The Dolomites",
        region = "South Tyrol, Italy",
        description = "A mountain retreat surrounded by winding trails and open skies.",
        type = DestinationType.Mountain,
        rating = "4.9",
        duration = "6 days",
        price = "From $960",
        imageRes = R.drawable.mountain
    ),
    Destination(
        id = "santorini",
        name = "Santorini",
        region = "Cyclades, Greece",
        description = "Whitewashed lanes and sunset views across the Aegean Sea.",
        type = DestinationType.Beach,
        rating = "4.8",
        duration = "4 days",
        price = "From $730",
        imageRes = R.drawable.sea
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelHomeScreen() {
    var searchQuery by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf<DestinationType?>(null) }
    var favoriteIds by remember { mutableStateOf(emptySet<String>()) }
    var selectedDestination by remember { mutableStateOf<Destination?>(null) }
    var sheetFeedback by remember { mutableStateOf<String?>(null) }

    val normalizedQuery = searchQuery.trim()
    val visibleDestinations = destinations.filter { destination ->
        val matchesQuery = normalizedQuery.isBlank() ||
            destination.name.contains(normalizedQuery, ignoreCase = true) ||
            destination.region.contains(normalizedQuery, ignoreCase = true)
        val matchesType = selectedType == null || destination.type == selectedType
        matchesQuery && matchesType
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(bottom = 28.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 20.dp, end = 20.dp, top = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "YOUR NEXT ESCAPE",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Explore the world",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
            Surface(
                shape = CircleShape,
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("W", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSecondaryContainer)
                }
            }
        }

        Text(
            text = "Find a place that feels like yours.",
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 6.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 18.dp),
            singleLine = true,
            shape = RoundedCornerShape(18.dp),
            placeholder = { Text("Search places or regions") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            trailingIcon = {
                if (searchQuery.isNotEmpty()) {
                    IconButton(onClick = { searchQuery = "" }) {
                        Icon(Icons.Default.Close, contentDescription = "Clear search")
                    }
                }
            }
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FilterChip(
                selected = selectedType == null,
                onClick = { selectedType = null },
                label = { Text("All places") }
            )
            DestinationType.entries.forEach { type ->
                FilterChip(
                    selected = selectedType == type,
                    onClick = { selectedType = if (selectedType == type) null else type },
                    label = { Text(type.label) }
                )
            }
        }

        if (visibleDestinations.isEmpty()) {
            EmptyDestinations(
                onReset = {
                    searchQuery = ""
                    selectedType = null
                }
            )
        } else {
            val featured = visibleDestinations.first()
            SectionTitle(title = "Featured escape", subtitle = "A little inspiration for your next trip")
            FeaturedDestinationCard(
                destination = featured,
                isFavorite = featured.id in favoriteIds,
                onFavoriteClick = {
                    favoriteIds = favoriteIds.toggle(featured.id)
                },
                onClick = {
                    sheetFeedback = null
                    selectedDestination = featured
                }
            )

            if (visibleDestinations.size > 1) {
                SectionTitle(title = "Popular destinations", subtitle = "Loved by fellow travelers")
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    visibleDestinations.drop(1).forEach { destination ->
                        PopularDestinationCard(
                            destination = destination,
                            isFavorite = destination.id in favoriteIds,
                            onFavoriteClick = { favoriteIds = favoriteIds.toggle(destination.id) },
                            onClick = {
                                sheetFeedback = null
                                selectedDestination = destination
                            }
                        )
                    }
                }
            }
        }
    }

    selectedDestination?.let { destination ->
        ModalBottomSheet(onDismissRequest = { selectedDestination = null }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 24.dp)
            ) {
                Image(
                    painter = painterResource(destination.imageRes),
                    contentDescription = destination.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(22.dp))
                )
                Spacer(Modifier.height(18.dp))
                Text(destination.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                    Text(destination.region, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Spacer(Modifier.height(10.dp))
                Text(destination.description, style = MaterialTheme.typography.bodyLarge)
                Spacer(Modifier.height(14.dp))
                Text(
                    text = "★ ${destination.rating}   ·   ${destination.duration}   ·   ${destination.price}",
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(18.dp))
                Button(onClick = { sheetFeedback = "${destination.name} added to your trip ideas." }, modifier = Modifier.fillMaxWidth()) {
                    Text("Add to trip ideas")
                }
                sheetFeedback?.let { message ->
                    Spacer(Modifier.height(10.dp))
                    Snackbar { Text(message) }
                }
            }
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) {
    Column(modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 12.dp)) {
        Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun FeaturedDestinationCard(
    destination: Destination,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(28.dp)
    ) {
        Box(modifier = Modifier.height(260.dp)) {
            Image(
                painter = painterResource(destination.imageRes),
                contentDescription = destination.name,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.78f))))
            )
            Surface(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    "EDITOR'S PICK",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            IconButton(onClick = onFavoriteClick, modifier = Modifier.align(Alignment.TopEnd).padding(6.dp)) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                    tint = if (isFavorite) MaterialTheme.colorScheme.primary else Color.White
                )
            }
            Column(modifier = Modifier.align(Alignment.BottomStart).padding(18.dp)) {
                Text(
                    text = "★ ${destination.rating}  ·  ${destination.duration}",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )
                Text(destination.name, style = MaterialTheme.typography.headlineSmall, color = Color.White, fontWeight = FontWeight.Bold)
                Text(destination.region, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.9f))
            }
        }
    }
}

@Composable
private fun PopularDestinationCard(
    destination: Destination,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(220.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column {
            Box(modifier = Modifier.height(140.dp)) {
                Image(
                    painter = painterResource(destination.imageRes),
                    contentDescription = destination.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                IconButton(onClick = onFavoriteClick, modifier = Modifier.align(Alignment.TopEnd).padding(4.dp)) {
                    Icon(
                        imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                        tint = if (isFavorite) MaterialTheme.colorScheme.primary else Color.White
                    )
                }
            }
            Column(modifier = Modifier.padding(12.dp)) {
                Text(destination.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Text(destination.region, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(top = 8.dp)) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(16.dp))
                    Text("${destination.rating}  ·  ${destination.price}", style = MaterialTheme.typography.labelMedium)
                }
            }
        }
    }
}

@Composable
private fun EmptyDestinations(onReset: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 28.dp, vertical = 48.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("No places found", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            "Try another search or clear your filters to discover more places.",
            modifier = Modifier.padding(top = 8.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        TextButton(onClick = onReset, modifier = Modifier.padding(top = 8.dp)) {
            Text("Clear search and filters")
        }
    }
}

private fun Set<String>.toggle(id: String): Set<String> =
    if (id in this) this - id else this + id
