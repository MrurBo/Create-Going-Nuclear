package me.mrurbo.creategoingnuclear.blockentity

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage


class CryogenicDistillerFluidHandler: SingleFluidStorage() {

    protected override fun getCapacity(variant: FluidVariant?): Long {
        return 8 * FluidConstants.BUCKET
    }

    protected override fun onFinalCommit() {
        // Optional: anything that needs to be done after a successful insertion or extraction. Calling markDirty at the very least is recommended.

    }

    protected override fun canInsert(variant: FluidVariant?): Boolean {
        // Optional: can be used to prevent insertion of some fluid variants.
        return true
    }

    protected override fun canExtract(variant: FluidVariant?): Boolean {
        // Optional: can be used to prevent extraction of some fluid variants.
        return true
    }
}
