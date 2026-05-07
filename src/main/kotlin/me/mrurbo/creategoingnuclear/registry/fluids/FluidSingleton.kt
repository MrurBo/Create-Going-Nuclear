package me.mrurbo.creategoingnuclear.registry.fluids

import kotlinx.serialization.Serializable
@Serializable
@Suppress("PropertyName")
data class FluidSingleton(
    val name: String,

    val translucent: Boolean = true,

    val custom: Boolean = false,

    val tint: Int? = 0xBADA55,

    val infinite: Infinite = Infinite(
        placement = false,
        dripstone = true
    ),

    val tick_delay: Int = 5,

    val slope_find_distance: Int = 4,

    val dropoff: Int = 1,

    val sounds: Sounds? = Sounds(
        ambient = "minecraft:block.water.ambient",
        pickup = "minecraft:item.bucket.fill"
    )
) {
    @Serializable
    data class Infinite(

        val placement: Boolean,

        val dripstone: Boolean
    )

    @Serializable
    data class Sounds(
        val ambient: String,

        val pickup: String
    )
}
