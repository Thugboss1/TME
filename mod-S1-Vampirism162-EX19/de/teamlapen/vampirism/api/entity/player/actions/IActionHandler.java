// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import javax.annotation.Nonnull;
import java.util.List;

public interface IActionHandler<T extends IActionPlayer>
{
    void deactivateAllActions();
    
    List<IAction> getAvailableActions();
    
    float getPercentageForAction(@Nonnull final IAction p0);
    
    boolean isActionActive(@Nonnull final ILastingAction p0);
    
    boolean isActionActive(final ResourceLocation p0);
    
    boolean isActionUnlocked(final IAction p0);
    
    void relockActions(final Collection<IAction> p0);
    
    void resetTimers();
    
    IAction.PERM toggleAction(final IAction p0);
    
    void unlockActions(final Collection<IAction> p0);
}
