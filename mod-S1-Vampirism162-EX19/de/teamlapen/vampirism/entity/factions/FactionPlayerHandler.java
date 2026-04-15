// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.factions;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.entity.Entity;
import de.teamlapen.lib.HelperLib;
import de.teamlapen.vampirism.util.ScoreboardUtil;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.core.ModAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EntityDamageSource;
import de.teamlapen.vampirism.config.Configs;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Objects;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.vampirism.util.REFERENCE;
import net.minecraftforge.fml.common.eventhandler.Event;
import de.teamlapen.vampirism.util.ModEventFactory;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.lib.lib.network.ISyncable;

public class FactionPlayerHandler implements ISyncable.ISyncableEntityCapabilityInst, IFactionPlayerHandler
{
    @CapabilityInject(IFactionPlayerHandler.class)
    public static final Capability<IFactionPlayerHandler> CAP;
    private static final String TAG = "FactionPlayerHandler";
    private final EntityPlayer player;
    private IPlayableFaction currentFaction;
    private int currentLevel;
    @Nullable
    private ResourceLocation boundAction1;
    @Nullable
    private ResourceLocation boundAction2;
    
    public static FactionPlayerHandler get(final EntityPlayer player) {
        return (FactionPlayerHandler)player.getCapability((Capability)FactionPlayerHandler.CAP, (EnumFacing)null);
    }
    
    public static void registerCapability() {
        CapabilityManager.INSTANCE.register((Class)IFactionPlayerHandler.class, (Capability.IStorage)new Storage(), (Class)FactionPlayerHandlerDefaultImpl.class);
    }
    
    public static ICapabilityProvider createNewCapability(final EntityPlayer player) {
        return (ICapabilityProvider)new ICapabilitySerializable<NBTTagCompound>() {
            final IFactionPlayerHandler inst = new FactionPlayerHandler(player, null);
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                FactionPlayerHandler.CAP.getStorage().readNBT((Capability)FactionPlayerHandler.CAP, (Object)this.inst, (EnumFacing)null, (NBTBase)nbt);
            }
            
            public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                return (T)(FactionPlayerHandler.CAP.equals(capability) ? FactionPlayerHandler.CAP.cast((Object)this.inst) : null);
            }
            
            public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                return FactionPlayerHandler.CAP.equals(capability);
            }
            
            public NBTTagCompound serializeNBT() {
                return (NBTTagCompound)FactionPlayerHandler.CAP.getStorage().writeNBT((Capability)FactionPlayerHandler.CAP, (Object)this.inst, (EnumFacing)null);
            }
        };
    }
    
    private FactionPlayerHandler(final EntityPlayer player) {
        this.currentFaction = null;
        this.currentLevel = 0;
        this.player = player;
    }
    
    @Override
    public boolean canJoin(final IPlayableFaction faction) {
        final Event.Result res = ModEventFactory.fireCanJoinFactionEvent(this, this.currentFaction, faction);
        if (res == Event.Result.DEFAULT) {
            return this.currentFaction == null;
        }
        return res == Event.Result.ALLOW;
    }
    
    @Override
    public boolean canLeaveFaction() {
        return this.currentFaction == null || this.currentFaction.getPlayerCapability(this.player).canLeaveFaction();
    }
    
    public void copyFrom(final EntityPlayer old) {
        final FactionPlayerHandler oldP = get(old);
        this.currentFaction = oldP.currentFaction;
        this.currentLevel = oldP.currentLevel;
        this.boundAction1 = oldP.boundAction1;
        this.boundAction2 = oldP.boundAction2;
        this.notifyFaction(oldP.currentFaction, oldP.currentLevel);
    }
    
    @Nullable
    public ResourceLocation getBoundAction1() {
        return this.boundAction1;
    }
    
    @Nullable
    public ResourceLocation getBoundAction2() {
        return this.boundAction2;
    }
    
    @Override
    public ResourceLocation getCapKey() {
        return REFERENCE.FACTION_PLAYER_HANDLER_KEY;
    }
    
    @Override
    public IPlayableFaction getCurrentFaction() {
        return this.currentFaction;
    }
    
    @Override
    public IFactionPlayer getCurrentFactionPlayer() {
        return (this.currentFaction == null) ? null : this.currentFaction.getPlayerCapability(this.player);
    }
    
    @Override
    public int getCurrentLevel() {
        return this.currentLevel;
    }
    
    @Override
    public int getCurrentLevel(final IPlayableFaction f) {
        return this.isInFaction(f) ? this.currentLevel : 0;
    }
    
    @Override
    public float getCurrentLevelRelative() {
        return (this.currentFaction == null) ? 0.0f : (this.currentLevel / (float)this.currentFaction.getHighestReachableLevel());
    }
    
    @Override
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    @Override
    public int getTheEntityID() {
        return this.player.func_145782_y();
    }
    
    @Override
    public boolean isInFaction(@Nullable final IPlayableFaction f) {
        return Objects.equals(this.currentFaction, f);
    }
    
    @Override
    public void joinFaction(@Nonnull final IPlayableFaction faction) {
        if (this.canJoin(faction)) {
            this.setFactionAndLevel(faction, 1);
        }
    }
    
    @Override
    public void loadUpdateFromNBT(final NBTTagCompound nbt) {
        final IPlayableFaction old = this.currentFaction;
        final int oldLevel = this.currentLevel;
        final String f = nbt.func_74779_i("faction");
        if ("null".equals(f)) {
            this.currentFaction = null;
            this.currentLevel = 0;
        }
        else {
            this.currentFaction = this.getFactionFromKey(new ResourceLocation(f));
            if (this.currentFaction == null) {
                VampirismMod.log.e("FactionPlayerHandler", "Cannot find faction %s on client. You have to register factions on both sides!", f);
                this.currentLevel = 0;
            }
            else {
                this.currentLevel = nbt.func_74762_e("level");
            }
        }
        if (nbt.func_74764_b("bound1")) {
            this.setBoundAction1(new ResourceLocation(nbt.func_74779_i("bound1")), false);
        }
        if (nbt.func_74764_b("bound2")) {
            this.setBoundAction2(new ResourceLocation(nbt.func_74779_i("bound2")), false);
        }
        this.notifyFaction(old, oldLevel);
    }
    
    @Override
    public boolean onEntityAttacked(final DamageSource src, final float amt) {
        if (Configs.pvp_only_between_factions && src instanceof EntityDamageSource && src.func_76346_g() instanceof EntityPlayer) {
            final FactionPlayerHandler other = get((EntityPlayer)src.func_76346_g());
            return this.currentFaction == null || !this.currentFaction.equals(other.currentFaction);
        }
        return true;
    }
    
    public void setBoundAction1(@Nullable final ResourceLocation boundAction1, final boolean sync) {
        this.boundAction1 = boundAction1;
        if (sync) {
            this.sync(false);
        }
    }
    
    public void setBoundAction2(@Nullable final ResourceLocation boundAction2, final boolean sync) {
        this.boundAction2 = boundAction2;
        if (sync) {
            this.sync(false);
        }
    }
    
    @Override
    public boolean setFactionAndLevel(final IPlayableFaction faction, final int level) {
        final IPlayableFaction old = this.currentFaction;
        final int oldLevel = this.currentLevel;
        if (this.currentFaction != null && (!this.currentFaction.equals(faction) || level == 0) && !this.currentFaction.getPlayerCapability(this.player).canLeaveFaction()) {
            VampirismMod.log.i("FactionPlayerHandler", "You cannot leave faction %s, it is prevented by respective mod", this.currentFaction.getKey());
            return false;
        }
        if (faction != null && (level < 0 || level > faction.getHighestReachableLevel())) {
            VampirismMod.log.w("FactionPlayerHandler", "Level %d in faction %s cannot be reached", level, faction.getKey());
            return false;
        }
        if (ModEventFactory.fireChangeLevelOrFactionEvent(this, old, oldLevel, faction, (faction == null) ? 0 : level)) {
            VampirismMod.log.d("FactionPlayerHandler", "Faction or Level change event canceled", new Object[0]);
            return false;
        }
        if (faction == null) {
            this.currentFaction = null;
            this.currentLevel = 0;
        }
        else {
            this.currentFaction = faction;
            this.currentLevel = level;
        }
        if (this.currentFaction == null) {
            this.currentLevel = 0;
        }
        else if (this.currentLevel == 0) {
            this.currentFaction = null;
        }
        this.notifyFaction(old, oldLevel);
        this.sync(!Objects.equals(old, this.currentFaction));
        if (this.player instanceof EntityPlayerMP) {
            ModAdvancements.TRIGGER_FACTION.trigger((EntityPlayerMP)this.player, this.currentFaction, this.currentLevel);
        }
        return true;
    }
    
    @Override
    public boolean setFactionLevel(@Nonnull final IPlayableFaction faction, final int level) {
        return faction.equals(this.currentFaction) && this.setFactionAndLevel(faction, level);
    }
    
    @Override
    public void writeFullUpdateToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("faction", (this.currentFaction == null) ? "null" : this.currentFaction.getKey().toString());
        nbt.func_74768_a("level", this.currentLevel);
        if (this.getBoundAction1() != null) {
            nbt.func_74778_a("bound1", this.getBoundAction1().toString());
        }
        if (this.getBoundAction2() != null) {
            nbt.func_74778_a("bound2", this.getBoundAction2().toString());
        }
    }
    
    private IPlayableFaction getFactionFromKey(final ResourceLocation key) {
        for (final IPlayableFaction p : VampirismAPI.factionRegistry().getPlayableFactions()) {
            if (p.getKey().equals((Object)key)) {
                return p;
            }
        }
        return null;
    }
    
    private void loadNBTData(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("faction")) {
            this.currentFaction = this.getFactionFromKey(new ResourceLocation(nbt.func_74779_i("faction")));
            if (this.currentFaction == null) {
                VampirismMod.log.w("FactionPlayerHandler", "Could not find faction %s. Did mods change?", nbt.func_74779_i("faction"));
            }
            else {
                this.currentLevel = nbt.func_74762_e("level");
                this.notifyFaction(null, 0);
            }
        }
        if (nbt.func_74764_b("bound1")) {
            this.setBoundAction1(new ResourceLocation(nbt.func_74779_i("bound1")), false);
        }
        if (nbt.func_74764_b("bound2")) {
            this.setBoundAction2(new ResourceLocation(nbt.func_74779_i("bound2")), false);
        }
    }
    
    private void notifyFaction(final IPlayableFaction oldFaction, final int oldLevel) {
        if (oldFaction != null && !oldFaction.equals(this.currentFaction)) {
            VampirismMod.log.d("FactionPlayerHandler", "Leaving faction %s", oldFaction.getKey());
            oldFaction.getPlayerCapability(this.player).onLevelChanged(0, oldLevel);
        }
        if (this.currentFaction != null) {
            VampirismMod.log.d("FactionPlayerHandler", "Changing to %s %d", this.currentFaction, this.currentLevel);
            this.currentFaction.getPlayerCapability(this.player).onLevelChanged(this.currentLevel, Objects.equals(oldFaction, this.currentFaction) ? oldLevel : 0);
        }
        if (!Objects.equals(this.currentFaction, oldFaction)) {
            this.onChangedFaction();
        }
        ScoreboardUtil.updateScoreboard(this.player, ScoreboardUtil.FACTION_CRITERIA, (this.currentFaction == null) ? 0 : this.currentFaction.getKey().hashCode());
    }
    
    private void onChangedFaction() {
        this.player.refreshDisplayName();
    }
    
    private void saveNBTData(final NBTTagCompound nbt) {
        if (this.currentFaction != null) {
            nbt.func_74778_a("faction", this.currentFaction.getKey().toString());
            nbt.func_74768_a("level", this.currentLevel);
        }
        if (this.getBoundAction1() != null) {
            nbt.func_74778_a("bound1", this.getBoundAction1().toString());
        }
        if (this.getBoundAction2() != null) {
            nbt.func_74778_a("bound2", this.getBoundAction2().toString());
        }
    }
    
    private void sync(final boolean all) {
        HelperLib.sync(this, (Entity)this.player, all);
    }
    
    static {
        CAP = UtilLib.getNull();
    }
    
    private static class Storage implements Capability.IStorage<IFactionPlayerHandler>
    {
        public void readNBT(final Capability<IFactionPlayerHandler> capability, final IFactionPlayerHandler instance, final EnumFacing side, final NBTBase nbt) {
            ((FactionPlayerHandler)instance).loadNBTData((NBTTagCompound)nbt);
        }
        
        public NBTBase writeNBT(final Capability<IFactionPlayerHandler> capability, final IFactionPlayerHandler instance, final EnumFacing side) {
            final NBTTagCompound nbt = new NBTTagCompound();
            ((FactionPlayerHandler)instance).saveNBTData(nbt);
            return (NBTBase)nbt;
        }
    }
}
