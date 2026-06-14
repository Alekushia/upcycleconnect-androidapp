package com.upcycleconnect.app.ui.prestations;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.material3.ExperimentalMaterial3Api;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import com.upcycleconnect.app.data.api.Constants;
import com.upcycleconnect.app.data.model.ParticipantDto;
import com.upcycleconnect.app.data.model.PrestationDto;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000J\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a<\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a`\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0003\u001a\u0010\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u000fH\u0003\u001a\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a8\u0006\u001b"}, d2 = {"PrestationDetailScreen", "", "prestationId", "", "onBack", "Lkotlin/Function0;", "onEdit", "Lkotlin/Function1;", "viewModel", "Lcom/upcycleconnect/app/ui/prestations/PrestationDetailViewModel;", "DetailContent", "prestation", "Lcom/upcycleconnect/app/data/model/PrestationDto;", "participants", "", "Lcom/upcycleconnect/app/data/model/ParticipantDto;", "submitting", "", "onSubmit", "onOpenContract", "modifier", "Landroidx/compose/ui/Modifier;", "ParticipantRow", "participant", "formatIsoDate", "", "iso", "app_debug"})
public final class PrestationDetailScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void PrestationDetailScreen(int prestationId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBack, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onEdit, @org.jetbrains.annotations.NotNull()
    com.upcycleconnect.app.ui.prestations.PrestationDetailViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void DetailContent(com.upcycleconnect.app.data.model.PrestationDto prestation, java.util.List<com.upcycleconnect.app.data.model.ParticipantDto> participants, boolean submitting, kotlin.jvm.functions.Function0<kotlin.Unit> onSubmit, kotlin.jvm.functions.Function0<kotlin.Unit> onOpenContract, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> onEdit, androidx.compose.ui.Modifier modifier) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void ParticipantRow(com.upcycleconnect.app.data.model.ParticipantDto participant) {
    }
    
    private static final java.lang.String formatIsoDate(java.lang.String iso) {
        return null;
    }
}