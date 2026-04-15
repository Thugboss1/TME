// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import com.rwtema.extrautils2.tile.XUTile;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;

public class DynamicContainerTile extends DynamicContainer
{
    protected final TileEntity tile;
    
    public DynamicContainerTile(final TileEntity tile) {
        this(tile, 0, 0);
    }
    
    public DynamicContainerTile(final TileEntity tile, final int y, final int size) {
        this.tile = tile;
        if (size != 0) {
            this.addWidget(new WidgetTileBackground(tile.func_145831_w(), tile.func_174877_v(), y, size));
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer playerIn) {
        return XUTile.isLoaded(this.tile);
    }
    
    @Override
    public void onSlotChanged(final int index) {
        super.onSlotChanged(index);
        this.tile.func_70296_d();
    }
}
