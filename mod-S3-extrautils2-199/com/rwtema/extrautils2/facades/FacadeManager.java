// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.facades;

import com.rwtema.extrautils2.network.XUPacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.Multimap;
import com.rwtema.extrautils2.entity.chunkdata.ChunkDataModuleManager;

public class FacadeManager extends ChunkDataModuleManager<Multimap<BlockPos, Facade>>
{
    @Override
    public Multimap<BlockPos, Facade> getCachedBlank() {
        return null;
    }
    
    @Override
    public Multimap<BlockPos, Facade> createBlank() {
        return null;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound base, final Multimap<BlockPos, Facade> blockPosFacadeMultimap) {
    }
    
    @Override
    public Multimap<BlockPos, Facade> readFromNBT(final NBTTagCompound tag) {
        return null;
    }
    
    @Override
    public void writeData(final Multimap<BlockPos, Facade> value, final XUPacketBuffer buffer) {
    }
    
    @Override
    public void readData(final Multimap<BlockPos, Facade> value, final XUPacketBuffer buffer) {
    }
}
