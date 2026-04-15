// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.gui;

import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.core.gui.ContainerTile;

public class ContainerAlvearySieve extends ContainerTile<TileAlvearySieve>
{
    public ContainerAlvearySieve(final InventoryPlayer player, final TileAlvearySieve tile) {
        super(tile, player, 8, 87);
        final ISlotPickupWatcher crafter = tile.getCrafter();
        this.func_75146_a(new SlotOutput((IInventory)tile, 0, 94, 52).setPickupWatcher(crafter));
        this.func_75146_a(new SlotOutput((IInventory)tile, 1, 115, 39).setPickupWatcher(crafter));
        this.func_75146_a(new SlotOutput((IInventory)tile, 2, 73, 39).setPickupWatcher(crafter));
        this.func_75146_a(new SlotOutput((IInventory)tile, 3, 94, 26).setPickupWatcher(crafter));
        this.func_75146_a(new SlotFiltered((T)tile, 4, 43, 39).setPickupWatcher(crafter));
    }
}
