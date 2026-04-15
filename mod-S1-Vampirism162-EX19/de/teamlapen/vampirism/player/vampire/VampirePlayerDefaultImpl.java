// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import java.util.UUID;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import java.util.function.Predicate;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.entity.player.vampire.IBloodStats;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;

@Deprecated
class VampirePlayerDefaultImpl implements IVampirePlayer
{
    public VampirePlayerDefaultImpl() {
        VampirismMod.log.e("VampirePlayerCapability", "Created Default Implementation. THIS SHOULD NOT BE DONE. The default impl does absolutely nothing", new Object[0]);
    }
    
    @Override
    public void activateVision(@Nullable final IVampireVision vision) {
    }
    
    @Override
    public float calculateFireDamage(final float amount) {
        return amount;
    }
    
    @Override
    public boolean canBeBitten(final IVampire biter) {
        return false;
    }
    
    @Override
    public boolean canLeaveFaction() {
        return false;
    }
    
    @Override
    public BITE_TYPE determineBiteType(final EntityLivingBase entity) {
        return null;
    }
    
    @Override
    public boolean doesResistGarlic(final EnumStrength strength) {
        return false;
    }
    
    @Override
    public void drinkBlood(final int amt, final float saturationMod, final boolean useRemaining) {
    }
    
    @Override
    public IActionHandler<IVampirePlayer> getActionHandler() {
        return null;
    }
    
    @Nullable
    @Override
    public IVampireVision getActiveVision() {
        return null;
    }
    
    @Override
    public int getBloodLevel() {
        return 0;
    }
    
    @Override
    public float getBloodSaturation() {
        return 0.0f;
    }
    
    @Override
    public IBloodStats getBloodStats() {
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
    public ISkillHandler<IVampirePlayer> getSkillHandler() {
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
    public int getTicksInSun() {
        return 0;
    }
    
    @Override
    public boolean isAutoFillEnabled() {
        return false;
    }
    
    @Override
    public boolean isDisguised() {
        return false;
    }
    
    @Nonnull
    @Override
    public EnumStrength isGettingGarlicDamage() {
        return EnumStrength.NONE;
    }
    
    @Nonnull
    @Override
    public EnumStrength isGettingGarlicDamage(final boolean forcerefresh) {
        return EnumStrength.NONE;
    }
    
    @Override
    public boolean isGettingSundamage(final boolean forcerefresh) {
        return false;
    }
    
    @Override
    public boolean isIgnoringSundamage() {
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
    public boolean isVampireLord() {
        return false;
    }
    
    @Override
    public int onBite(final IVampire biter) {
        return 0;
    }
    
    @Override
    public void onLevelChanged(final int newLevel, final int oldLevel) {
    }
    
    @Override
    public EntityPlayer.SleepResult trySleep(final BlockPos pos) {
        return null;
    }
    
    @Override
    public void unUnlockVision(@Nonnull final IVampireVision vision) {
    }
    
    @Override
    public void unlockVision(@Nonnull final IVampireVision vision) {
    }
    
    @Override
    public boolean useBlood(final int amt, final boolean allowPartial) {
        return false;
    }
    
    @Override
    public void wakeUpPlayer(final boolean immediately, final boolean updateWorldFlag, final boolean setSpawn) {
    }
    
    @Override
    public boolean wantsBlood() {
        return false;
    }
}
