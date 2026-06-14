package com.upcycleconnect.app.navigation

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material.icons.outlined.StoreMallDirectory
import androidx.compose.material.icons.outlined.WorkOutline

object Routes {
    
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val EMAIL_PENDING = "email_pending/{message}"
    fun emailPending(message: String): String =
        "email_pending/${java.net.URLEncoder.encode(message, "UTF-8")}"

    const val MARKETPLACE = "marketplace"
    const val FAVORITES = "favorites"
    const val SUIVIS = "suivis"
    const val PRESTATIONS = "prestations"
    const val PROFILE = "profile"

    const val DEPOSIT_DETAIL = "deposit_detail/{depositId}"
    fun depositDetail(id: Int): String = "deposit_detail/$id"

    const val PURCHASE_DETAIL = "purchase_detail/{purchaseId}"
    fun purchaseDetail(id: Int): String = "purchase_detail/$id"

    const val PRESTATION_DETAIL = "prestation_detail/{prestationId}"
    fun prestationDetail(id: Int): String = "prestation_detail/$id"

    const val CREATE_EDIT_PRESTATION = "create_edit_prestation/{prestationId}"
    fun createEditPrestation(id: Int?): String = "create_edit_prestation/${id ?: -1}"
}

enum class BottomTab(
    val route: String,
    val label: String,
    val icon: ImageVector
) {
    Marketplace(Routes.MARKETPLACE, "Marketplace", Icons.Outlined.StoreMallDirectory),
    Favorites(Routes.FAVORITES, "Favoris", Icons.Outlined.FavoriteBorder),
    Suivis(Routes.SUIVIS, "Suivis", Icons.Outlined.LocalShipping),
    Prestations(Routes.PRESTATIONS, "Prestations", Icons.Outlined.WorkOutline),
    Profile(Routes.PROFILE, "Profil", Icons.Outlined.PersonOutline)
}
