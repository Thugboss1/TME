// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.movable;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;

public interface IMovableHandler
{
    boolean canHandle(final Class<? extends TileEntity> p0, final TileEntity p1);
    
    void moveTile(final TileEntity p0, final World p1, final BlockPos p2);
}
