package com.tetris1v1.payments

interface DodoPaymentProvider {
    fun initialize(publishableKey: String)
    fun purchaseSkin(productId: String, onSuccess: () -> Unit, onFailure: (String) -> Unit)
    fun restorePurchases(onRestored: (List<String>) -> Unit)
}

class DodoPaymentManager(private val provider: DodoPaymentProvider) {
    fun purchaseSkin(skinId: String, onSuccess: () -> Unit, onFailure: (String) -> Unit) {
        val productId = when (skinId) {
            "neon" -> "skin_neon_blocks"
            "pastel" -> "skin_pastel_blocks"
            else -> return
        }
        provider.purchaseSkin(productId, onSuccess, onFailure)
    }

    fun restore(onRestored: (List<String>) -> Unit) {
        provider.restorePurchases(onRestored)
    }
}
