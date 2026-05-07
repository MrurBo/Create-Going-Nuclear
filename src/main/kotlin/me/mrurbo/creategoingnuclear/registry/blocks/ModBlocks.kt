package me.mrurbo.creategoingnuclear.registry.blocks

import com.tterrag.registrate.util.entry.BlockEntry
import me.mrurbo.creategoingnuclear.blocks.RawUraniumOre
import me.mrurbo.creategoingnuclear.blocks.SulfurOre
import me.mrurbo.creategoingnuclear.blocks.CryogenicDistiller
import me.mrurbo.creategoingnuclear.registry.ModRegistrate
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.state.BlockBehaviour

object ModBlocks {

    lateinit var RAW_URANIUM_ORE: BlockEntry<RawUraniumOre>
    lateinit var SULFUR_ORE: BlockEntry<SulfurOre>
    lateinit var CRYOGENIC_DISTILLER: BlockEntry<CryogenicDistiller>

    fun <T : Block> registerOne(
        key: String,
        blockSupplier: (BlockBehaviour.Properties) -> T
    ): BlockEntry<T> {
        val r = ModRegistrate.REGISTRATE.block(key, blockSupplier)
        r.item().register()

        return r.register()
    }

    fun <T : Block> registerOne(
        key: String,
        block: T
    ): BlockEntry<T> =
        registerOne(key) { _ -> block }

    fun register() {
        RAW_URANIUM_ORE = registerOne("raw_uranium_ore", RawUraniumOre) // object
        SULFUR_ORE      = registerOne("sulfur_ore", SulfurOre)          // object
        CRYOGENIC_DISTILLER= registerOne("cryogenic_distiller", ::CryogenicDistiller)        // class(Properties)
    }
}
