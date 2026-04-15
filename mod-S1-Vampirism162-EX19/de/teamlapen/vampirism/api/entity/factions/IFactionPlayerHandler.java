// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.factions;

import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import javax.annotation.Nullable;

public interface IFactionPlayerHandler
{
    boolean canJoin(final IPlayableFaction p0);
    
    boolean canLeaveFaction();
    
    @Nullable
    IPlayableFaction getCurrentFaction();
    
    @Nullable
    IFactionPlayer getCurrentFactionPlayer();
    
    int getCurrentLevel();
    
    int getCurrentLevel(final IPlayableFaction p0);
    
    float getCurrentLevelRelative();
    
    EntityPlayer getPlayer();
    
    boolean isInFaction(final IPlayableFaction p0);
    
    void joinFaction(@Nonnull final IPlayableFaction p0);
    
    boolean onEntityAttacked(final DamageSource p0, final float p1);
    
    boolean setFactionAndLevel(final IPlayableFaction p0, final int p1);
    
    boolean setFactionLevel(@Nonnull final IPlayableFaction p0, final int p1);
}
