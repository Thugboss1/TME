// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.block;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;
import noppes.npcs.api.INbt;
import noppes.npcs.api.IWorld;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.IContainer;
import noppes.npcs.api.IPos;

public interface IBlock
{
    int getX();
    
    int getY();
    
    int getZ();
    
    IPos getPos();
    
    int getMetadata();
    
    void setMetadata(final int p0);
    
    String getName();
    
    void remove();
    
    boolean isRemoved();
    
    boolean isAir();
    
    IBlock setBlock(final String p0);
    
    IBlock setBlock(final IBlock p0);
    
    boolean hasTileEntity();
    
    boolean isContainer();
    
    IContainer getContainer();
    
    IData getTempdata();
    
    IData getStoreddata();
    
    IWorld getWorld();
    
    INbt getTileEntityNBT();
    
    void setTileEntityNBT(final INbt p0);
    
    TileEntity getMCTileEntity();
    
    Block getMCBlock();
    
    void blockEvent(final int p0, final int p1);
    
    String getDisplayName();
    
    IBlockState getMCBlockState();
    
    void interact(final int p0);
}
