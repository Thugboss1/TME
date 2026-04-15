// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.entity;

import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;

public interface IPlayerEventListener
{
    void onChangedDimension(final int p0, final int p1);
    
    void onDeath(final DamageSource p0);
    
    boolean onEntityAttacked(final DamageSource p0, final float p1);
    
    void onJoinWorld();
    
    void onPlayerClone(final EntityPlayer p0, final boolean p1);
    
    void onPlayerLoggedIn();
    
    void onPlayerLoggedOut();
    
    void onUpdate();
    
    void onUpdatePlayer(final TickEvent.Phase p0);
}
