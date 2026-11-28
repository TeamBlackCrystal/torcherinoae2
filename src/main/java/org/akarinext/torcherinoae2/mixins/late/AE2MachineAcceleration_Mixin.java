package org.akarinext.torcherinoae2.mixins.late;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

import org.akarinext.torcherinoae2.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

import com.czqwq.Torcherino.api.interfaces.ITileEntityTickAcceleration;

import appeng.api.networking.IGridHost;
import appeng.api.networking.IGridNode;
import appeng.api.networking.ticking.IGridTickable;
import appeng.api.networking.ticking.TickRateModulation;

/**
 * Adds Torcherino acceleration to AE2 processing machines.
 * <p>
 * These machines have no {@code updateEntity()} work ({@code canUpdate()} is false); they are driven by the
 * grid's TickManager through {@link IGridTickable#tickingRequest}. Acceleration therefore calls
 * {@code tickingRequest(node, 1)} once per accelerated tick, so each call consumes the machine's normal
 * per-call AE power — passing a large {@code ticksSinceLastCall} instead would be nearly free speed for the
 * Inscriber, which charges power per call.
 * <p>
 * The loop stops as soon as the machine reports it has no work ({@code SLEEP}) or no power ({@code SLOWER}),
 * so idle machines in range cost almost nothing.
 * <p>
 * Network-facing tiles (interfaces, drives, IO ports …) are intentionally not targeted.
 */
@Pseudo
@SuppressWarnings("UnusedMixin")
@Mixin(
    targets = { "appeng.tile.misc.TileInscriber", "appeng.tile.misc.TileAdvancedInscriber",
        "appeng.tile.misc.TileCrystalGrowthChamber", "appeng.tile.crafting.TileMolecularAssembler" },
    remap = false)
public abstract class AE2MachineAcceleration_Mixin extends TileEntity implements ITileEntityTickAcceleration {

    @Override
    @SuppressWarnings("AddedMixinMembersNamePattern")
    public boolean tickAcceleration(int tickAcceleratedRate) {
        if (!Config.enableAE2Acceleration || this.worldObj == null || this.worldObj.isRemote) return true;

        final Object self = this;
        if (!(self instanceof IGridTickable tickable) || !(self instanceof IGridHost host)) return true;

        final IGridNode node = host.getGridNode(ForgeDirection.UNKNOWN);
        if (node == null) return true;

        for (int i = 0; i < tickAcceleratedRate; i++) {
            final TickRateModulation result = tickable.tickingRequest(node, 1);
            if (result == TickRateModulation.SLEEP || result == TickRateModulation.SLOWER) break;
        }
        return true;
    }
}
