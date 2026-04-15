// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import net.minecraft.util.DamageSource;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;

@Deprecated
class FactionPlayerHandlerDefaultImpl implements IFactionPlayerHandler
{
    public FactionPlayerHandlerDefaultImpl() {
        VampirismMod.log.e("FactionPlayerHandlerCapability", "Created Default Implementation. THIS SHOULD NOT BE DONE. The default impl does absolutely nothing", new Object[0]);
    }
    
    @Override
    public boolean canJoin(final IPlayableFaction faction) {
        return false;
    }
    
    @Override
    public boolean canLeaveFaction() {
        return false;
    }
    
    @Override
    public IPlayableFaction getCurrentFaction() {
        return null;
    }
    
    @Override
    public IFactionPlayer getCurrentFactionPlayer() {
        return null;
    }
    
    @Override
    public int getCurrentLevel() {
        return 0;
    }
    
    @Override
    public int getCurrentLevel(final IPlayableFaction f) {
        return 0;
    }
    
    @Override
    public float getCurrentLevelRelative() {
        return 0.0f;
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return null;
    }
    
    @Override
    public boolean isInFaction(final IPlayableFaction f) {
        return false;
    }
    
    @Override
    public void joinFaction(@Nonnull final IPlayableFaction faction) {
    }
    
    @Override
    public boolean onEntityAttacked(final DamageSource src, final float amt) {
        return false;
    }
    
    @Override
    public boolean setFactionAndLevel(final IPlayableFaction faction, final int level) {
        return false;
    }
    
    @Override
    public boolean setFactionLevel(@Nonnull final IPlayableFaction faction, final int level) {
        return false;
    }
}
