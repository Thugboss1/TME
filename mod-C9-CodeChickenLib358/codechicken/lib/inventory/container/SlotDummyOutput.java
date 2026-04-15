// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.inventory.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.ClickType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;

public class SlotDummyOutput extends SlotHandleClicks
{
    public SlotDummyOutput(final IInventory inv, final int slot, final int x, final int y) {
        super(inv, slot, x, y);
    }
    
    @Override
    public ItemStack slotClick(final ContainerExtended container, final EntityPlayer player, final int button, final ClickType clickType) {
        return ItemStack.field_190927_a;
    }
}
