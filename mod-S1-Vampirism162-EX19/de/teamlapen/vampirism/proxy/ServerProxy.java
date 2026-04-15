// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.proxy;

import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;

public class ServerProxy extends CommonProxy
{
    @Override
    public boolean isClientPlayerNull() {
        return false;
    }
    
    @Override
    public boolean isPlayerThePlayer(final EntityPlayer player) {
        return false;
    }
    
    @Override
    public void renderScreenFullColor(final int ticksOn, final int ticksOff, final int color) {
    }
    
    @Nullable
    @Override
    public Entity getMouseOverEntity() {
        return null;
    }
}
