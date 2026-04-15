// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder.caster;

import net.minecraft.entity.Entity;
import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;

public interface IBuilderCasterStrengthProvider extends IBuilderCasterCallback
{
    double calculateStrength(final ICustomCasterAugment p0, final FocusWrapper p1, final Entity p2);
    
    default int calculateTintColor(final ICustomCasterAugment augment) {
        return -1;
    }
}
