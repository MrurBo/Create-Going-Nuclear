package me.mrurbo.creategoingnuclear.registry.fluids

import com.tterrag.registrate.fabric.SimpleFlowableFluid
import com.tterrag.registrate.util.nullness.NonNullConsumer
import com.tterrag.registrate.util.nullness.NonNullUnaryOperator
import me.mrurbo.creategoingnuclear.CreateGoingNuclear
import me.mrurbo.creategoingnuclear.registry.ModRegistrate
import me.mrurbo.creategoingnuclear.registry.fluids.Fluid.Companion.Flowing
import me.mrurbo.creategoingnuclear.registry.fluids.Fluid.Companion.Still
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.BucketItem
import net.minecraft.world.item.Item
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.LiquidBlock
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.material.FlowingFluid
import net.minecraft.world.level.material.MapColor


object ModFluids {
    val LOX_DATA = FluidSingleton(
        name = "lox",
        dropoff = 2
    )
    val LOX_SOURCE : Fluid = Registry.register(
        BuiltInRegistries.FLUID,
        ResourceLocation(CreateGoingNuclear.MOD_ID, LOX_DATA.name),
        Fluid.Companion.Still(LOX_DATA)
    )
    val LOX_FLOWING : FlowingFluid =  Registry.register(
        BuiltInRegistries.FLUID,
        ResourceLocation(CreateGoingNuclear.MOD_ID, "flowing_${LOX_DATA.name}"),
        Fluid.Companion.Flowing(LOX_DATA)
    )
    lateinit var LOX: Fluid
    fun register() {
        ModRegistrate.REGISTRATE.item("${LOX_DATA.name}_bucket") { BucketItem(LOX_SOURCE, Item.Properties()) }.register()
        LOX = LOX_SOURCE
    }
}
