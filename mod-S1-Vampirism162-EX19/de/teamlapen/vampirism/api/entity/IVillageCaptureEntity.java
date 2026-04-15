// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import de.teamlapen.vampirism.api.world.IVampirismVillage;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public interface IVillageCaptureEntity extends IFactionEntity
{
    void attackVillage(final AxisAlignedBB p0);
    
    void defendVillage(final AxisAlignedBB p0);
    
    @Nullable
    AxisAlignedBB getTargetVillageArea();
    
    boolean isAttackingVillage();
    
    void stopVillageAttackDefense();
    
    @Nullable
    IVampirismVillage getCurrentFriendlyVillage();
}
