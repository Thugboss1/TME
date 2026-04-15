// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.thermalexpansion.util.managers.device.FactorizerManager;
import net.minecraft.item.ItemStack;
import cofh.core.gui.slot.SlotRemoveOnly;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileFactorizer;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerFactorizer extends ContainerTileAugmentable implements ISlotValidator
{
    TileFactorizer myTile;
    
    public ContainerFactorizer(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileFactorizer)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 44, 26));
        this.func_75146_a((Slot)new SlotRemoveOnly((IInventory)this.myTile, 1, 116, 26));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return FactorizerManager.recipeExists(stack, this.myTile.recipeMode);
    }
}
