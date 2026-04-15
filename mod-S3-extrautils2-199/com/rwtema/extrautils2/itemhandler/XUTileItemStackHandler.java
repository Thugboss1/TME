// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import javax.annotation.OverridingMethodsMustInvokeSuper;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraftforge.items.ItemStackHandler;

public class XUTileItemStackHandler extends ItemStackHandler implements IItemHandlerUpdate
{
    final XUTile tile;
    
    public XUTileItemStackHandler(final int size, final XUTile tile) {
        super(size);
        this.tile = tile;
    }
    
    public XUTileItemStackHandler(final XUTile tile) {
        this.tile = tile;
    }
    
    @OverridingMethodsMustInvokeSuper
    protected void onContentsChanged(final int slot) {
        this.tile.func_70296_d();
    }
    
    public void onChange(final int index) {
        this.onContentsChanged(index);
    }
}
