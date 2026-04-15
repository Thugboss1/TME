// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui.container.storage;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermalexpansion.block.storage.TileCache;
import cofh.core.gui.container.ContainerTileAugmentable;

public class ContainerCache extends ContainerTileAugmentable
{
    TileCache myTile;
    
    public ContainerCache(final InventoryPlayer inventory, final TileEntity tile) {
        super(inventory, tile);
        this.myTile = (TileCache)tile;
    }
}
