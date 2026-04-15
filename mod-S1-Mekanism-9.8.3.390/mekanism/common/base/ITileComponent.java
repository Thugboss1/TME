// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.api.TileNetworkList;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;

public interface ITileComponent
{
    void tick();
    
    void read(final NBTTagCompound p0);
    
    void read(final ByteBuf p0);
    
    void write(final NBTTagCompound p0);
    
    void write(final TileNetworkList p0);
    
    void invalidate();
}
