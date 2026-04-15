// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.item.ItemStack;

public interface ICompositableLens extends ILens
{
    int getProps(final ItemStack p0);
    
    boolean isCombinable(final ItemStack p0);
}
