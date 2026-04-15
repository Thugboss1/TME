// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter;

import java.util.UUID;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.function.Predicate;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;

@Deprecated
class HunterPlayerDefaultImpl implements IHunterPlayer
{
    public HunterPlayerDefaultImpl() {
        VampirismMod.log.e("HunterPlayerCapability", "Created Default Implementation. THIS SHOULD NOT BE DONE. The default impl does absolutely nothing", new Object[0]);
    }
    
    @Override
    public boolean canLeaveFaction() {
        return false;
    }
    
    @Override
    public IActionHandler<IHunterPlayer> getActionHandler() {
        return null;
    }
    
    @Override
    public IFaction getDisguisedAs() {
        return null;
    }
    
    @Override
    public long getLastComebackCall() {
        return 0L;
    }
    
    @Override
    public int getLevel() {
        return 0;
    }
    
    @Override
    public int getMaxLevel() {
        return 0;
    }
    
    @Override
    public int getMaxMinionCount() {
        return 0;
    }
    
    @Override
    public EntityLivingBase getMinionTarget() {
        return null;
    }
    
    @Override
    public Predicate<Entity> getNonFriendlySelector(final boolean otherFactionPlayers, final boolean ignoreDisguise) {
        return null;
    }
    
    @Override
    public EntityLivingBase getRepresentingEntity() {
        return null;
    }
    
    @Override
    public EntityPlayer getRepresentingPlayer() {
        return null;
    }
    
    @Override
    public ISkillHandler<IHunterPlayer> getSkillHandler() {
        return null;
    }
    
    @Override
    public double getTheDistanceSquared(final Entity e) {
        return 0.0;
    }
    
    @Override
    public UUID getThePersistentID() {
        return null;
    }
    
    @Override
    public boolean isDisguised() {
        return false;
    }
    
    @Override
    public boolean isRemote() {
        return false;
    }
    
    @Override
    public boolean isTheEntityAlive() {
        return false;
    }
    
    @Override
    public void onLevelChanged(final int newLevel, final int oldLevel) {
    }
}
