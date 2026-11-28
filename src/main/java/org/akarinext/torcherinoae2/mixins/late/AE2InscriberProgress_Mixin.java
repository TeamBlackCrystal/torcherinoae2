package org.akarinext.torcherinoae2.mixins.late;

import org.akarinext.torcherinoae2.IAE2MachineProgress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

@Pseudo
@SuppressWarnings("UnusedMixin")
@Mixin(targets = "appeng.tile.misc.TileInscriber", remap = false)
public abstract class AE2InscriberProgress_Mixin implements IAE2MachineProgress {

    @Shadow
    public abstract boolean isSmash();

    @Shadow
    public abstract int getProcessingTime();

    @Override
    public int torcherinoae2$getProgress() {
        // The press animation advances its own step counter while processingTime stays at the maximum.
        return this.isSmash() ? ALWAYS_ADVANCING : this.getProcessingTime();
    }
}
