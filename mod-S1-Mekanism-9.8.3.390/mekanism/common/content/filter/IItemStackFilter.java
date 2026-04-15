// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.filter;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IItemStackFilter extends IFilter
{
    @Nonnull
    ItemStack getItemStack();
    
    void setItemStack(@Nonnull final ItemStack p0);
}
