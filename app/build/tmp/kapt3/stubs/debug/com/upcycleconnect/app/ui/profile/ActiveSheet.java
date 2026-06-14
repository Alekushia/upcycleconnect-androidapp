package com.upcycleconnect.app.ui.profile;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.material.icons.Icons;
import androidx.compose.runtime.Composable;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import com.upcycleconnect.app.data.api.Constants;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2 = {"Lcom/upcycleconnect/app/ui/profile/ActiveSheet;", "", "<init>", "(Ljava/lang/String;I)V", "None", "Info", "Company", "Email", "Password", "app_debug"})
enum ActiveSheet {
    /*public static final*/ None /* = new None() */,
    /*public static final*/ Info /* = new Info() */,
    /*public static final*/ Company /* = new Company() */,
    /*public static final*/ Email /* = new Email() */,
    /*public static final*/ Password /* = new Password() */;
    
    ActiveSheet() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.upcycleconnect.app.ui.profile.ActiveSheet> getEntries() {
        return null;
    }
}