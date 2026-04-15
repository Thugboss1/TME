// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.thermalexpansion.block.machine.TileInsolator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerInsolator extends ContainerTileAugmentable
{
    TileInsolator myTile;
    private ISlotValidator lockSlot;
    private ISlotValidator otherSlot;
    
    public ContainerInsolator(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.lockSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerInsolator.this.myTile.lockPrimary) {
                    return InsolatorManager.isItemFertilizer(stack);
                }
                return InsolatorManager.isItemValid(stack);
            }
        };
        this.otherSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerInsolator.this.myTile.lockPrimary) {
                    return !InsolatorManager.isItemFertilizer(stack) && InsolatorManager.isItemValid(stack);
                }
                return InsolatorManager.isItemValid(stack);
            }
        };
        this.myTile = (TileInsolator)tile;
        this.func_75146_a((Slot)new SlotValidated(this.lockSlot, (IInventory)this.myTile, 0, 32, 26));
        this.func_75146_a((Slot)new SlotValidated(this.otherSlot, (IInventory)this.myTile, 1, 56, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 116, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 3, 116, 53));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
}
