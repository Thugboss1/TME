// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

public interface ILastingAction<T extends IActionPlayer> extends IAction
{
    default boolean allowReducedCooldown() {
        return this.getDuration(0) <= this.getCooldown();
    }
    
    int getDuration(final int p0);
    
    void onActivatedClient(final T p0);
    
    void onDeactivated(final T p0);
    
    void onReActivated(final T p0);
    
    boolean onUpdate(final T p0);
}
