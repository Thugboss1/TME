// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.tiles;

import net.minecraft.item.ItemStack;

public interface IFilterSlotDelegate
{
    boolean canSlotAccept(final int p0, final ItemStack p1);
    
    boolean isLocked(final int p0);
}
