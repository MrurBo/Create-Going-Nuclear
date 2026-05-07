package me.mrurbo.creategoingnuclear.blockentity

import com.simibubi.create.content.kinetics.base.KineticBlockEntity
import me.mrurbo.creategoingnuclear.math.abs
import me.mrurbo.creategoingnuclear.math.floor
import me.mrurbo.creategoingnuclear.registry.blockentities.ModBlockEntities
import me.mrurbo.creategoingnuclear.registry.fluids.ModFluids
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
import net.fabricmc.fabric.api.transfer.v1.storage.Storage
import net.fabricmc.fabric.api.transfer.v1.storage.base.SidedStorageBlockEntity
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.material.Fluid
import net.minecraft.world.level.material.Fluids

class CryogenicDistillerBlockEntity(pos: BlockPos, state: BlockState) :
    KineticBlockEntity(ModBlockEntities.CRYOGENIC_DISTILLER_BLOCK_ENTITY.get(), pos, state),
    SidedStorageBlockEntity
{
    val handler = CryogenicDistillerFluidHandler()

    override fun tick() {
        super.tick()

        val tx = Transaction.openOuter()
        handler.insert(FluidVariant.of(ModFluids.LOX_SOURCE), floor(abs(speed).toLong() * 8).toLong(), tx)
        tx.commit()
    }

    override fun getFluidStorage(side: Direction?): Storage<FluidVariant?>? {
        return handler
    }

}
