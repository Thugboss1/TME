// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.proxy;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.lib.lib.util.IInitListener;

public interface IProxy extends IInitListener
{
    default float getRenderPartialTick() {
        return 1.0f;
    }
    
    boolean isClientPlayerNull();
    
    @Deprecated
    boolean isPlayerThePlayer(final EntityPlayer p0);
    
    void renderScreenFullColor(final int p0, final int p1, final int p2);
    
    @Nullable
    Entity getMouseOverEntity();
    
    @Nullable
    EntityPlayer getSPPlayer();
}
