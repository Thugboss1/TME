// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import de.teamlapen.vampirism.api.entity.vampire.IVampire;

public interface IBiteableEntity
{
    boolean canBeBitten(final IVampire p0);
    
    default float getBloodLevelRelative() {
        return 1.0f;
    }
    
    default float getBloodSaturation() {
        return 1.0f;
    }
    
    int onBite(final IVampire p0);
}
