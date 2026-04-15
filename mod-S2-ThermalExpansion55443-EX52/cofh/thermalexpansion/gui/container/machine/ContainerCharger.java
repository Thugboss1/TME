// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileCharger;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerCharger extends ContainerTileAugmentable implements ISlotValidator
{
    TileCharger myTile;
    
    public ContainerCharger(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileCharger)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 44, 35));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 80, 35));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 125, 35));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return this.myTile.func_94041_b(0, stack);
    }
}
