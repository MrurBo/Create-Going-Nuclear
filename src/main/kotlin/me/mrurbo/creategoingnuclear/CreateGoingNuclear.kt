package me.mrurbo.creategoingnuclear

import com.simibubi.create.Create
import com.tterrag.registrate.Registrate
import com.tterrag.registrate.util.entry.RegistryEntry
import me.mrurbo.creategoingnuclear.registry.blocks.ModBlocks
import me.mrurbo.creategoingnuclear.registry.ModCreativeTab
import me.mrurbo.creategoingnuclear.registry.ModRegistrate
import me.mrurbo.creategoingnuclear.registry.blockentities.ModBlockEntities
import me.mrurbo.creategoingnuclear.registry.fluids.ModFluids
import me.mrurbo.creategoingnuclear.registry.items.ModItems
import net.fabricmc.api.ModInitializer
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.world.item.CreativeModeTab
import org.slf4j.Logger
import org.slf4j.LoggerFactory

class CreateGoingNuclear : ModInitializer {

    override fun onInitialize() {
        LOGGER.info(
            "Create addon mod [{}] is loading alongside Create [{}]!",
            NAME,
            Create.VERSION
        )

        // ✅ 1. CREATE REGISTRATE (Fabric-safe timing)
        ModRegistrate.REGISTRATE = Registrate.create(MOD_ID)
//        ModRegistrate.REGISTRATE
        ModRegistrate.REGISTRATE.`object`("main").defaultCreativeTab {
            ModCreativeTab.TAB
        }.register()

//        ModRegistrate.REGISTRATE.generic<CreativeModeTab?, CreativeModeTab?>(
//            "tab",
//            Registries.CREATIVE_MODE_TAB,
//            NonNullSupplier {
//                ModCreativeTab.TAB
//            }
//        ).register()


        LOGGER.info("Registering Blocks and Items")
        ModFluids.register()
        ModBlocks.register()
        ModItems
        ModBlockEntities
        ModRegistrate.REGISTRATE.register()
    }

    companion object {
        lateinit var CREATEIVE_TAB: RegistryEntry<CreativeModeTab>
        const val MOD_ID = "creategoingnuclear"
        const val NAME = "Create: Going Nuclear"
        val LOGGER: Logger = LoggerFactory.getLogger(NAME)
    }
}
