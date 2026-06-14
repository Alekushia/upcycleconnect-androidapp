package com.upcycleconnect.app.ui.auth

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material3.Icon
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.BackgroundColor
import com.upcycleconnect.app.ui.theme.Primary
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.TextMuted
import com.upcycleconnect.app.ui.theme.TextPrimary

@Composable
fun LoginScreen(
    onNavigateToRegister: () -> Unit,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundColor)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.Spa,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(36.dp)
            )
            Spacer(Modifier.size(8.dp))
            Text(
                text = "UpcycleConnect",
                style = MaterialTheme.typography.headlineMedium,
                color = Primary,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(6.dp))
        Text(
            text = "Espace professionnel",
            style = MaterialTheme.typography.bodyMedium,
            color = TextMuted
        )

        Spacer(Modifier.height(40.dp))

        Text(
            text = "Connexion",
            style = MaterialTheme.typography.headlineSmall,
            color = TextPrimary,
            modifier = Modifier.align(Alignment.Start)
        )

        Spacer(Modifier.height(20.dp))

        UpcycleTextField(
            value = email,
            onValueChange = {
                email = it
                if (state.error != null) viewModel.clearError()
            },
            label = "Email",
            keyboardType = KeyboardType.Email,
            isError = state.error != null
        )

        Spacer(Modifier.height(14.dp))

        UpcycleTextField(
            value = password,
            onValueChange = {
                password = it
                if (state.error != null) viewModel.clearError()
            },
            label = "Mot de passe",
            isPassword = true,
            isError = state.error != null
        )

        if (state.error != null) {
            Spacer(Modifier.height(10.dp))
            Text(
                text = state.error!!,
                color = StatusRefused,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.align(Alignment.Start)
            )
        }

        Spacer(Modifier.height(8.dp))

        TextButton(
            onClick = {
                Toast.makeText(
                    context,
                    "Réinitialisez votre mot de passe depuis le site web",
                    Toast.LENGTH_LONG
                ).show()
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Mot de passe oublié ?", color = Primary)
        }

        Spacer(Modifier.height(8.dp))

        UpcycleButton(
            text = "Se connecter",
            onClick = { viewModel.login(email, password) },
            loading = state.loading
        )

        Spacer(Modifier.height(20.dp))

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Pas encore de compte ?",
                style = MaterialTheme.typography.bodyMedium,
                color = TextMuted
            )
            TextButton(onClick = onNavigateToRegister) {
                Text("S'inscrire", color = Primary, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
