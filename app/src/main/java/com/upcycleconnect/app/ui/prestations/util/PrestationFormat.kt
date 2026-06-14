package com.upcycleconnect.app.ui.prestations.util

fun priceTypeLabel(priceType: String): String = when (priceType.lowercase()) {
    "fixed" -> "Prix fixe"
    "hourly" -> "À l'heure"
    "quote" -> "Sur devis"
    else -> priceType
}

fun formatPrice(price: String?, priceType: String): String {
    if (priceType.equals("quote", ignoreCase = true)) return "Sur devis"
    val amount = price?.trim()?.takeIf { it.isNotEmpty() } ?: return "Sur devis"
    val suffix = if (priceType.equals("hourly", ignoreCase = true)) " / h" else ""
    return "$amount €$suffix"
}
