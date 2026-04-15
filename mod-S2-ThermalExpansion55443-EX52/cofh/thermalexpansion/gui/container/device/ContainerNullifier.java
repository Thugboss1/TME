// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileNullifier;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerNullifier extends ContainerTileAugmentable
{
    TileNullifier myTile;
    
    public ContainerNullifier(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileNullifier)tile;
        this.func_75146_a(new Slot((IInventory)this.myTile, 0, 80, 26));
    }
}
