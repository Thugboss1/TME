// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.item;

import net.minecraft.item.ItemStack;

public interface IColorableItem extends INBTCopyIngredient
{
    void applyColor(final ItemStack p0, final int p1, final int p2);
    
    void removeColor(final ItemStack p0);
}
