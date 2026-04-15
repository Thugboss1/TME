// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter;

import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.entity.player.IFactionPlayer;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import de.teamlapen.vampirism.player.LevelAttributeModifier;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.vampirism.util.ScoreboardUtil;
import de.teamlapen.vampirism.items.ItemObsidianArmor;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.Entity;
import java.util.function.Predicate;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.util.REFERENCE;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.player.skills.SkillHandler;
import de.teamlapen.vampirism.player.actions.ActionHandler;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import de.teamlapen.vampirism.player.VampirismPlayer;

public class HunterPlayer extends VampirismPlayer<IHunterPlayer> implements IHunterPlayer
{
    @CapabilityInject(IHunterPlayer.class)
    public static final Capability<IHunterPlayer> CAP;
    private final ActionHandler<IHunterPlayer> actionHandler;
    private final SkillHandler<IHunterPlayer> skillHandler;
    private final HunterPlayerSpecialAttribute specialAttributes;
    
    public static HunterPlayer get(@Nonnull final EntityPlayer player) {
        return (HunterPlayer)player.getCapability((Capability)HunterPlayer.CAP, (EnumFacing)null);
    }
    
    public static void registerCapability() {
        CapabilityManager.INSTANCE.register((Class)IHunterPlayer.class, (Capability.IStorage)new Storage(), (Class)HunterPlayerDefaultImpl.class);
    }
    
    public static ICapabilityProvider createNewCapability(final EntityPlayer player) {
        return (ICapabilityProvider)new ICapabilitySerializable<NBTTagCompound>() {
            IHunterPlayer inst = new HunterPlayer(player);
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                HunterPlayer.CAP.getStorage().readNBT((Capability)HunterPlayer.CAP, (Object)this.inst, (EnumFacing)null, (NBTBase)nbt);
            }
            
            public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                return (T)((capability == HunterPlayer.CAP) ? HunterPlayer.CAP.cast((Object)this.inst) : null);
            }
            
            public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                return HunterPlayer.CAP.equals(capability);
            }
            
            public NBTTagCompound serializeNBT() {
                return (NBTTagCompound)HunterPlayer.CAP.getStorage().writeNBT((Capability)HunterPlayer.CAP, (Object)this.inst, (EnumFacing)null);
            }
        };
    }
    
    public HunterPlayer(final EntityPlayer player) {
        super(player);
        this.actionHandler = new ActionHandler<IHunterPlayer>(this);
        this.skillHandler = new SkillHandler<IHunterPlayer>(this);
        this.specialAttributes = new HunterPlayerSpecialAttribute();
    }
    
    @Override
    public boolean canLeaveFaction() {
        return true;
    }
    
    @Override
    public IActionHandler<IHunterPlayer> getActionHandler() {
        return this.actionHandler;
    }
    
    @Override
    public ResourceLocation getCapKey() {
        return REFERENCE.HUNTER_PLAYER_KEY;
    }
    
    @Override
    public IFaction getDisguisedAs() {
        return this.player.func_70644_a(ModPotions.disguise_as_vampire) ? VReference.VAMPIRE_FACTION : ((IFactionPlayer<IVampirePlayer>)this).getFaction();
    }
    
    @Override
    public int getMaxLevel() {
        return 15;
    }
    
    @Override
    public Predicate<Entity> getNonFriendlySelector(final boolean otherFactionPlayers, final boolean ignoreDisguise) {
        if (otherFactionPlayers) {
            return entity -> true;
        }
        return (Predicate<Entity>)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), ignoreDisguise);
    }
    
    @Override
    public ISkillHandler<IHunterPlayer> getSkillHandler() {
        return this.skillHandler;
    }
    
    public HunterPlayerSpecialAttribute getSpecialAttributes() {
        return this.specialAttributes;
    }
    
    @Override
    public int getTheEntityID() {
        return this.player.func_145782_y();
    }
    
    @Override
    public boolean isDisguised() {
        return this.player.func_70644_a(ModPotions.disguise_as_vampire);
    }
    
    public void loadData(final NBTTagCompound compound) {
        this.actionHandler.loadFromNbt(compound);
        this.skillHandler.loadFromNbt(compound);
    }
    
    @Override
    public void onChangedDimension(final int from, final int to) {
    }
    
    @Override
    public void onDeath(final DamageSource src) {
        this.actionHandler.deactivateAllActions();
    }
    
    @Override
    public boolean onEntityAttacked(final DamageSource src, final float amt) {
        return (DamageSource.field_76370_b.equals(src) || DamageSource.field_76372_a.equals(src)) && ItemObsidianArmor.isFullyEquipped(this.player);
    }
    
    @Override
    public void onJoinWorld() {
        if (this.getLevel() > 0) {
            this.actionHandler.onActionsReactivated();
        }
    }
    
    @Override
    public void onLevelChanged(final int level, final int oldLevel) {
        if (!this.isRemote()) {
            ScoreboardUtil.updateScoreboard(this.player, ScoreboardUtil.HUNTER_LEVEL_CRITERIA, level);
            LevelAttributeModifier.applyModifier(this.player, SharedMonsterAttributes.field_111264_e, "Hunter", this.getLevel(), Balance.hp.STRENGTH_LCAP, Balance.hp.STRENGTH_MAX_MOD, Balance.hp.STRENGTH_TYPE, 2, false);
            if (level > 0) {
                if (!(this.player instanceof EntityPlayerMP) || ((EntityPlayerMP)this.player).field_71135_a != null) {}
                if (oldLevel == 0) {
                    this.skillHandler.enableRootSkill();
                }
            }
            else {
                this.skillHandler.disableAllSkills();
                this.actionHandler.resetTimers();
            }
        }
        else if (level == 0) {
            this.actionHandler.resetTimers();
        }
    }
    
    @Override
    public void onPlayerLoggedIn() {
    }
    
    @Override
    public void onPlayerLoggedOut() {
    }
    
    @Override
    public void onUpdate() {
        this.player.func_130014_f_().field_72984_F.func_76320_a("vampirism_hunterPlayer");
        final int level = this.getLevel();
        if (!this.isRemote()) {
            if (level > 0) {
                boolean sync = false;
                boolean syncToAll = false;
                final NBTTagCompound syncPacket = new NBTTagCompound();
                if (this.actionHandler.updateActions()) {
                    sync = true;
                    syncToAll = true;
                    this.actionHandler.writeUpdateForClient(syncPacket);
                }
                if (this.skillHandler.isDirty()) {
                    sync = true;
                    this.skillHandler.writeUpdateForClient(syncPacket);
                }
                if (sync) {
                    this.sync(syncPacket, syncToAll);
                }
            }
        }
        else if (level > 0) {
            this.actionHandler.updateActions();
        }
        this.player.func_130014_f_().field_72984_F.func_76319_b();
    }
    
    @Override
    public void onUpdatePlayer(final TickEvent.Phase phase) {
    }
    
    public void saveData(final NBTTagCompound compound) {
        this.actionHandler.saveToNbt(compound);
        this.skillHandler.saveToNbt(compound);
    }
    
    @Override
    protected VampirismPlayer copyFromPlayer(final EntityPlayer old) {
        final HunterPlayer oldHunter = get(old);
        final NBTTagCompound nbt = new NBTTagCompound();
        oldHunter.saveData(nbt);
        this.loadData(nbt);
        return oldHunter;
    }
    
    @Override
    protected void loadUpdate(final NBTTagCompound nbt) {
        this.actionHandler.readUpdateFromServer(nbt);
        this.skillHandler.readUpdateFromServer(nbt);
    }
    
    @Override
    protected void writeFullUpdate(final NBTTagCompound nbt) {
        this.actionHandler.writeUpdateForClient(nbt);
        this.skillHandler.writeUpdateForClient(nbt);
    }
    
    static {
        CAP = UtilLib.getNull();
    }
    
    private static class Storage implements Capability.IStorage<IHunterPlayer>
    {
        public void readNBT(final Capability<IHunterPlayer> capability, final IHunterPlayer instance, final EnumFacing side, final NBTBase nbt) {
            ((HunterPlayer)instance).loadData((NBTTagCompound)nbt);
        }
        
        public NBTBase writeNBT(final Capability<IHunterPlayer> capability, final IHunterPlayer instance, final EnumFacing side) {
            final NBTTagCompound nbt = new NBTTagCompound();
            ((HunterPlayer)instance).saveData(nbt);
            return (NBTBase)nbt;
        }
    }
}
