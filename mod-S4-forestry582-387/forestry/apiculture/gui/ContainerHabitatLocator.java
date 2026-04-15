// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.EntityPlayer;
import forestry.apiculture.inventory.ItemInventoryHabitatLocator;
import forestry.core.gui.ContainerItemInventory;

public class ContainerHabitatLocator extends ContainerItemInventory<ItemInventoryHabitatLocator>
{
    public ContainerHabitatLocator(final EntityPlayer player, final ItemInventoryHabitatLocator inventory) {
        super(inventory, player.field_71071_by, 8, 102);
        this.func_75146_a(new SlotFiltered((T)inventory, 2, 152, 8));
        this.func_75146_a(new SlotFiltered((T)inventory, 0, 152, 32));
        this.func_75146_a(new SlotOutput((IInventory)inventory, 1, 152, 75));
    }
}
