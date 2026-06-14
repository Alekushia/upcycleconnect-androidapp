package com.upcycleconnect.app.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upcycleconnect.app.ui.components.SectionHeader
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary

@Composable
fun RegisterScreen(
    onBackToLogin: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    var form by remember { mutableStateOf(RegisterForm()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 16.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onBackToLogin) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Retour",
                    tint = TextPrimary
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Créer un compte",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
        }

        Spacer(Modifier.height(16.dp))

        UpcycleTextField(
            value = form.firstName,
            onValueChange = { form = form.copy(firstName = it); clear(viewModel, state.error) },
            label = "Prénom"
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.lastName,
            onValueChange = { form = form.copy(lastName = it); clear(viewModel, state.error) },
            label = "Nom"
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.email,
            onValueChange = { form = form.copy(email = it); clear(viewModel, state.error) },
            label = "Email",
            keyboardType = KeyboardType.Email
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.phone,
            onValueChange = { form = form.copy(phone = it); clear(viewModel, state.error) },
            label = "Téléphone (optionnel)",
            keyboardType = KeyboardType.Phone
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.password,
            onValueChange = { form = form.copy(password = it); clear(viewModel, state.error) },
            label = "Mot de passe",
            isPassword = true
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.confirmPassword,
            onValueChange = { form = form.copy(confirmPassword = it); clear(viewModel, state.error) },
            label = "Confirmer le mot de passe",
            isPassword = true
        )

        Spacer(Modifier.height(20.dp))
        SectionHeader("Informations professionnelles")

        UpcycleTextField(
            value = form.companyName,
            onValueChange = { form = form.copy(companyName = it); clear(viewModel, state.error) },
            label = "Nom de l'entreprise"
        )
        Spacer(Modifier.height(12.dp))
        UpcycleTextField(
            value = form.siret,
            onValueChange = { form = form.copy(siret = it); clear(viewModel, state.error) },
            label = "SIRET (optionnel, 14 chiffres)",
            keyboardType = KeyboardType.Number
        )

        if (state.error != null) {
            Spacer(Modifier.height(12.dp))
            Text(
                text = state.error!!,
                color = StatusRefused,
                style = MaterialTheme.typography.bodySmall
            )
        }

        Spacer(Modifier.height(24.dp))
        UpcycleButton(
            text = "Créer mon compte",
            onClick = { viewModel.register(form) },
            loading = state.loading
        )

        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.padding(bottom = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Déjà inscrit ?",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            TextButton(onClick = onBackToLogin) {
                Text("Se connecter", color = Primary, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

private fun clear(viewModel: AuthViewModel, currentError: String?) {
    if (currentError != null) viewModel.clearError()
}
