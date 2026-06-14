package com.upcycleconnect.app.ui.marketplace

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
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
fun FavoritesScreen(
    onDepositClick: (Int) -> Unit,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
    ) {
        Column(modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 8.dp)) {
            Text(
                text = "Mes favoris",
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Les objets que vous avez enregistrés",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
        }

        when {
            state.loading -> LoadingBox()
            state.error != null -> ErrorBox(
                message = state.error!!,
                onRetry = viewModel::load
            )
            else -> PullToRefreshBox(
                isRefreshing = state.loading,
                onRefresh = viewModel::load,
                modifier = Modifier.fillMaxSize()
            ) {
                if (state.favorites.isEmpty()) {
                    EmptyState(
                        icon = Icons.Outlined.FavoriteBorder,
                        message = "Aucun favori pour le moment"
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(
                            start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp
                        ),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.favorites, key = { it.id }) { deposit ->
                            FavoriteCard(
                                deposit = deposit,
                                removing = state.togglingFavoriteId == deposit.id,
                                onClick = { onDepositClick(deposit.id) },
                                onRemove = { viewModel.removeFavorite(deposit.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FavoriteCard(
    deposit: MarketplaceDepositDto,
    removing: Boolean,
    onClick: () -> Unit,
    onRemove: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .clickable(onClick = onClick)
            .padding(12.dp)
    ) {
        AsyncImage(
            model = Constants.resolveImageUrl(deposit.photo1),
            contentDescription = deposit.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(84.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(BackgroundColor)
        )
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
                IconButton(
                    onClick = onRemove,
                    enabled = !removing,
                    modifier = Modifier.size(32.dp)
                ) {
                    if (removing) {
                        CircularProgressIndicator(
                            color = StatusRefused,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(18.dp)
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Filled.Favorite,
                            contentDescription = "Retirer des favoris",
                            tint = StatusRefused,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                deposit.category?.let {
                    TagChip(text = it.name, color = categoryColor(it.color))
                }
                TagChip(text = conditionLabel(deposit.condition), color = Primary)
            }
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
