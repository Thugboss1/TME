// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import cofh.thermalexpansion.util.managers.machine.EnchanterManager;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.thermalexpansion.block.machine.TileEnchanter;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerEnchanter extends ContainerTileAugmentable
{
    TileEnchanter myTile;
    private ISlotValidator lockSlot;
    private ISlotValidator otherSlot;
    
    public ContainerEnchanter(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.lockSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerEnchanter.this.myTile.lockPrimary) {
                    return EnchanterManager.isItemArcana(stack);
                }
                return EnchanterManager.isItemValid(stack);
            }
        };
        this.otherSlot = (ISlotValidator)new ISlotValidator() {
            public boolean isItemValid(final ItemStack stack) {
                if (ContainerEnchanter.this.myTile.lockPrimary) {
                    return !EnchanterManager.isItemArcana(stack) && EnchanterManager.isItemValid(stack);
                }
                return EnchanterManager.isItemValid(stack);
            }
        };
        this.myTile = (TileEnchanter)tile;
        this.func_75146_a((Slot)new SlotValidated(this.lockSlot, (IInventory)this.myTile, 0, 32, 26));
        this.func_75146_a((Slot)new SlotValidated(this.otherSlot, (IInventory)this.myTile, 1, 56, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 116, 35));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
}
