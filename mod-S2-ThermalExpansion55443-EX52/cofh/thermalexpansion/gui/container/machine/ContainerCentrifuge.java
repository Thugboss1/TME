// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.thermalexpansion.util.managers.machine.CentrifugeManager;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileCentrifuge;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerCentrifuge extends ContainerTileAugmentable implements ISlotValidator
{
    TileCentrifuge myTile;
    
    public ContainerCentrifuge(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileCentrifuge)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 44, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 107, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 125, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 3, 107, 44));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 4, 125, 44));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        if (this.myTile.augmentMobs()) {
            return CentrifugeManager.recipeExistsMob(stack);
        }
        return CentrifugeManager.recipeExists(stack);
    }
}
