package org.akarinext.torcherinoae2.mixins.late;

import org.akarinext.torcherinoae2.IAE2MachineProgress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;

@Pseudo
@SuppressWarnings("UnusedMixin")
@Mixin(targets = "appeng.tile.crafting.TileMolecularAssembler", remap = false)
public abstract class AE2MolecularAssemblerProgress_Mixin implements IAE2MachineProgress {

    @Shadow
    public abstract int getCraftingProgress();

    @Override
    public int torcherinoae2$getProgress() {
        // Stays 0 while the finished output cannot be pushed out (the call resets it every time).
        return this.getCraftingProgress();
    }
}
