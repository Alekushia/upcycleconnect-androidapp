package com.upcycleconnect.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.upcycleconnect.app.data.model.MarketplaceDepositDto
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusAccepted
import com.upcycleconnect.app.ui.theme.StatusPending
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.StatusValidated
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

@Composable
fun LoadingBox(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(color = Primary)
    }
}

@Composable
fun ErrorBox(
    message: String,
    modifier: Modifier = Modifier,
    icon: ImageVector? = null,
    onRetry: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = TextMuted,
                    modifier = Modifier.size(56.dp)
                )
                Spacer(Modifier.height(12.dp))
            }
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
            if (onRetry != null) {
                Spacer(Modifier.height(16.dp))
                OutlinedButton(
                    onClick = onRetry,
                    border = BorderStroke(1.dp, Primary)
                ) {
                    Text("Réessayer", color = Primary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun NotDeployedBox(
    icon: ImageVector,
    message: String = "Cette fonctionnalité sera bientôt disponible",
    modifier: Modifier = Modifier,
    onRetry: (() -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .background(SurfaceColor)
                .border(BorderColor)
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(56.dp)
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            if (onRetry != null) {
                Spacer(Modifier.height(18.dp))
                OutlinedButton(
                    onClick = onRetry,
                    border = BorderStroke(1.dp, Primary)
                ) {
                    Text("Actualiser", color = Primary, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

@Composable
fun EmptyState(
    icon: ImageVector,
    message: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(56.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
        }
    }
}

@Composable
fun SectionHeader(title: String, modifier: Modifier = Modifier) {
    Text(
        text = title,
        modifier = modifier.padding(vertical = 8.dp),
        style = MaterialTheme.typography.titleMedium,
        color = TextPrimary,
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
fun StatusBadge(status: String, modifier: Modifier = Modifier) {
    val (label, color) = statusVisual(status)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.14f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun TagChip(
    text: String,
    color: Color = Primary,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelMedium,
            color = color,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun UpcycleButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    loading: Boolean = false
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = enabled && !loading,
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Primary,
            contentColor = Color.White,
            disabledContainerColor = Primary.copy(alpha = 0.5f),
            disabledContentColor = Color.White
        )
    ) {
        if (loading) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.size(22.dp)
            )
        } else {
            Text(text, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
        }
    }
}

@Composable
fun UpcycleSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = enabled,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, Primary)
    ) {
        Text(text, color = Primary, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
    }
}

@Composable
fun UpcycleTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    isError: Boolean = false,
    supportingText: String? = null,
    placeholder: String? = null
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = modifier.fillMaxWidth(),
        label = { Text(label) },
        placeholder = placeholder?.let { { Text(it, color = TextMuted) } },
        singleLine = singleLine,
        minLines = minLines,
        isError = isError,
        supportingText = supportingText?.let { { Text(it) } },
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(keyboardType = if (isPassword) KeyboardType.Password else keyboardType),
        shape = RoundedCornerShape(12.dp),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = SurfaceColor,
            unfocusedContainerColor = SurfaceColor,
            errorContainerColor = SurfaceColor,
            focusedIndicatorColor = Primary,
            unfocusedIndicatorColor = BorderColor,
            cursorColor = Primary,
            focusedLabelColor = Primary,
            unfocusedLabelColor = TextMuted
        )
    )
}

@Composable
fun UpcycleCard(
    modifier: Modifier = Modifier,
    contentPadding: PaddingValues = PaddingValues(16.dp),
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
            .padding(contentPadding),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        content()
    }
}

fun Modifier.border(color: Color = BorderColor): Modifier =
    this.then(
        Modifier.border(
            border = BorderStroke(1.dp, color),
            shape = RoundedCornerShape(12.dp)
        )
    )

fun statusVisual(status: String): Pair<String, Color> = when (status.lowercase()) {
    "pending", "pending_review" -> "En attente" to StatusPending
    "accepted", "approved", "published", "active" -> labelFor(status) to StatusAccepted
    "refused", "rejected" -> "Refusé" to StatusRefused
    "validated" -> "Validé" to StatusValidated
    "delivered" -> "Récupéré" to StatusValidated
    "draft" -> "Brouillon" to TextMuted
    "archived" -> "Archivé" to TextMuted
    else -> status.replaceFirstChar { it.uppercase() } to TextMuted
}

private fun labelFor(status: String): String = when (status.lowercase()) {
    "approved" -> "Approuvé"
    "published" -> "Publié"
    "active" -> "Actif"
    "accepted" -> "Accepté"
    else -> status.replaceFirstChar { it.uppercase() }
}

fun conditionLabel(condition: String): String = when (condition.lowercase()) {
    "good", "bon" -> "Bon état"
    "fair" -> "État moyen"
    "poor" -> "Abîmé"
    "used", "usage", "usagé" -> "Usagé"
    "to_restore", "restore", "a_restaurer" -> "À restaurer"
    else -> condition.replaceFirstChar { it.uppercase() }
}

fun estimatedPriceEuros(estimatedWeightKg: Double?): Double =
    if (estimatedWeightKg != null && estimatedWeightKg > 0.0) {
        (estimatedWeightKg * 2.0).coerceAtLeast(1.0)
    } else {
        5.0
    }

fun formatEuros(amount: Double): String =
    "%,.2f €".format(java.util.Locale.FRANCE, amount)

fun estimatedPriceLabel(estimatedWeightKg: Double?): String =
    "~${formatEuros(estimatedPriceEuros(estimatedWeightKg))}"

fun formatEuroCents(priceCents: Int): String =
    formatEuros(priceCents / 100.0)

fun depositPriceLabel(deposit: MarketplaceDepositDto): String =
    when (deposit.sale_type) {
        "don" -> "Gratuit"
        "vente" -> formatEuroCents(deposit.price_cents)
        else -> estimatedPriceLabel(deposit.estimated_weight)
    }

fun categoryColor(hex: String?): Color {
    if (hex.isNullOrBlank()) return Primary
    return try {
        val cleaned = hex.removePrefix("#")
        val value = cleaned.toLong(16)
        when (cleaned.length) {
            6 -> Color(0xFF000000 or value)
            8 -> Color(value)
            else -> Primary
        }
    } catch (e: Exception) {
        Primary
    }
}
