// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.dynamo;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.dynamo.TileDynamoNumismatic;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerDynamoNumismatic extends ContainerTileAugmentable implements ISlotValidator
{
    TileDynamoNumismatic myTile;
    
    public ContainerDynamoNumismatic(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileDynamoNumismatic)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 44, 35));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return this.myTile.func_94041_b(0, stack);
    }
}
