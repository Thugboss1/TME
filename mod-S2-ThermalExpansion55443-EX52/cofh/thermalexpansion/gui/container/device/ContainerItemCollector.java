// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileItemCollector;
import cofh.core.gui.slot.ISlotValidator;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerItemCollector extends ContainerTileAugmentable implements ISlotValidator
{
    TileItemCollector myTile;
    
    public ContainerItemCollector(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileItemCollector)tile;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a(new Slot((IInventory)this.myTile, j + i * 3, 62 + j * 18, 17 + i * 18));
            }
        }
    }
    
    public boolean isItemValid(final ItemStack stack) {
        return this.myTile.func_94041_b(0, stack);
    }
}
