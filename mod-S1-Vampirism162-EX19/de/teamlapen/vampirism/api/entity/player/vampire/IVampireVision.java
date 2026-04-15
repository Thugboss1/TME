// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.vampire;

public interface IVampireVision
{
    String getUnlocName();
    
    void onActivated(final IVampirePlayer p0);
    
    void onDeactivated(final IVampirePlayer p0);
    
    void onUpdate(final IVampirePlayer p0);
}
