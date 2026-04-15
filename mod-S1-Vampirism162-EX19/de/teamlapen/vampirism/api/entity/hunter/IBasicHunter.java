// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.hunter;

import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.entity.IVillageCaptureEntity;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;

public interface IBasicHunter extends IHunterMob, IAdjustableLevel, IVillageCaptureEntity
{
    boolean isLookingForHome();
    
    void makeCampHunter(final AxisAlignedBB p0);
    
    void makeNormalHunter();
    
    void makeVillageHunter(final AxisAlignedBB p0);
}
