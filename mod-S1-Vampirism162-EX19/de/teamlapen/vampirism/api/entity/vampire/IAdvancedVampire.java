// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.vampire;

import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;

public interface IAdvancedVampire extends IVampireMob, IAdjustableLevel
{
    void decreaseFollowerCount();
    
    int getEyeType();
    
    int getFollowingCount();
    
    int getMaxFollowerCount();
    
    @Nullable
    String getTextureName();
    
    boolean increaseFollowerCount();
}
