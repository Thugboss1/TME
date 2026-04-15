// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.ItemInventoryAlyzer;

public class ContainerAlyzer extends ContainerItemInventory<ItemInventoryAlyzer>
{
    public ContainerAlyzer(final ItemInventoryAlyzer inventory, final EntityPlayer player) {
        super(inventory, player.field_71071_by, 43, 156);
        final int xPosLeftSlots = 223;
        this.func_75146_a(new SlotFiltered((T)inventory, 0, 223, 8));
        this.func_75146_a(new SlotFiltered((T)inventory, 1, 223, 26));
        this.func_75146_a(new SlotFiltered((T)inventory, 2, 223, 57));
        this.func_75146_a(new SlotFiltered((T)inventory, 3, 223, 75));
        this.func_75146_a(new SlotFiltered((T)inventory, 4, 223, 93));
        this.func_75146_a(new SlotFiltered((T)inventory, 5, 223, 111));
        this.func_75146_a(new SlotFiltered((T)inventory, 6, 223, 129));
    }
}
