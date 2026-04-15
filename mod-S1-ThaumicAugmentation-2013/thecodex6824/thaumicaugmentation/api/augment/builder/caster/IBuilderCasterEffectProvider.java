// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder.caster;

import thecodex6824.thaumicaugmentation.api.util.FocusWrapper;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;

public interface IBuilderCasterEffectProvider extends IBuilderCasterCallback
{
    void apply(final ICustomCasterAugment p0, final Entity p1, final ItemStack p2, final FocusWrapper p3, final double p4);
}
