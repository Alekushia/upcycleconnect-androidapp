package com.upcycleconnect.app.ui.suivis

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import coil.compose.AsyncImage
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.data.model.PurchaseDto
import com.upcycleconnect.app.data.repository.ApiResult
import com.upcycleconnect.app.data.repository.PurchaseRepository
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.QrCodeImage
import com.upcycleconnect.app.ui.components.StatusBadge
import com.upcycleconnect.app.ui.components.UpcycleCard
import com.upcycleconnect.app.ui.components.categoryColor
import com.upcycleconnect.app.ui.components.TagChip
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class PurchaseDetailUiState(
    val loading: Boolean = true,
    val purchase: PurchaseDto? = null,
    val error: String? = null
)

@HiltViewModel
class PurchaseDetailViewModel @Inject constructor(
    private val repository: PurchaseRepository
) : ViewModel() {

    private val _state = MutableStateFlow(PurchaseDetailUiState())
    val state: StateFlow<PurchaseDetailUiState> = _state.asStateFlow()

    fun load(id: Int) {
        _state.update { it.copy(loading = true, error = null) }
        viewModelScope.launch {
            when (val result = repository.getPurchaseDetail(id)) {
                is ApiResult.Success ->
                    _state.update { it.copy(loading = false, purchase = result.data) }
                ApiResult.NotDeployed -> _state.update {
                    it.copy(
                        loading = false,
                        error = "Le suivi détaillé sera bientôt disponible."
                    )
                }
                is ApiResult.Error -> _state.update {
                    it.copy(loading = false, error = result.message)
                }
            }
        }
    }
}

private data class TrackingStep(val label: String, val completed: Boolean)

private fun trackingSteps(status: String): List<TrackingStep> {
    val s = status.lowercase()
    val paid = s in setOf("paid", "ready_for_pickup", "picked_up")
    val ready = s in setOf("ready_for_pickup", "picked_up")
    val done  = s == "picked_up"
    return listOf(
        TrackingStep("Paiement confirmé",                    paid || done),
        TrackingStep("Disponible au point de collecte",      paid || done),
        TrackingStep("Prêt à être récupéré",                 ready || done),
        TrackingStep("Récupéré",                             done)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PurchaseDetailScreen(
    purchaseId: Int,
    onBack: () -> Unit,
    viewModel: PurchaseDetailViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    LaunchedEffect(purchaseId) { viewModel.load(purchaseId) }

    Scaffold(
        containerColor = BackgroundColor,
        topBar = {
            TopAppBar(
                title = { Text("Suivi de l'achat") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Retour",
                            tint = TextPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = SurfaceColor,
                    titleContentColor = TextPrimary
                )
            )
        }
    ) { padding ->
        when {
            state.loading -> LoadingBox(modifier = Modifier.padding(padding))
            state.error != null -> ErrorBox(
                message = state.error!!,
                modifier = Modifier.padding(padding),
                onRetry = { viewModel.load(purchaseId) }
            )
            state.purchase != null -> PurchaseDetailContent(
                purchase = state.purchase!!,
                modifier = Modifier.padding(padding)
            )
        }
    }
}

@Composable
private fun PurchaseDetailContent(
    purchase: PurchaseDto,
    modifier: Modifier = Modifier
) {
    val status = purchase.status.lowercase()
    val qrUnlocked = status in setOf(
        "paid", "ready_for_pickup", "picked_up", "validated", "delivered"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(
                model = Constants.resolveImageUrl(purchase.deposit.photo1),
                contentDescription = purchase.deposit.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SurfaceColor)
            )
            Spacer(Modifier.width(12.dp))
            Column {
                Text(
                    text = purchase.deposit.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                purchase.deposit.category?.let {
                    Spacer(Modifier.height(6.dp))
                    TagChip(text = it.name, color = categoryColor(it.color))
                }
                Spacer(Modifier.height(6.dp))
                StatusBadge(status = purchase.status)
            }
        }

        Column {
            Text(
                text = "Suivi de récupération",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Spacer(Modifier.height(12.dp))
            val steps = trackingSteps(purchase.status)
            steps.forEachIndexed { index, step ->
                TimelineRow(
                    step = step,
                    isFirst = index == 0,
                    isLast = index == steps.lastIndex
                )
            }
        }

        purchase.deposit.collection_point?.let { point ->
            Column {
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
                            Text(point.address, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                            Text(point.city, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                            point.opening_hours?.let {
                                Spacer(Modifier.height(6.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Outlined.Schedule,
                                        contentDescription = null,
                                        tint = TextMuted,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(Modifier.width(6.dp))
                                    Text(it, style = MaterialTheme.typography.bodySmall, color = TextMuted)
                                }
                            }
                        }
                    }
                }
            }
        }

        QrSection(qrUnlocked = qrUnlocked, qrCode = purchase.deposit.qr_code)

        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun TimelineRow(step: TrackingStep, isFirst: Boolean, isLast: Boolean) {
    val circleColor = if (step.completed) Primary else BorderColor
    Row {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(12.dp)
                    .background(if (isFirst) Color.Transparent else BorderColor)
            )
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(circleColor),
                contentAlignment = Alignment.Center
            ) {
                if (step.completed) {
                    Icon(
                        Icons.Filled.Check,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
            
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(28.dp)
                    .background(if (isLast) Color.Transparent else BorderColor)
            )
        }
        Spacer(Modifier.width(12.dp))
        Text(
            text = step.label,
            style = MaterialTheme.typography.bodyLarge,
            color = if (step.completed) TextPrimary else TextMuted,
            fontWeight = if (step.completed) FontWeight.SemiBold else FontWeight.Normal,
            modifier = Modifier.padding(top = 14.dp)
        )
    }
}

@Composable
private fun QrSection(qrUnlocked: Boolean, qrCode: String?) {
    if (qrUnlocked && !qrCode.isNullOrBlank()) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceColor)
                .border(BorderColor)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Présentez ce QR code au point de collecte",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(16.dp))
            QrCodeImage(
                qrString = qrCode,
                modifier = Modifier.size(240.dp)
            )
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(BackgroundColor)
                .border(BorderColor)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Outlined.Lock,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(40.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = "Le QR code sera disponible lorsque votre objet sera prêt à être récupéré",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted,
                textAlign = TextAlign.Center
            )
        }
    }
}
