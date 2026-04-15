// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.hunter;

import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;

public interface IAdvancedHunter extends IHunterMob, IAdjustableLevel
{
    int getHunterType();
    
    @Nullable
    String getTextureName();
    
    boolean isLookingForHome();
    
    void setCampArea(final AxisAlignedBB p0);
}
