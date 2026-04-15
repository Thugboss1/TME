// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.ItemStack;

public interface ILens extends ILensEffect
{
    int getLensColor(final ItemStack p0);
    
    boolean canCombineLenses(final ItemStack p0, final ItemStack p1);
    
    ItemStack getCompositeLens(final ItemStack p0);
    
    ItemStack setCompositeLens(final ItemStack p0, final ItemStack p1);
}
