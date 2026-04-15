// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.villages;

import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import javax.annotation.Nonnull;
import net.minecraft.village.Village;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.world.IVampirismVillage;

public class VampirismVillageDefaultImpl implements IVampirismVillage
{
    @Nullable
    @Override
    public IFaction getControllingFaction() {
        return null;
    }
    
    @Nonnull
    @Override
    public Village getVillage() {
        return null;
    }
    
    @Override
    public void addOrRenewAggressor(@Nullable final Entity entity) {
    }
    
    @Nullable
    @Override
    public IFactionEntity findNearestVillageAggressor(@Nonnull final EntityLivingBase entity) {
        return null;
    }
}
