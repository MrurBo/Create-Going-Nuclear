package me.mrurbo.creategoingnuclear.client

import me.mrurbo.creategoingnuclear.CreateGoingNuclear
import me.mrurbo.creategoingnuclear.registry.fluids.ModFluids
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.level.material.FlowingFluid
import net.minecraft.world.level.material.Fluid

class CreateGoingNuclearClient : ClientModInitializer {
    override fun onInitializeClient() {

        val still = ResourceLocation("creategoingnuclear", "block/lox")
        val flowing = ResourceLocation("creategoingnuclear", "block/lox_flowing")
//        CreateGoingNuclear.LOGGER.info()
        ClientLifecycleEvents.CLIENT_STARTED.register {
//            not(source) { "LOX source fluid not registered yet!" }
            FluidRenderHandlerRegistry.INSTANCE.register(
                ModFluids.LOX_SOURCE,
                ModFluids.LOX_FLOWING,
                SimpleFluidRenderHandler(still, flowing)
            )
        }

    }
}
