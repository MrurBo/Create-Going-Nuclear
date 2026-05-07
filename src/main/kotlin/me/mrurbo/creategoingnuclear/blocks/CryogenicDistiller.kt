package me.mrurbo.creategoingnuclear.blocks

import com.simibubi.create.content.kinetics.base.KineticBlock
import me.mrurbo.creategoingnuclear.blockentity.CryogenicDistillerBlockEntity
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.Level
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.EntityBlock
import net.minecraft.world.level.block.entity.BlockEntity
import net.minecraft.world.level.block.entity.BlockEntityTicker
import net.minecraft.world.level.block.entity.BlockEntityType
import net.minecraft.world.level.block.state.BlockState

class CryogenicDistiller(properties: Properties) :
    KineticBlock(properties), EntityBlock {

    override fun newBlockEntity(pos: BlockPos, state: BlockState): BlockEntity? {
        return CryogenicDistillerBlockEntity(pos, state)
    }


    override fun hasShaftTowards(world: LevelReader?, pos: BlockPos?, state: BlockState?, face: Direction?): Boolean {
        return face == Direction.DOWN
    }


    override fun getRotationAxis(p0: BlockState?): Direction.Axis? {
        return Direction.Axis.Y
    }

    override fun <T : BlockEntity?> getTicker(
        level: Level,
        state: BlockState,
        blockEntityType: BlockEntityType<T?>
    ): BlockEntityTicker<T?>? {
        return if (!level.isClientSide) {
            BlockEntityTicker { lvl, pos, st, be ->
                (be as CryogenicDistillerBlockEntity).tick()
            }
        } else null
    }
}
