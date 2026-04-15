// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.minions;

import net.minecraft.entity.EntityLivingBase;
import java.util.function.Predicate;

public interface ISaveableMinionHandler<T extends ISaveableMinion>
{
    void addLoadedMinions();
    
    void checkMinions();
    
    int getLeftMinionSlots();
    
    int getMinionCount();
    
    Predicate<EntityLivingBase> getNonMinionSelector();
    
    void killMinions(final boolean p0);
    
    void registerMinion(final T p0, final boolean p1);
    
    void teleportMinionsToLord();
    
    void unregisterMinion(final T p0);
}
