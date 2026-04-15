// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.world;

import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.village.Village;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IFaction;

public interface IVampirismVillage
{
    @Nullable
    IFaction getControllingFaction();
    
    @Nonnull
    Village getVillage();
    
    void addOrRenewAggressor(@Nullable final Entity p0);
    
    @Nullable
    IFactionEntity findNearestVillageAggressor(@Nonnull final EntityLivingBase p0);
}
