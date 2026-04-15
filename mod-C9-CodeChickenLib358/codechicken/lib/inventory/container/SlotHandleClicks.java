// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public abstract class SlotHandleClicks extends Slot
{
    public SlotHandleClicks(final IInventory inv, final int slot, final int x, final int y) {
        super(inv, slot, x, y);
    }
    
    public abstract ItemStack slotClick(final ContainerExtended p0, final EntityPlayer p1, final int p2, final ClickType p3);
}
