// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data.role;

import noppes.npcs.api.entity.IEntityLivingBase;

public interface IJobSpawner
{
    IEntityLivingBase spawnEntity(final int p0);
    
    void removeAllSpawned();
}
