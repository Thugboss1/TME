// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.movable;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;

public interface IMovableRegistry
{
    void blacklistBlock(final Block p0);
    
    void whiteListTileEntity(final Class<? extends TileEntity> p0);
    
    boolean askToMove(final TileEntity p0);
    
    void doneMoving(final TileEntity p0);
    
    void addHandler(final IMovableHandler p0);
    
    IMovableHandler getHandler(final TileEntity p0);
    
    IMovableHandler getDefaultHandler();
    
    boolean isBlacklisted(final Block p0);
}
