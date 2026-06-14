package com.upcycleconnect.app.ui.profile

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.PhotoCamera
import androidx.compose.material.icons.outlined.Business
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.upcycleconnect.app.data.api.Constants
import com.upcycleconnect.app.ui.components.ErrorBox
import com.upcycleconnect.app.ui.components.LoadingBox
import com.upcycleconnect.app.ui.components.StatusBadge
import com.upcycleconnect.app.ui.components.border
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.BorderColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary
import com.upcycleconnect.app.ui.theme.TextSecondary

private enum class ActiveSheet { None, Info, Company, Email, Password }

@Composable
fun ProfileScreen(
    onLoggedOut: () -> Unit,
    snackbar: (String) -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var activeSheet by remember { mutableStateOf(ActiveSheet.None) }

    val imagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) viewModel.uploadAvatar(uri)
    }

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is ProfileEvent.Message -> snackbar(event.message)
                ProfileEvent.SheetSaved -> {
                    activeSheet = ActiveSheet.None
                    snackbar("Modifications enregistrées")
                }
                ProfileEvent.LoggedOut -> onLoggedOut()
            }
        }
    }

    when {
        state.loading -> LoadingBox()
        state.error != null && state.user == null ->
            ErrorBox(message = state.error!!, onRetry = viewModel::load)
        else -> ProfileContent(
            state = state,
            onPickAvatar = {
                imagePicker.launch(
                    androidx.activity.result.PickVisualMediaRequest(
                        ActivityResultContracts.PickVisualMedia.ImageOnly
                    )
                )
            },
            onOpenInfo = { activeSheet = ActiveSheet.Info },
            onOpenCompany = { activeSheet = ActiveSheet.Company },
            onOpenEmail = { activeSheet = ActiveSheet.Email },
            onOpenPassword = { activeSheet = ActiveSheet.Password },
            onLogout = viewModel::logout
        )
    }

    when (activeSheet) {
        ActiveSheet.Info -> EditInfoSheet(
            user = state.user,
            saving = state.savingSheet,
            onDismiss = { activeSheet = ActiveSheet.None },
            onSave = viewModel::updateInfo
        )
        ActiveSheet.Company -> EditCompanySheet(
            company = state.company,
            saving = state.savingSheet,
            onDismiss = { activeSheet = ActiveSheet.None },
            onSave = viewModel::updateCompany
        )
        ActiveSheet.Email -> ChangeEmailSheet(
            saving = state.savingSheet,
            onDismiss = { activeSheet = ActiveSheet.None },
            onSave = { email -> viewModel.changeEmail(email) { msg -> snackbar(msg) } }
        )
        ActiveSheet.Password -> ChangePasswordSheet(
            saving = state.savingSheet,
            onDismiss = { activeSheet = ActiveSheet.None },
            onSave = viewModel::changePassword
        )
        ActiveSheet.None -> Unit
    }
}

@Composable
private fun ProfileContent(
    state: ProfileUiState,
    onPickAvatar: () -> Unit,
    onOpenInfo: () -> Unit,
    onOpenCompany: () -> Unit,
    onOpenEmail: () -> Unit,
    onOpenPassword: () -> Unit,
    onLogout: () -> Unit
) {
    val user = state.user
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(8.dp))

        Box(contentAlignment = Alignment.BottomEnd) {
            AsyncImage(
                model = Constants.resolveImageUrl(user?.avatar_url),
                contentDescription = "Photo de profil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(SurfaceColor)
                    .border(BorderColor)
                    .clickable(onClick = onPickAvatar)
            )
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(Primary)
                    .clickable(onClick = onPickAvatar),
                contentAlignment = Alignment.Center
            ) {
                if (state.uploadingAvatar) {
                    CircularProgressIndicator(
                        color = SurfaceColor,
                        strokeWidth = 2.dp,
                        modifier = Modifier.size(16.dp)
                    )
                } else {
                    Icon(
                        Icons.Filled.PhotoCamera,
                        contentDescription = "Changer la photo",
                        tint = SurfaceColor,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(12.dp))
        Text(
            text = user?.fullName ?: "",
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )
        Text(
            text = user?.email ?: "",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted
        )

        state.company?.let { company ->
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = company.company_name,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextSecondary
                )
                Spacer(Modifier.width(8.dp))
                StatusBadge(status = company.status)
            }
        }

        Spacer(Modifier.height(24.dp))

        SettingsCard {
            SettingsRow(Icons.Outlined.Person, "Informations personnelles", onOpenInfo)
            RowDivider()
            SettingsRow(Icons.Outlined.Business, "Informations entreprise", onOpenCompany)
            RowDivider()
            SettingsRow(Icons.Outlined.Email, "Changer l'adresse email", onOpenEmail)
            RowDivider()
            SettingsRow(Icons.Outlined.Lock, "Changer le mot de passe", onOpenPassword)
        }

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(StatusRefused.copy(alpha = 0.10f))
                .clickable(onClick = onLogout)
                .padding(vertical = 14.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Outlined.Logout, contentDescription = null, tint = StatusRefused)
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Se déconnecter",
                color = StatusRefused,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SettingsCard(content: @Composable () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(SurfaceColor)
            .border(BorderColor)
    ) {
        content()
    }
}

@Composable
private fun SettingsRow(icon: ImageVector, title: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = Primary, modifier = Modifier.size(22.dp))
        Spacer(Modifier.width(14.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = TextPrimary,
            modifier = Modifier.weight(1f)
        )
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = TextMuted
        )
    }
}

@Composable
private fun RowDivider() {
    androidx.compose.material3.HorizontalDivider(
        color = BorderColor,
        modifier = Modifier.padding(start = 52.dp)
    )
}
