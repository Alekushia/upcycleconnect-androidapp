package com.upcycleconnect.app.ui.marketplace

import android.net.Uri
import androidx.browser.customtabs.CustomTabsIntent
import androidx.compose.foundation.background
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.CardGiftcard
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Euro
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Scale
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImagePainter
import coil.compose.SubcomposeAsyncImage
import coil.compose.SubcomposeAsyncImageContent
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.data.model.PurchaseCheckoutResponse
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.MarketplaceRepository
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.TagChip
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleCard
import com.upcycleconnect.app.ui.components.categoryColor
import com.upcycleconnect.app.ui.components.conditionLabel
import com.upcycleconnect.app.ui.components.formatEuroCents
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DepositDetailUiState(
    val deposit: MarketplaceDepositDto? = null,
    val purchasing: Boolean = false,
    val loadError: String? = null
)

sealed interface DepositDetailEvent {
    data class OpenCheckout(val url: String) : DepositDetailEvent
    data class ShowMessage(val message: String) : DepositDetailEvent
    data object PurchasedAsDon : DepositDetailEvent
}

@HiltViewModel
class DepositDetailViewModel @Inject constructor(
    private val repository: MarketplaceRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DepositDetailUiState())
    val state: StateFlow<DepositDetailUiState> = _state.asStateFlow()

    private val _events = Channel<DepositDetailEvent>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun load(depositId: Int) {
        val cached = repository.cachedDeposit(depositId)
        if (cached != null) {
            _state.update { it.copy(deposit = cached, loadError = null) }
        } else {
            _state.update {
                it.copy(loadError = "Cet objet n'est plus disponible. Revenez à la liste.")
            }
        }
    }

    fun purchase() {
        val deposit = _state.value.deposit ?: return
        _state.update { it.copy(purchasing = true) }
        viewModelScope.launch {
            when (val result = repository.purchase(deposit.id)) {
                is ApiResult.Success -> {
                    _state.update { it.copy(purchasing = false) }
                    handlePurchaseResult(result.data)
                }
                ApiResult.NotDeployed -> {
                    _state.update { it.copy(purchasing = false) }
                    _events.send(
                        DepositDetailEvent.ShowMessage(
                            "L'achat sera bientôt disponible."
                        )
                    )
                }
                is ApiResult.Error -> {
                    _state.update { it.copy(purchasing = false) }
                    _events.send(DepositDetailEvent.ShowMessage(result.message))
                }
            }
        }
    }

    private suspend fun handlePurchaseResult(result: PurchaseCheckoutResponse) {
        when (result.type) {
            "vente" -> {
                val url = result.checkout_url
                if (url.isNullOrBlank()) {
                    _events.send(
                        DepositDetailEvent.ShowMessage("Lien de paiement indisponible. Réessayez.")
                    )
                } else {
                    _events.send(DepositDetailEvent.OpenCheckout(url))
                }
            }
            "don" -> _events.send(DepositDetailEvent.PurchasedAsDon)
            else -> _events.send(
                DepositDetailEvent.ShowMessage("Réponse inattendue du serveur.")
            )
        }
    }

    fun toggleFavorite() {
        val deposit = _state.value.deposit ?: return
        viewModelScope.launch {
            repository.toggleFavorite(deposit.id, add = !deposit.is_favorited)
            load(deposit.id)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DepositDetailScreen(
    depositId: Int,
    onBack: () -> Unit,
    onNavigateToSuivis: () -> Unit,
    viewModel: DepositDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(depositId) { viewModel.load(depositId) }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is DepositDetailEvent.OpenCheckout -> {
                    val intent = CustomTabsIntent.Builder().setShowTitle(true).build()
                    intent.launchUrl(context, Uri.parse(event.url))
                    snackbarHostState.showSnackbar(
                        "Vérifiez vos suivis pour confirmer l'achat"
                    )
                }
                DepositDetailEvent.PurchasedAsDon -> {
                    snackbarHostState.showSnackbar(
                        "Objet récupéré ! Retrouvez-le dans vos suivis."
                    )
                    onNavigateToSuivis()
                }
                is DepositDetailEvent.ShowMessage ->
                    snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    Scaffold(
        containerColor = BackgroundColor,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Détail de l'objet") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour",
                            tint = TextPrimary
                        )
                    }
                },
                actions = {
                    state.deposit?.let { deposit ->
                        IconButton(onClick = viewModel::toggleFavorite) {
                            Icon(
                                imageVector = if (deposit.is_favorited) {
                                    Icons.Filled.Favorite
                                } else {
                                    Icons.Outlined.FavoriteBorder
                                },
                                contentDescription = if (deposit.is_favorited) {
                                    "Retirer des favoris"
                                } else {
                                    "Ajouter aux favoris"
                                },
                                tint = if (deposit.is_favorited) StatusRefused else TextMuted
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceColor,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { padding ->
        val deposit = state.deposit
        when {
            state.loadError != null -> ErrorBox(
                message = state.loadError!!,
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.load(depositId) }
            )
            deposit == null -> LoadingBox(modifier = Modifier.padding(padding))
            else -> DepositDetailContent(
                deposit = deposit,
                purchasing = state.purchasing,
                onPurchase = viewModel::purchase,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun DepositDetailContent(
    deposit: MarketplaceDepositDto,
    purchasing: Boolean,
    onPurchase: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        DepositImagePager(
            photo1 = deposit.photo1,
            photo2 = deposit.photo2,
            photo3 = deposit.photo3,
            title = deposit.title
        )

        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = deposit.title,
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )

            formatDepositDate(deposit.created_at)?.let { depositDate ->
                Spacer(Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.CalendarToday,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Déposé le $depositDate",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextMuted
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                deposit.category?.let {
                    TagChip(text = it.name, color = categoryColor(it.color))
                }
                TagChip(text = conditionLabel(deposit.condition), color = Primary)
            }

            Spacer(Modifier.height(16.dp))
            val isDon = deposit.sale_type == "don"
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Primary.copy(alpha = 0.08f))
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = if (isDon) Icons.Outlined.CardGiftcard else Icons.Outlined.Euro,
                    contentDescription = null,
                    tint = Primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = if (isDon) "Don gratuit" else "Prix : ${formatEuroCents(deposit.price_cents)}",
                    style = MaterialTheme.typography.titleMedium,
                    color = Primary,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(Modifier.height(16.dp))
            Text(
                text = deposit.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            if (deposit.estimated_weight != null) {
                Spacer(Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Outlined.Scale,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "Poids estimé : ${deposit.estimated_weight} kg",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            deposit.collection_point?.let { point ->
                Spacer(Modifier.height(20.dp))
                Text(
                    text = "Point de collecte",
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Spacer(Modifier.height(8.dp))
                UpcycleCard {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            Icons.Outlined.LocationOn,
                            contentDescription = null,
                            tint = Primary,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                text = point.name,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = point.address,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                            Text(
                                text = point.city,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(28.dp))
            UpcycleButton(
                text = if (isDon) {
                    "Récupérer gratuitement"
                } else {
                    "Acheter · ${formatEuroCents(deposit.price_cents)}"
                },
                onClick = onPurchase,
                loading = purchasing
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun DepositImagePager(
    photo1: String?,
    photo2: String?,
    photo3: String?,
    title: String
) {
    val urls = listOfNotNull(photo1, photo2, photo3)
        .filter { it.isNotBlank() }
        .mapNotNull { Constants.resolveImageUrl(it) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(SurfaceColor),
        contentAlignment = Alignment.Center
    ) {
        if (urls.isEmpty()) {
            Icon(
                Icons.Outlined.Image,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(64.dp)
            )
        } else {
            val pagerState = rememberPagerState(pageCount = { urls.size })
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                SubcomposeAsyncImage(
                    model = urls[page],
                    contentDescription = title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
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
                                modifier = Modifier.size(64.dp)
                            )
                        }
                    }
                }
            }
            if (urls.size > 1) {
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    repeat(urls.size) { index ->
                        Box(
                            modifier = Modifier
                                .size(if (pagerState.currentPage == index) 8.dp else 6.dp)
                                .clip(CircleShape)
                                .background(
                                    if (pagerState.currentPage == index) Color.White
                                    else Color.White.copy(alpha = 0.5f)
                                )
                        )
                    }
                }
            }
        }
    }
}

private fun formatDepositDate(rawIso: String): String? = try {
    val instant = java.time.OffsetDateTime.parse(rawIso).toInstant()
    val formatter = java.time.format.DateTimeFormatter
        .ofPattern("d MMMM yyyy", java.util.Locale.FRANCE)
        .withZone(java.time.ZoneId.systemDefault())
    formatter.format(instant)
} catch (e: Exception) {
    runCatching {
        val date = java.time.LocalDate.parse(rawIso.take(10))
        date.format(
            java.time.format.DateTimeFormatter
                .ofPattern("d MMMM yyyy", java.util.Locale.FRANCE)
        )
    }.getOrNull()
}
