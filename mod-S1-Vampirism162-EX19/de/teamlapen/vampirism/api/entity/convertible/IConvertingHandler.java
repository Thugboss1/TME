// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.convertible;

import net.minecraft.entity.EntityCreature;

public interface IConvertingHandler<T extends EntityCreature>
{
    IConvertedCreature<T> createFrom(final T p0);
    
    public interface IDefaultHelper<Q extends EntityCreature>
    {
        void dropConvertedItems(final EntityCreature p0, final Q p1, final boolean p2, final int p3);
        
        double getConvertedDMG(final Q p0);
        
        double getConvertedKnockbackResistance(final Q p0);
        
        double getConvertedMaxHealth(final Q p0);
        
        double getConvertedSpeed(final Q p0);
    }
}
