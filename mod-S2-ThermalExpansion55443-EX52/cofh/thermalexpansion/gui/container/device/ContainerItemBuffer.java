// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.device;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.device.TileItemBuffer;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerItemBuffer extends ContainerTileAugmentable
{
    TileItemBuffer myTile;
    
    public ContainerItemBuffer(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileItemBuffer)tile;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a(new Slot((IInventory)this.myTile, j + i * 3, 62 + j * 18, 17 + i * 18));
            }
        }
    }
}
