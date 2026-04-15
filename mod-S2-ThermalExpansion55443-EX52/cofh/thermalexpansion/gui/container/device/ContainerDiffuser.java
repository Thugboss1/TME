// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import cofh.thermalexpansion.util.managers.device.DiffuserManager;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileDiffuser;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerDiffuser extends ContainerTileAugmentable implements ISlotValidator
{
    TileDiffuser myTile;
    
    public ContainerDiffuser(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileDiffuser)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 35, 35));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return DiffuserManager.isValidReagent(stack);
    }
}
