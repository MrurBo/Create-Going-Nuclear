package me.mrurbo.creategoingnuclear.blocks

import net.fabricmc.fabric.api.`object`.builder.v1.block.FabricBlockSettings
import net.minecraft.world.level.block.Block

object RawUraniumOre : Block(
    FabricBlockSettings.create()
        .strength(3.0f)
        .requiresCorrectToolForDrops())
{}
