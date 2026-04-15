// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.gui;

import forestry.core.gui.slots.SlotEmptyLiquidContainerIn;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.factory.tiles.TileBottler;
import forestry.core.gui.ContainerLiquidTanks;

public class ContainerBottler extends ContainerLiquidTanks<TileBottler>
{
    public ContainerBottler(final InventoryPlayer player, final TileBottler tile) {
        super(tile, player, 8, 84);
        this.func_75146_a(new SlotLiquidIn((T)tile, 0, 18, 7));
        this.func_75146_a(new SlotOutput((IInventory)tile, 2, 18, 35).setPickupWatcher(tile));
        this.func_75146_a(new SlotOutput((IInventory)tile, 4, 18, 63));
        this.func_75146_a(new SlotEmptyLiquidContainerIn((T)tile, 1, 142, 7));
        this.func_75146_a(new SlotOutput((IInventory)tile, 3, 142, 35).setPickupWatcher(tile));
        this.func_75146_a(new SlotOutput((IInventory)tile, 5, 142, 63));
    }
}
