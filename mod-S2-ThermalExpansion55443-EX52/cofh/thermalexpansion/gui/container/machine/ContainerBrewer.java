// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.thermalexpansion.util.managers.machine.BrewerManager;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotEnergy;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileBrewer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerBrewer extends ContainerTileAugmentable implements ISlotValidator
{
    TileBrewer myTile;
    
    public ContainerBrewer(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileBrewer)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 80, 34));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return BrewerManager.isItemValid(stack);
    }
}
