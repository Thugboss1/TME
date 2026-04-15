// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.inventory.watchers;

import net.minecraft.inventory.IInventory;

public interface ISlotChangeWatcher
{
    void onSlotChanged(final IInventory p0, final int p1);
}
