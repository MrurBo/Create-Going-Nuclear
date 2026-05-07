package me.mrurbo.creategoingnuclear.registry.fluids

import kotlinx.coroutines.flow.flow
import me.mrurbo.creategoingnuclear.CreateGoingNuclear
import me.mrurbo.creategoingnuclear.registry.ModRegistrate
import net.minecraft.core.BlockPos
import net.minecraft.core.Direction
import net.minecraft.core.Registry
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.resources.ResourceLocation
import net.minecraft.world.item.BucketItem
import net.minecraft.world.item.Item
import net.minecraft.world.item.ItemStack
import net.minecraft.world.level.BlockGetter
import net.minecraft.world.level.Level
import net.minecraft.world.level.LevelAccessor
import net.minecraft.world.level.LevelReader
import net.minecraft.world.level.block.Block
import net.minecraft.world.level.block.Blocks
import net.minecraft.world.level.block.LiquidBlock
import net.minecraft.world.level.block.state.BlockBehaviour
import net.minecraft.world.level.block.state.BlockState
import net.minecraft.world.level.block.state.StateDefinition
import net.minecraft.world.level.material.FlowingFluid
import net.minecraft.world.level.material.FluidState
import java.util.HashMap

abstract class Fluid(
    private val item: () -> Item,
    private val block: () -> Block,
    private val flowing: () -> FlowingFluid,
    private val source: () -> FlowingFluid,
    private val attributes: FluidSingleton
) : FlowingFluid() {

    override fun getBucket(): Item = item()

    override fun createLegacyBlock(state: FluidState): BlockState =
        block().defaultBlockState()
            .setValue(LiquidBlock.LEVEL, getLegacyLevel(state))

    override fun getFlowing(): net.minecraft.world.level.material.Fluid? {
        return flowing()
    }

    override fun getFlowing(level: Int, falling: Boolean): FluidState =
        flowing().defaultFluidState()

    override fun getSource(): net.minecraft.world.level.material.Fluid? {
        return source()
    }

    override fun getSource(falling: Boolean): FluidState? {
        return source().defaultFluidState()
    }


    override fun canBeReplacedWith(
        state: FluidState,
        level: BlockGetter,
        pos: BlockPos,
        fluid: net.minecraft.world.level.material.Fluid,
        direction: Direction
    ): Boolean = false

    override fun getTickDelay(level: LevelReader): Int =
        attributes.tick_delay

    override fun getExplosionResistance(): Float = 100f

    override fun canConvertToSource(level: Level): Boolean =
        attributes.infinite.placement

    override fun beforeDestroyingBlock(level: LevelAccessor, pos: BlockPos, state: BlockState) {
        val blockEntity = if (state.hasBlockEntity()) level.getBlockEntity(pos) else null
        Block.dropResources(state, level, pos, blockEntity)
    }

    override fun getSlopeFindDistance(level: LevelReader): Int = 4

    override fun getDropOff(level: LevelReader): Int =
        attributes.dropoff

    override fun isSame(fluid: net.minecraft.world.level.material.Fluid): Boolean =
        fluid === source() || fluid === flowing()

    companion object {

        class Flowing(data: FluidSingleton) : Fluid(
            { registered[data.name]!!.item() },
            { registered[data.name]!!.block() },
            { registered[data.name]!!.flowing() },
            { registered[data.name]!!.source() },
            data
        ) {
            override fun isSource(state: FluidState): Boolean = false
            override fun getAmount(state: FluidState): Int = state.getValue(LEVEL)

            override fun createFluidStateDefinition(
                builder: StateDefinition.Builder<net.minecraft.world.level.material.Fluid, FluidState>
            ) {
                super.createFluidStateDefinition(builder)
                builder.add(LEVEL)
            }
        }

        class Still(data: FluidSingleton) : Fluid(
            { registered[data.name]!!.item() },
            { registered[data.name]!!.block() },
            { registered[data.name]!!.flowing() },
            { registered[data.name]!!.source() },
            data
        ) {
            override fun isSource(state: FluidState): Boolean = true
            override fun getAmount(state: FluidState): Int = 8
        }

        data class States(
            val source: () -> FlowingFluid,
            val flowing: () -> FlowingFluid,
            val block: () -> Block,
            val item: () -> Item,
            val data: FluidSingleton
        )

        val registered: MutableMap<String, States> = HashMap<String, States>()

        fun register(data: FluidSingleton): MutableMap<String, States>? {
            if (registered.containsKey(data.name)) {
                CreateGoingNuclear.LOGGER.error("Duplicate entry for fluid ${data.name}! Skipping")
                return null
            }

            lateinit var source: FlowingFluid
            lateinit var flowing: FlowingFluid
            lateinit var block: Block
            lateinit var item: Item

            registered.put(data.name,States(
                source = { source },
                flowing = { flowing },
                block = { block },
                item = { item },
                data = data
            ))




            return registered
        }
    }
}
