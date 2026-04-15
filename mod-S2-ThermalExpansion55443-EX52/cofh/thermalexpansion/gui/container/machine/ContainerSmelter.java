// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import cofh.thermalexpansion.util.managers.machine.SmelterManager;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.thermalexpansion.block.machine.TileSmelter;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerSmelter extends ContainerTileAugmentable
{
    TileSmelter myTile;
    private ISlotValidator lockSlot;
    private ISlotValidator otherSlot;
    
    public ContainerSmelter(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.lockSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerSmelter.this.myTile.lockPrimary) {
                    return SmelterManager.isItemFlux(stack);
                }
                return SmelterManager.isItemValid(stack);
            }
        };
        this.otherSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerSmelter.this.myTile.lockPrimary) {
                    return !SmelterManager.isItemFlux(stack) && SmelterManager.isItemValid(stack);
                }
                return SmelterManager.isItemValid(stack);
            }
        };
        this.myTile = (TileSmelter)tile;
        this.func_75146_a((Slot)new SlotValidated(this.lockSlot, (IInventory)this.myTile, 0, 32, 26));
        this.func_75146_a((Slot)new SlotValidated(this.otherSlot, (IInventory)this.myTile, 1, 56, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 116, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 3, 116, 53));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
}
