// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.worlddata;

import javax.annotation.Nonnull;

public interface IWorldData
{
    void onServerStopping();
    
    void onServerStoppped();
    
    @Nonnull
    IWorldGridStorageData storageData();
    
    @Nonnull
    IWorldPlayerData playerData();
    
    @Nonnull
    IWorldCompassData compassData();
    
    @Nonnull
    IWorldSpawnData spawnData();
}
