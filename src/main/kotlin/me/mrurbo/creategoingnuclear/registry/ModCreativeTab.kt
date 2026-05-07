package me.mrurbo.creategoingnuclear.registry

import me.mrurbo.creategoingnuclear.CreateGoingNuclear
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup
import net.minecraft.network.chat.Component
import net.minecraft.world.item.CreativeModeTab
import net.minecraft.world.item.ItemStack
import net.minecraft.world.item.Items

object ModCreativeTab {

    val TAB: CreativeModeTab = FabricItemGroup.builder()
        .title(Component.translatable("itemGroup."+ CreateGoingNuclear.MOD_ID))
        .icon { ItemStack(Items.NETHER_STAR) } // replace later
        .build()
}
