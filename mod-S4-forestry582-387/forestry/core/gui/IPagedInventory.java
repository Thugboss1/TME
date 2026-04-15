// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public interface IPagedInventory extends IInventory
{
    void flipPage(final EntityPlayer p0, final short p1);
}
