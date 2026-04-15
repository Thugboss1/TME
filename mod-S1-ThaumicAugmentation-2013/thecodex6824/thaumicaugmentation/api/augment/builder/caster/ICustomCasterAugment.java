// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.augment.builder.caster;

import net.minecraft.item.ItemStack;
import thecodex6824.thaumicaugmentation.api.augment.IAugment;

public interface ICustomCasterAugment extends IAugment
{
    void setStrengthProvider(final ItemStack p0);
    
    ItemStack getStrengthProvider();
    
    void setEffectProvider(final ItemStack p0);
    
    ItemStack getEffectProvider();
}
