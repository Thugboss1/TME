// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.gui.container.ICustomInventory;
import cofh.core.gui.slot.SlotCustomInventory;
import cofh.core.gui.slot.SlotEnergy;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TilePrecipitator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerPrecipitator extends ContainerTileAugmentable
{
    TilePrecipitator myTile;
    
    public ContainerPrecipitator(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TilePrecipitator)tile;
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 0, 134, 26));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
        this.func_75146_a((Slot)new SlotCustomInventory((ICustomInventory)this.myTile, 0, (IInventory)null, 0, 89, 53, false));
    }
}
