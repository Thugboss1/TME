// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.gui.slot.SlotEnergy;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileRefinery;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerRefinery extends ContainerTileAugmentable
{
    TileRefinery myTile;
    
    public ContainerRefinery(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileRefinery)tile;
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 0, 116, 35));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
}
