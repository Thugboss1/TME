// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import cofh.core.gui.slot.SlotValidated;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileChunkLoader;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerChunkLoader extends ContainerTileAugmentable implements ISlotValidator
{
    TileChunkLoader myTile;
    
    public ContainerChunkLoader(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileChunkLoader)tile;
        this.func_75146_a((Slot)new SlotValidated((ISlotValidator)this, (IInventory)this.myTile, 0, 35, 35));
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return stack.func_77973_b().equals(Items.field_151079_bi);
    }
}
