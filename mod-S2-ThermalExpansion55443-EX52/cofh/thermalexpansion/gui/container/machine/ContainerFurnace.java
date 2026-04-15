// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.machine;

import cofh.thermalexpansion.util.managers.machine.FurnaceManager;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotEnergy;
import net.minecraft.inventory.SlotFurnaceOutput;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.machine.TileFurnace;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerFurnace extends ContainerTileAugmentable implements ISlotValidator
{
    TileFurnace myTile;
    
    public ContainerFurnace(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileFurnace)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 53, 26));
        this.func_75146_a((Slot)new SlotFurnaceOutput(inventory.field_70458_d, (IInventory)this.myTile, 1, 116, 35));
        this.func_75146_a((Slot)new SlotEnergy((IInventory)this.myTile, this.myTile.getChargeSlot(), 8, 53));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return (!this.myTile.augmentFood() || FurnaceManager.isFood(stack)) && (!this.myTile.augmentOre() || FurnaceManager.isOre(stack)) && FurnaceManager.recipeExists(stack, this.myTile.augmentPyrolysis());
    }
}
