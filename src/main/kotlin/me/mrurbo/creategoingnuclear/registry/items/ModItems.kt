package me.mrurbo.creategoingnuclear.registry.items

import me.mrurbo.creategoingnuclear.items.*
import me.mrurbo.creategoingnuclear.registry.ModRegistrate

object ModItems {
    final val CRUSHED_SULFUR = ModRegistrate.REGISTRATE.item("crushed_sulfur") { CrushedSulfur } .register()
    final val CRUSHED_URANIUM = ModRegistrate.REGISTRATE.item("crushed_uranium") { CrushedUranium } .register()
    final val RAW_SULFUR = ModRegistrate.REGISTRATE.item("raw_sulfur") { RawSulfur } .register()
    final val RAW_URANIUM = ModRegistrate.REGISTRATE.item("raw_uranium") { RawUranium } .register()
}
