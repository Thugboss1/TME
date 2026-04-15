// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.item;

import net.minecraft.item.ItemStack;
import thaumcraft.api.casters.ICaster;

public interface ITieredCaster extends ICaster
{
    float getCasterVisDiscount(final ItemStack p0);
    
    float getCasterCooldownModifier(final ItemStack p0);
}
