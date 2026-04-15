// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.factions;

import net.minecraft.entity.EntityLivingBase;

public interface IFactionEntity
{
    IFaction getFaction();
    
    EntityLivingBase getRepresentingEntity();
}
