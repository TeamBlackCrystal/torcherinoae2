package org.akarinext.torcherinoae2;

/**
 * Added by mixins to the AE2 machines whose return rate alone cannot tell "made progress" from "stuck", so the
 * acceleration loop can stop when a {@code tickingRequest} call did not move the machine forward.
 * <p>
 * In AE2 rv3-beta-1105-GTNH these machines keep returning a "keep ticking" rate while stuck: the Inscriber returns
 * {@code URGENT} with no power and with a full output slot (and still draws power every call in the latter), the
 * Advanced Inscriber returns {@code URGENT} with no power, and the Molecular Assembler returns {@code FASTER} with no
 * power and {@code IDLE} while its output cannot be pushed out. The Crystal Growth Chamber already returns
 * {@code SLOWER} (no power) / {@code SLEEP} (nothing to grow), so it does not implement this.
 */
public interface IAE2MachineProgress {

    /** Returned while the machine is in a phase that always advances, so the loop must not stop on it. */
    int ALWAYS_ADVANCING = Integer.MIN_VALUE;

    /** The machine's crafting progress, or {@link #ALWAYS_ADVANCING}. */
    int torcherinoae2$getProgress();
}
