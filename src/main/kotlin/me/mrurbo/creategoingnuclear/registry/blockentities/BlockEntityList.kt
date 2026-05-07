package me.mrurbo.creategoingnuclear.registry.blockentities

import me.mrurbo.creategoingnuclear.blockentity.CryogenicDistillerBlockEntity
import me.mrurbo.creategoingnuclear.registry.ModRegistrate
import me.mrurbo.creategoingnuclear.registry.blocks.ModBlocks
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.core.BlockPos
import net.minecraft.world.level.block.state.BlockState

object ModBlockEntities {

    val CRYOGENIC_DISTILLER_BLOCK_ENTITY = ModRegistrate.REGISTRATE
        .blockEntity("test_block_entity") { type: BlockEntityType<CryogenicDistillerBlockEntity>, pos: BlockPos, state: BlockState ->
            CryogenicDistillerBlockEntity(pos, state)
        }
        .validBlocks(ModBlocks.CRYOGENIC_DISTILLER)
        .register()
}
