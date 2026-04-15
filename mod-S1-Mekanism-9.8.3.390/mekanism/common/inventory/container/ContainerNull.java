// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class ContainerNull extends ContainerMekanism<TileEntityContainerBlock>
{
    public ContainerNull(final EntityPlayer player, final TileEntityContainerBlock tile) {
        super(tile, (player == null) ? null : player.field_71071_by);
    }
    
    public ContainerNull(final TileEntityContainerBlock tile) {
        this(null, tile);
    }
    
    public ContainerNull() {
        this(null, (TileEntityContainerBlock)null);
    }
    
    @Override
    protected void addSlots() {
    }
    
    @Override
    protected void addInventorySlots(final InventoryPlayer inventory) {
    }
}
