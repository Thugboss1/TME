// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.util;

import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import net.minecraftforge.common.model.animation.IAnimationStateMachine;

public final class AnimationHelper
{
    private AnimationHelper() {
    }
    
    public static boolean transitionSafely(final IAnimationStateMachine asm, final String newState) {
        if (!asm.currentState().equals(newState)) {
            try {
                asm.transition(newState);
                return true;
            }
            catch (final IllegalArgumentException ex) {
                ThaumicAugmentation.getLogger().error("Could not transition ASM from state {} to state {}", (Object)asm.currentState(), (Object)newState);
                return false;
            }
        }
        return false;
    }
}
