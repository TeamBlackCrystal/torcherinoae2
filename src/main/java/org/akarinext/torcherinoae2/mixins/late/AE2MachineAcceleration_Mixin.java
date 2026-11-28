package org.akarinext.torcherinoae2.mixins.late;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.util.ForgeDirection;

import org.akarinext.torcherinoae2.Config;
import org.akarinext.torcherinoae2.IAE2MachineProgress;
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
 * The loop stops at the first call that does not move the machine forward, so machines with no work, no power
 * or a blocked output are not driven over and over:
 * <ul>
 * <li>the machine returns {@code SLEEP} (no work) or {@code SLOWER} (the Crystal Growth Chamber with no power);</li>
 * <li>or its progress ({@link IAE2MachineProgress}) did not change — the Inscriber and Advanced Inscriber with no
 * power, the Inscriber with a full output slot, and the Molecular Assembler with no power or an output it cannot
 * push out. These keep returning {@code URGENT} / {@code FASTER} / {@code IDLE}, so the return value alone is
 * not enough.</li>
 * </ul>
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

        final IAE2MachineProgress progress = self instanceof IAE2MachineProgress p ? p : null;
        for (int i = 0; i < tickAcceleratedRate; i++) {
            final int before = progress == null ? 0 : progress.torcherinoae2$getProgress();
            final TickRateModulation result = tickable.tickingRequest(node, 1);
            if (result == TickRateModulation.SLEEP || result == TickRateModulation.SLOWER) break;
            if (progress != null) {
                final int after = progress.torcherinoae2$getProgress();
                if (after != IAE2MachineProgress.ALWAYS_ADVANCING && after == before) break;
            }
        }
        return true;
    }
}
