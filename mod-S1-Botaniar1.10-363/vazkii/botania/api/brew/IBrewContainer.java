// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.brew;

import net.minecraft.item.ItemStack;

public interface IBrewContainer
{
    ItemStack getItemForBrew(final Brew p0, final ItemStack p1);
    
    int getManaCost(final Brew p0, final ItemStack p1);
}
