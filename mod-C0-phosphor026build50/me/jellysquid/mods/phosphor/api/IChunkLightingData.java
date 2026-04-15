// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.api;

public interface IChunkLightingData
{
    short[] getNeighborLightChecks();
    
    void setNeighborLightChecks(final short[] p0);
    
    boolean isLightInitialized();
    
    void setLightInitialized(final boolean p0);
    
    void setSkylightUpdatedPublic();
}
