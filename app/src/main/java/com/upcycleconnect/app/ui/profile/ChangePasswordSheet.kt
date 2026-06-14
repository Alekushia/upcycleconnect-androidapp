package com.upcycleconnect.app.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.upcycleconnect.app.ui.components.UpcycleButton
import com.upcycleconnect.app.ui.components.UpcycleTextField
import com.upcycleconnect.app.ui.theme.StatusRefused
import com.upcycleconnect.app.ui.theme.SurfaceColor
import com.upcycleconnect.app.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChangePasswordSheet(
    saving: Boolean,
    onDismiss: () -> Unit,
    onSave: (current: String, new: String) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var current by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirm by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = SurfaceColor
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                "Changer le mot de passe",
                style = MaterialTheme.typography.headlineSmall,
                color = TextPrimary
            )
            UpcycleTextField(
                value = current,
                onValueChange = { current = it; error = null },
                label = "Mot de passe actuel",
                isPassword = true
            )
            UpcycleTextField(
                value = newPassword,
                onValueChange = { newPassword = it; error = null },
                label = "Nouveau mot de passe",
                isPassword = true
            )
            UpcycleTextField(
                value = confirm,
                onValueChange = { confirm = it; error = null },
                label = "Confirmer le nouveau mot de passe",
                isPassword = true
            )
            if (error != null) {
                Text(error!!, color = StatusRefused, style = MaterialTheme.typography.bodySmall)
            }
            Spacer(Modifier.height(4.dp))
            UpcycleButton(
                text = "Modifier le mot de passe",
                loading = saving,
                onClick = {
                    when {
                        current.isBlank() -> error = "Veuillez saisir votre mot de passe actuel."
                        newPassword.length < 8 -> error = "Le nouveau mot de passe doit contenir au moins 8 caractères."
                        newPassword != confirm -> error = "Les mots de passe ne correspondent pas."
                        else -> onSave(current, newPassword)
                    }
                }
            )
        }
    }
}
