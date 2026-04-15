// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public interface IMinionLord<T extends IMinion>
{
    long getLastComebackCall();
    
    int getMaxMinionCount();
    
    EntityLivingBase getMinionTarget();
    
    EntityLivingBase getRepresentingEntity();
    
    double getTheDistanceSquared(final Entity p0);
    
    UUID getThePersistentID();
    
    boolean isTheEntityAlive();
}
