// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile;

import net.minecraft.entity.Entity;

public interface IMalfunctionable
{
    void causeGeneralMalfunction();
    
    default void causeEntityMalfunction(final Entity entity) {
        this.causeGeneralMalfunction();
    }
}
