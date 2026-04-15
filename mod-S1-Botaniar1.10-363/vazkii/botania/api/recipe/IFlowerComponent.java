// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.recipe;

import vazkii.botania.api.item.IPetalApothecary;
import net.minecraft.item.ItemStack;

public interface IFlowerComponent
{
    @Deprecated
    default boolean canFit(final ItemStack stack, final IPetalApothecary apothecary) {
        return true;
    }
    
    int getParticleColor(final ItemStack p0);
}
