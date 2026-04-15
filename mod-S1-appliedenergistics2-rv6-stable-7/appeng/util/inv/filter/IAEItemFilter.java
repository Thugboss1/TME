// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv.filter;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public interface IAEItemFilter
{
    boolean allowExtract(final IItemHandler p0, final int p1, final int p2);
    
    boolean allowInsert(final IItemHandler p0, final int p1, final ItemStack p2);
}
