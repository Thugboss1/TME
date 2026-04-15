// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

@Deprecated
public interface IInternalStorageItem
{
    NonNullList<ItemStack> getContainedItems(final ItemStack p0);
    
    void setContainedItems(final ItemStack p0, final NonNullList<ItemStack> p1);
    
    int getInternalSlots(final ItemStack p0);
}
