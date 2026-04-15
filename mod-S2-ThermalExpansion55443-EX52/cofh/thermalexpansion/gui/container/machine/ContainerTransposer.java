// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.core.util.helpers.FluidHelper;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotEnergy;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileTransposer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerTransposer extends ContainerTileAugmentable implements ISlotValidator
{
    TileTransposer myTile;
    
    public ContainerTransposer(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileTransposer)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 44, 19));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 80, 19));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 2, 80, 49));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return TransposerManager.isItemValid(stack) || FluidHelper.isFluidHandler(stack);
    }
}
