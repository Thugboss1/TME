// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.vampire;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IBloodStats
{
    public static final float LOW_SATURATION = 0.3f;
    public static final float MEDIUM_SATURATION = 0.7f;
    public static final float HIGH_SATURATION = 1.0f;
    
    int getBloodLevel();
    
    int getMaxBlood();
    
    @SideOnly(Side.CLIENT)
    int getPrevBloodLevel();
    
    boolean needsBlood();
}
