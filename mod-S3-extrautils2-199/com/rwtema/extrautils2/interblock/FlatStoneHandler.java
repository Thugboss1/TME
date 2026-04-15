// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.interblock;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import com.rwtema.extrautils2.entity.chunkdata.ChunkDataModuleManager;

public class FlatStoneHandler extends ChunkDataModuleManager<List<FlatStone>>
{
    @Override
    public List<FlatStone> getCachedBlank() {
        return null;
    }
    
    @Override
    public List<FlatStone> createBlank() {
        return null;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound base, final List<FlatStone> flatStones) {
    }
    
    @Override
    public List<FlatStone> readFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public void writeData(final List<FlatStone> value, final XUPacketBuffer buffer) {
    }
    
    @Override
    public void readData(final List<FlatStone> value, final XUPacketBuffer buffer) {
    }
    
    public class FlatStone
    {
    }
}
