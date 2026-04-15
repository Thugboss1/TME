// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.schematics;

import net.minecraft.block.state.IBlockState;
import net.minecraft.nbt.NBTTagCompound;

public interface ISchematic
{
    short getWidth();
    
    short getHeight();
    
    short getLength();
    
    int getTileEntitySize();
    
    NBTTagCompound getTileEntity(final int p0);
    
    String getName();
    
    IBlockState getBlockState(final int p0, final int p1, final int p2);
    
    IBlockState getBlockState(final int p0);
    
    NBTTagCompound getNBT();
}
