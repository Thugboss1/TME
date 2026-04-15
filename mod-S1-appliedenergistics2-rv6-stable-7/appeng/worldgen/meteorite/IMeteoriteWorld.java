// 
// Decompiled by Procyon v0.6.0
// 

package appeng.worldgen.meteorite;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;

public interface IMeteoriteWorld
{
    int minX(final int p0);
    
    int minZ(final int p0);
    
    int maxX(final int p0);
    
    int maxZ(final int p0);
    
    boolean isNether();
    
    Block getBlock(final int p0, final int p1, final int p2);
    
    boolean canBlockSeeTheSky(final int p0, final int p1, final int p2);
    
    TileEntity getTileEntity(final int p0, final int p1, final int p2);
    
    World getWorld();
    
    void setBlock(final int p0, final int p1, final int p2, final Block p3);
    
    void setBlock(final int p0, final int p1, final int p2, final IBlockState p3, final int p4);
    
    void done();
    
    IBlockState getBlockState(final int p0, final int p1, final int p2);
}
