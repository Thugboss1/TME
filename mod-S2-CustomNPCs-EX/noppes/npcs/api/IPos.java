// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api;

import net.minecraft.util.math.BlockPos;

public interface IPos
{
    int getX();
    
    int getY();
    
    int getZ();
    
    IPos up();
    
    IPos up(final int p0);
    
    IPos down();
    
    IPos down(final int p0);
    
    IPos north();
    
    IPos north(final int p0);
    
    IPos east();
    
    IPos east(final int p0);
    
    IPos south();
    
    IPos south(final int p0);
    
    IPos west();
    
    IPos west(final int p0);
    
    IPos add(final int p0, final int p1, final int p2);
    
    IPos add(final IPos p0);
    
    IPos subtract(final int p0, final int p1, final int p2);
    
    IPos subtract(final IPos p0);
    
    double[] normalize();
    
    BlockPos getMCBlockPos();
    
    IPos offset(final int p0);
    
    IPos offset(final int p0, final int p1);
    
    double distanceTo(final IPos p0);
}
