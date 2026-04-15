// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity.chunkdata;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.Chunk;

public abstract class ChunkDataModuleManager<T>
{
    public abstract T getCachedBlank();
    
    public abstract T createBlank();
    
    public boolean onUpdate(final Chunk chunk, final T t) {
        return false;
    }
    
    public abstract void writeToNBT(final NBTTagCompound p0, final T p1);
    
    public abstract T readFromNBT(final NBTTagCompound p0);
    
    public abstract void writeData(final T p0, final XUPacketBuffer p1);
    
    public abstract void readData(final T p0, final XUPacketBuffer p1);
    
    @SideOnly(Side.CLIENT)
    public void clientTick(final Chunk chunk, final T t) {
    }
}
