package com.selectpizza.domain.model

enum class PizzaSize(val label: String) {
    S("S"),
    M("M"),
    L("L"),
    ;

    companion object {
        fun from(label: String): PizzaSize =
            entries.firstOrNull { it.label == label } ?: M
    }
}

data class PizzaVariant(
    val size: PizzaSize,
    val price: Double,
)

data class Pizza(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val variants: List<PizzaVariant>,
    val defaultSize: PizzaSize,
) {
    fun priceFor(size: PizzaSize): Double =
        variants.firstOrNull { it.size == size }?.price
            ?: variants.firstOrNull()?.price
            ?: 0.0
}
