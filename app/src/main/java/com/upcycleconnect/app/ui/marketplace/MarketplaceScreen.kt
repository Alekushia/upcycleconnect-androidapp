package com.upcycleconnect.app.ui.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.StoreMallDirectory
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.ui.components.EmptyState
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.TagChip
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.components.categoryColor
import com.upcycleconnect.app.ui.components.conditionLabel
import com.upcycleconnect.app.ui.components.depositPriceLabel
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MarketplaceScreen(
    onDepositClick: (Int) -> Unit,
    viewModel: MarketplaceViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)) {
            Text(
                text = "Marketplace",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Objets déposés par des particuliers",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = state.query,
                onValueChange = viewModel::onQueryChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Rechercher un objet, un matériau...", color = TextMuted) },
                leadingIcon = {
                    Icon(Icons.Outlined.Search, contentDescription = null, tint = TextMuted)
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = SurfaceColor,
                    unfocusedContainerColor = SurfaceColor,
                    focusedIndicatorColor = Primary,
                    unfocusedIndicatorColor = BorderColor,
                    cursorColor = Primary
                )
            )

            if (state.categories.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        MarketplaceChip(
                            label = "Toutes",
                            selected = state.selectedCategoryId == null,
                            onClick = { viewModel.onCategorySelected(null) }
                        )
                    }
                    items(state.categories, key = { it.id }) { category ->
                        MarketplaceChip(
                            label = category.name,
                            selected = state.selectedCategoryId == category.id,
                            onClick = { viewModel.onCategorySelected(category.id) }
                        )
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(ConditionFilter.entries.toList(), key = { it.name }) { filter ->
                    MarketplaceChip(
                        label = filter.label,
                        selected = state.selectedCondition == filter.value,
                        onClick = { viewModel.onConditionSelected(filter.value) }
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(saleTypeFilters, key = { it.first ?: "all" }) { (value, label) ->
                    MarketplaceChip(
                        label = label,
                        selected = state.selectedSaleType == value,
                        onClick = { viewModel.onSaleTypeSelected(value) }
                    )
                }
            }

            if (!state.loading && state.error == null && state.deposits.isNotEmpty()) {
                Spacer(Modifier.height(10.dp))
                Text(
                    text = depositCountLabel(state.deposits.size),
                    style = MaterialTheme.typography.bodySmall,
                    color = TextMuted
                )
            }

            Spacer(Modifier.height(8.dp))
        }

        when {
            state.loading -> LoadingBox()
            state.error != null -> ErrorBox(
                message = state.error!!,
                onRetry = viewModel::retry
            )
            else -> PullToRefreshBox(
                isRefreshing = state.refreshing,
                onRefresh = viewModel::refresh,
                modifier = Modifier.fillMaxSize()
            ) {
                if (state.deposits.isEmpty()) {
                    EmptyState(
                        icon = Icons.Outlined.StoreMallDirectory,
                        message = if (state.query.isNotBlank())
                            "Aucun résultat pour « ${state.query} »"
                        else "Aucun objet disponible pour le moment"
                    )
                } else {
                    DepositList(
                        deposits = state.deposits,
                        togglingFavoriteId = state.togglingFavoriteId,
                        onDepositClick = onDepositClick,
                        onToggleFavorite = viewModel::toggleFavorite
                    )
                }
            }
        }
    }
}

private val saleTypeFilters: List<Pair<String?, String>> = listOf(
    null to "Tous",
    "don" to "Dons",
    "vente" to "Vente"
)

private fun depositCountLabel(count: Int): String =
    if (count <= 1) "$count objet disponible" else "$count objets disponibles"

@Composable
private fun MarketplaceChip(label: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(label, style = MaterialTheme.typography.labelMedium) },
        shape = RoundedCornerShape(50),
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Primary,
            selectedLabelColor = SurfaceColor,
            containerColor = SurfaceColor,
            labelColor = TextSecondary
        )
    )
}

@Composable
private fun DepositList(
    deposits: List<MarketplaceDepositDto>,
    togglingFavoriteId: Int?,
    onDepositClick: (Int) -> Unit,
    onToggleFavorite: (Int, Boolean) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(deposits, key = { it.id }) { deposit ->
            DepositCard(
                deposit = deposit,
                toggling = togglingFavoriteId == deposit.id,
                onClick = { onDepositClick(deposit.id) },
                onToggleFavorite = { onToggleFavorite(deposit.id, deposit.is_favorited) }
            )
        }
    }
}

@Composable
private fun DepositCard(
    deposit: MarketplaceDepositDto,
    toggling: Boolean,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 2.dp, shape = RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        SubcomposeAsyncImage(
            model = Constants.resolveImageUrl(deposit.photo1),
            contentDescription = deposit.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(84.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(BackgroundColor)
        ) {
            when (painter.state) {
                is AsyncImagePainter.State.Success -> SubcomposeAsyncImageContent()
                is AsyncImagePainter.State.Loading -> Unit
                else -> Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Outlined.Image,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Row(verticalAlignment = Alignment.Top) {
                Text(
                    text = deposit.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                FavoriteButton(
                    favorited = deposit.is_favorited,
                    toggling = toggling,
                    onClick = onToggleFavorite
                )
            }
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                deposit.category?.let {
                    TagChip(text = it.name, color = categoryColor(it.color))
                }
                TagChip(text = conditionLabel(deposit.condition), color = Primary)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = deposit.description,
                style = MaterialTheme.typography.bodySmall,
                color = TextMuted,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                deposit.collection_point?.let { point ->
                    Text(
                        text = point.city,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                }
                Spacer(Modifier.width(8.dp))
                Text(
                    text = depositPriceLabel(deposit),
                    style = MaterialTheme.typography.titleSmall,
                    color = Primary,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun FavoriteButton(
    favorited: Boolean,
    toggling: Boolean,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        enabled = !toggling,
        modifier = Modifier.size(32.dp)
    ) {
        if (toggling) {
            CircularProgressIndicator(
                color = StatusRefused,
                strokeWidth = 2.dp,
                modifier = Modifier.size(18.dp)
            )
        } else {
            Icon(
                imageVector = if (favorited) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                contentDescription = if (favorited) "Retirer des favoris" else "Ajouter aux favoris",
                tint = if (favorited) StatusRefused else TextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
