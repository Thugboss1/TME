// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.vampire;

import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumParticleTypes;
import de.teamlapen.vampirism.fluids.BloodHelper;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import net.minecraftforge.fluids.FluidStack;
import de.teamlapen.vampirism.core.ModFluids;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.items.ItemHunterCoat;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraft.network.play.server.SPacketAnimation;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketUseBed;
import de.teamlapen.vampirism.util.DaySleepHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.EntityMob;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import de.teamlapen.vampirism.player.vampire.actions.BatVampireAction;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import de.teamlapen.vampirism.network.InputEventPacket;
import de.teamlapen.vampirism.entity.DamageHandler;
import net.minecraft.world.IBlockAccess;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.potion.VampireNightVisionEffect;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttribute;
import de.teamlapen.vampirism.util.ScoreboardUtil;
import net.minecraftforge.fml.common.Loader;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.advancements.VampireActionTrigger;
import de.teamlapen.vampirism.core.ModAdvancements;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.IProjectile;
import net.minecraft.util.DamageSource;
import de.teamlapen.vampirism.potion.PotionSanguinare;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillHandler;
import java.util.function.Predicate;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.util.REFERENCE;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.vampire.IBloodStats;
import de.teamlapen.vampirism.api.entity.player.actions.IActionHandler;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.util.Helper;
import de.teamlapen.vampirism.util.Permissions;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.IBiteableEntity;
import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import de.teamlapen.vampirism.player.LevelAttributeModifier;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.core.ModPotions;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import de.teamlapen.vampirism.api.entity.player.actions.ILastingAction;
import de.teamlapen.vampirism.player.vampire.actions.VampireActions;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.math.BlockPos;
import java.util.Objects;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.util.GeneralRegistryImpl;
import javax.annotation.Nullable;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import java.lang.reflect.Method;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVision;
import java.util.List;
import de.teamlapen.vampirism.api.EnumStrength;
import de.teamlapen.vampirism.player.skills.SkillHandler;
import de.teamlapen.vampirism.player.actions.ActionHandler;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.player.VampirismPlayer;

public class VampirePlayer extends VampirismPlayer<IVampirePlayer> implements IVampirePlayer
{
    @CapabilityInject(IVampirePlayer.class)
    public static final Capability<IVampirePlayer> CAP;
    private static final String TAG = "VampirePlayer";
    private static final String KEY_EYE = "eye_type";
    private static final String KEY_FANGS = "fang_type";
    private static final String KEY_GLOWING_EYES = "glowing_eyes";
    private static final String KEY_SPAWN_BITE_PARTICLE = "bite_particle";
    private static final String KEY_VISION = "vision";
    private static final String KEY_VICTIM_ID = "feed_victim";
    private final BloodStats bloodStats;
    private final ActionHandler<IVampirePlayer> actionHandler;
    private final SkillHandler<IVampirePlayer> skillHandler;
    private final VampirePlayerSpecialAttributes specialAttributes;
    private boolean sundamage_cache;
    private EnumStrength garlic_cache;
    private int eyeType;
    private int fangType;
    private boolean glowingEyes;
    private int ticksInSun;
    private boolean sleepingInCoffin;
    private int sleepTimer;
    private boolean wasDead;
    private List<IVampireVision> unlockedVisions;
    private IVampireVision activatedVision;
    private Method reflectionMethodSetSize;
    private int feed_victim;
    private BITE_TYPE feed_victim_bite_type;
    private int feedBiteTickCounter;
    
    public static VampirePlayer get(final EntityPlayer player) {
        return (VampirePlayer)player.getCapability((Capability)VampirePlayer.CAP, (EnumFacing)null);
    }
    
    public static void registerCapability() {
        CapabilityManager.INSTANCE.register((Class)IVampirePlayer.class, (Capability.IStorage)new Storage(), (Class)VampirePlayerDefaultImpl.class);
    }
    
    public static ICapabilityProvider createNewCapability(final EntityPlayer player) {
        return (ICapabilityProvider)new ICapabilitySerializable<NBTTagCompound>() {
            final IVampirePlayer inst = new VampirePlayer(player);
            
            public void deserializeNBT(final NBTTagCompound nbt) {
                VampirePlayer.CAP.getStorage().readNBT((Capability)VampirePlayer.CAP, (Object)this.inst, (EnumFacing)null, (NBTBase)nbt);
            }
            
            public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
                return (T)(VampirePlayer.CAP.equals(capability) ? VampirePlayer.CAP.cast((Object)this.inst) : null);
            }
            
            public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
                return VampirePlayer.CAP.equals(capability);
            }
            
            public NBTTagCompound serializeNBT() {
                return (NBTTagCompound)VampirePlayer.CAP.getStorage().writeNBT((Capability)VampirePlayer.CAP, (Object)this.inst, (EnumFacing)null);
            }
        };
    }
    
    public VampirePlayer(final EntityPlayer player) {
        super(player);
        this.specialAttributes = new VampirePlayerSpecialAttributes();
        this.sundamage_cache = false;
        this.garlic_cache = EnumStrength.NONE;
        this.eyeType = 0;
        this.fangType = 0;
        this.glowingEyes = true;
        this.ticksInSun = 0;
        this.sleepingInCoffin = false;
        this.sleepTimer = 0;
        this.wasDead = false;
        this.unlockedVisions = new ArrayList<IVampireVision>();
        this.activatedVision = null;
        this.reflectionMethodSetSize = null;
        this.feed_victim = -1;
        this.feedBiteTickCounter = 0;
        this.applyEntityAttributes();
        this.bloodStats = new BloodStats(player);
        this.actionHandler = new ActionHandler<IVampirePlayer>(this);
        this.skillHandler = new SkillHandler<IVampirePlayer>(this);
    }
    
    @Override
    public void activateVision(@Nullable final IVampireVision vision) {
        if (vision != null && !this.isRemote() && ((GeneralRegistryImpl)VampirismAPI.vampireVisionRegistry()).getIdOfVision(vision) == -1) {
            throw new IllegalArgumentException("You have to register the vision first: " + vision);
        }
        if (!Objects.equals(this.activatedVision, vision)) {
            if (this.activatedVision != null) {
                this.activatedVision.onDeactivated(this);
            }
            if ((this.activatedVision = vision) != null) {
                vision.onActivated(this);
            }
            if (!this.isRemote()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("vision", (this.activatedVision == null) ? -1 : ((GeneralRegistryImpl)VampirismAPI.vampireVisionRegistry()).getIdOfVision(this.activatedVision));
                this.sync(nbt, false);
            }
        }
    }
    
    public void addExhaustion(final float p_71020_1_) {
        if (!this.player.field_71075_bZ.field_75102_a && this.getLevel() > 0 && !this.isRemote()) {
            this.bloodStats.addExhaustion(p_71020_1_);
        }
    }
    
    public void biteBlock(final BlockPos pos) {
        if (this.player.func_175149_v()) {
            VampirismMod.log.w("VampirePlayer", "Player can't bite in spectator mode", new Object[0]);
            return;
        }
        final double dist = this.player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e() + 1.0;
        if (this.player.func_174818_b(pos) > dist * dist) {
            VampirismMod.log.w("VampirePlayer", "Block sent by client is not in reach" + pos, new Object[0]);
        }
        else {
            this.biteBlock(pos, this.player.field_70170_p.func_180495_p(pos), this.player.field_70170_p.func_175625_s(pos));
        }
    }
    
    public void biteEntity(final int entityId) {
        final Entity e = this.player.func_130014_f_().func_73045_a(entityId);
        if (this.player.func_175149_v()) {
            VampirismMod.log.w("VampirePlayer", "Player can't bite in spectator mode", new Object[0]);
            return;
        }
        if (this.getActionHandler().isActionActive(VampireActions.bat)) {
            VampirismMod.log.w("VampirePlayer", "Cannot bite in bat mode", new Object[0]);
            return;
        }
        if (e instanceof EntityLivingBase) {
            if (e.func_70032_d((Entity)this.player) <= this.player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e() + 1.0) {
                this.feed_victim_bite_type = this.determineBiteType((EntityLivingBase)e);
                if (this.feed_victim_bite_type == BITE_TYPE.ATTACK || this.feed_victim_bite_type == BITE_TYPE.ATTACK_HUNTER || this.feed_victim_bite_type == BITE_TYPE.HUNTER_CREATURE) {
                    this.biteAttack((EntityLivingBase)e, this.feed_victim_bite_type == BITE_TYPE.ATTACK_HUNTER);
                }
                else {
                    if (this.feed_victim_bite_type == BITE_TYPE.NONE) {
                        return;
                    }
                    if (this.feed_victim == -1) {
                        this.feedBiteTickCounter = 0;
                    }
                    this.feed_victim = e.func_145782_y();
                    ((EntityLivingBase)e).func_70690_d(new PotionEffect(MobEffects.field_76421_d, 20, 7, false, false));
                    this.player.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 25, 4, false, false));
                    final NBTTagCompound nbt = new NBTTagCompound();
                    nbt.func_74768_a("feed_victim", this.feed_victim);
                    this.sync(nbt, true);
                }
            }
            else {
                VampirismMod.log.w("VampirePlayer", "Entity sent by client is not in reach " + entityId, new Object[0]);
            }
        }
    }
    
    @Override
    public float calculateFireDamage(final float amount) {
        float protectionMod = 1.0f;
        final PotionEffect protection = this.player.func_70660_b(ModPotions.fire_protection);
        if (protection != null) {
            protectionMod = 1.0f / (2.0f + protection.func_76458_c());
        }
        return amount * protectionMod * (float)LevelAttributeModifier.calculateModifierValue(this.getLevel(), Balance.vp.FIRE_VULNERABILITY_LCAP, Balance.vp.FIRE_VULNERABILITY_MAX_MOD, Balance.vp.FIRE_VULNERABILITY_TYPE);
    }
    
    @Override
    public boolean canBeBitten(final IVampire biter) {
        return !this.player.func_175149_v() && !this.player.func_184812_l_();
    }
    
    @Override
    public boolean canLeaveFaction() {
        return true;
    }
    
    @Override
    public BITE_TYPE determineBiteType(final EntityLivingBase entity) {
        if (this.player.func_184585_cz()) {
            return BITE_TYPE.NONE;
        }
        if (entity instanceof IBiteableEntity && ((IBiteableEntity)entity).canBeBitten(this)) {
            return BITE_TYPE.SUCK_BLOOD;
        }
        if (entity instanceof EntityCreature) {
            if (ExtendedCreature.get((EntityCreature)entity).canBeBitten(this)) {
                if (ExtendedCreature.get((EntityCreature)entity).hasPoisonousBlood()) {
                    return BITE_TYPE.HUNTER_CREATURE;
                }
                return BITE_TYPE.SUCK_BLOOD_CREATURE;
            }
        }
        else if (entity instanceof EntityPlayer) {
            if (((EntityPlayer)entity).field_71075_bZ.field_75098_d || !Permissions.isPvpEnabled(this.player)) {
                return BITE_TYPE.NONE;
            }
            final boolean hunter = Helper.isHunter((Entity)this.player);
            if (!UtilLib.canReallySee(entity, (EntityLivingBase)this.player, false) && get((EntityPlayer)entity).canBeBitten(this)) {
                return hunter ? BITE_TYPE.SUCK_BLOOD_HUNTER_PLAYER : BITE_TYPE.SUCK_BLOOD_PLAYER;
            }
            return hunter ? BITE_TYPE.ATTACK_HUNTER : BITE_TYPE.ATTACK;
        }
        return BITE_TYPE.ATTACK;
    }
    
    @Override
    public boolean doesResistGarlic(final EnumStrength strength) {
        return false;
    }
    
    @Override
    public void drinkBlood(final int amt, final float saturationMod, final boolean useRemaining) {
        final int left = this.bloodStats.addBlood(amt, saturationMod);
        if (useRemaining && left > 0) {
            this.handleSpareBlood(left);
        }
    }
    
    public void endFeeding(final boolean sync) {
        if (this.feed_victim != -1) {
            this.feed_victim = -1;
        }
        this.feed_victim_bite_type = null;
        this.player.func_184589_d(MobEffects.field_76421_d);
        if (sync) {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74768_a("feed_victim", this.feed_victim);
            this.sync(nbt, true);
        }
    }
    
    @Override
    public IActionHandler<IVampirePlayer> getActionHandler() {
        return this.actionHandler;
    }
    
    @Nullable
    @Override
    public IVampireVision getActiveVision() {
        return this.activatedVision;
    }
    
    @Override
    public int getBloodLevel() {
        return this.bloodStats.getBloodLevel();
    }
    
    @Override
    public float getBloodLevelRelative() {
        if (this.getLevel() == 0) {
            return this.player.func_71024_bL().func_75116_a() / 20.0f;
        }
        return this.bloodStats.getBloodLevel() / (float)this.bloodStats.getMaxBlood();
    }
    
    @Override
    public float getBloodSaturation() {
        return (float)Balance.vp.PLAYER_BLOOD_SATURATION;
    }
    
    @Override
    public IBloodStats getBloodStats() {
        return this.bloodStats;
    }
    
    @Override
    public ResourceLocation getCapKey() {
        return REFERENCE.VAMPIRE_PLAYER_KEY;
    }
    
    @Nullable
    @Override
    public IFaction getDisguisedAs() {
        return this.isDisguised() ? this.specialAttributes.disguisedAs : this.getFaction();
    }
    
    public int getEyeType() {
        return this.eyeType;
    }
    
    public int getFangType() {
        return this.fangType;
    }
    
    public boolean getGlowingEyes() {
        return this.glowingEyes;
    }
    
    public void setGlowingEyes(final boolean value) {
        if (value != this.glowingEyes) {
            this.glowingEyes = value;
            if (!this.isRemote()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74757_a("glowing_eyes", this.glowingEyes);
                this.sync(nbt, true);
            }
        }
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
    public ISkillHandler<IVampirePlayer> getSkillHandler() {
        return this.skillHandler;
    }
    
    public VampirePlayerSpecialAttributes getSpecialAttributes() {
        return this.specialAttributes;
    }
    
    @Override
    public int getTicksInSun() {
        return this.ticksInSun;
    }
    
    @Override
    public boolean isAutoFillEnabled() {
        return false;
    }
    
    @Override
    public boolean isDisguised() {
        return this.specialAttributes.disguised;
    }
    
    @Nonnull
    @Override
    public EnumStrength isGettingGarlicDamage(final boolean forcerefresh) {
        if (forcerefresh) {
            this.garlic_cache = Helper.getGarlicStrength((Entity)this.player);
        }
        return this.garlic_cache;
    }
    
    @Override
    public boolean isGettingSundamage(final boolean forcerefresh) {
        if (forcerefresh) {
            this.sundamage_cache = Helper.gettingSundamge((EntityLivingBase)this.player);
        }
        return this.sundamage_cache;
    }
    
    @Override
    public boolean isAdvancedBiter() {
        return this.specialAttributes.advanced_biter;
    }
    
    @Override
    public boolean isIgnoringSundamage() {
        return false;
    }
    
    public boolean isPlayerFullyAsleep() {
        return this.sleepingInCoffin && this.sleepTimer >= 100;
    }
    
    public boolean isPlayerSleeping() {
        return this.sleepingInCoffin;
    }
    
    @Override
    public boolean isVampireLord() {
        return false;
    }
    
    public void loadData(final NBTTagCompound nbt) {
        this.bloodStats.readNBT(nbt);
        this.eyeType = nbt.func_74762_e("eye_type");
        this.fangType = nbt.func_74762_e("fang_type");
        this.glowingEyes = (!nbt.func_74764_b("glowing_eyes") || nbt.func_74767_n("glowing_eyes"));
        this.actionHandler.loadFromNbt(nbt);
        this.skillHandler.loadFromNbt(nbt);
    }
    
    @Override
    public int onBite(final IVampire biter) {
        final float perc = (biter instanceof IVampirePlayer) ? 0.2f : 0.08f;
        if (this.getLevel() == 0) {
            final int amt = this.player.func_71024_bL().func_75116_a();
            final int sucked = (int)Math.ceil(amt * perc);
            this.player.func_71024_bL().func_75114_a(amt - sucked);
            this.player.func_71020_j(1000.0f);
            if (!this.player.func_70644_a(ModPotions.sanguinare) && Helper.canTurnPlayer(biter, this.player) && Helper.canBecomeVampire(this.player) && !this.player.func_184812_l_()) {
                PotionSanguinare.addRandom((EntityLivingBase)this.player, true);
            }
            return sucked;
        }
        final int amt = this.getBloodStats().getBloodLevel();
        final int sucked = (int)Math.ceil(amt * perc);
        this.bloodStats.removeBlood(sucked, true);
        this.sync(this.bloodStats.writeUpdate(new NBTTagCompound()), true);
        return sucked;
    }
    
    @Override
    public void onChangedDimension(final int from, final int to) {
    }
    
    @Override
    public void onDeath(final DamageSource src) {
        if (this.actionHandler.isActionActive(VampireActions.bat) && src.func_76364_f() instanceof IProjectile && this.player instanceof EntityPlayerMP) {
            ModAdvancements.TRIGGER_VAMPIRE_ACTION.trigger((EntityPlayerMP)this.player, VampireActionTrigger.Action.SNIPED_IN_BAT);
        }
        this.actionHandler.deactivateAllActions();
        this.wasDead = true;
    }
    
    @Override
    public boolean onEntityAttacked(final DamageSource src, final float amt) {
        if (this.isPlayerSleeping()) {
            this.wakeUpPlayer(true, true, false);
        }
        if (this.getLevel() > 0) {
            if (DamageSource.field_76370_b.equals(src)) {
                this.player.func_70097_a(VReference.VAMPIRE_ON_FIRE, this.calculateFireDamage(amt));
                return true;
            }
            if (DamageSource.field_76372_a.equals(src) || DamageSource.field_76371_c.equals(src)) {
                this.player.func_70097_a(VReference.VAMPIRE_IN_FIRE, this.calculateFireDamage(amt));
                return true;
            }
        }
        if (this.getSpecialAttributes().half_invulnerable && amt >= this.getRepresentingEntity().func_110138_aP() * Balance.vpa.HALFINVULNERABLE_THRESHOLD && amt < 10000.0f) {
            if (this.useBlood(Balance.vpa.HALFINVULNERABLE_BLOOD_COSTS, false)) {
                return true;
            }
            this.actionHandler.toggleAction(VampireActions.half_invulnerable);
        }
        this.endFeeding(true);
        return false;
    }
    
    @Override
    public void onJoinWorld() {
        if (this.getLevel() > 0) {
            this.actionHandler.onActionsReactivated();
            this.ticksInSun = 0;
            if (this.wasDead) {
                if (Loader.isModLoaded("sponge")) {
                    final int level = this.getLevel();
                    this.onLevelChanged(level, level);
                }
                this.player.func_70690_d(new PotionEffect(ModPotions.sunscreen, 400, 4, true, false));
                this.player.func_70606_j(this.player.func_110138_aP());
                this.bloodStats.setBloodLevel(this.bloodStats.getMaxBlood());
            }
        }
    }
    
    @Override
    public void onLevelChanged(final int newLevel, final int oldLevel) {
        if (!this.isRemote()) {
            ScoreboardUtil.updateScoreboard(this.player, ScoreboardUtil.VAMPIRE_LEVEL_CRITERIA, newLevel);
            this.checkAttributes(VReference.bloodExhaustion);
            LevelAttributeModifier.applyModifier(this.player, SharedMonsterAttributes.field_111263_d, "Vampire", this.getLevel(), Balance.vp.SPEED_LCAP, Balance.vp.SPEED_MAX_MOD, Balance.vp.SPEED_TYPE, 2, false);
            LevelAttributeModifier.applyModifier(this.player, SharedMonsterAttributes.field_111264_e, "Vampire", this.getLevel(), Balance.vp.STRENGTH_LCAP, Balance.vp.STRENGTH_MAX_MOD, Balance.vp.STRENGTH_TYPE, 2, false);
            LevelAttributeModifier.applyModifier(this.player, SharedMonsterAttributes.field_111267_a, "Vampire", this.getLevel(), Balance.vp.HEALTH_LCAP, Balance.vp.HEALTH_MAX_MOD, Balance.vp.HEALTH_TYPE, 0, true);
            if (this.player.func_110143_aJ() > this.player.func_110138_aP()) {
                this.player.func_70606_j(this.player.func_110138_aP());
            }
            LevelAttributeModifier.applyModifier(this.player, VReference.bloodExhaustion, "Vampire", this.getLevel(), this.getMaxLevel(), Balance.vp.EXHAUSTION_MAX_MOD, Balance.vp.EXHAUSTION_TYPE, 2, false);
            if (newLevel > 13) {
                this.bloodStats.setMaxBlood(40);
            }
            else if (newLevel > 9) {
                this.bloodStats.setMaxBlood(34);
            }
            else if (newLevel > 6) {
                this.bloodStats.setMaxBlood(30);
            }
            else if (newLevel > 3) {
                this.bloodStats.setMaxBlood(26);
            }
            else {
                this.bloodStats.setMaxBlood(20);
            }
            if (newLevel > 0) {
                if (oldLevel == 0) {
                    this.skillHandler.enableRootSkill();
                }
            }
            else {
                this.actionHandler.resetTimers();
                this.skillHandler.disableAllSkills();
            }
        }
        else if (oldLevel == 0) {
            if (this.player.func_70644_a(MobEffects.field_76439_r)) {
                this.player.func_184589_d(MobEffects.field_76439_r);
            }
        }
        else if (newLevel == 0) {
            if (this.player.func_70660_b(MobEffects.field_76439_r) instanceof VampireNightVisionEffect) {
                this.player.func_184589_d(MobEffects.field_76439_r);
            }
            this.actionHandler.resetTimers();
        }
    }
    
    @Override
    public void onPlayerLoggedIn() {
        if (this.getLevel() > 0 && FMLCommonHandler.instance().getSide().isServer()) {
            this.player.func_70690_d(new PotionEffect(ModPotions.sunscreen, 200, 4, true, false));
        }
    }
    
    @Override
    public void onPlayerLoggedOut() {
        this.endFeeding(false);
    }
    
    public void onSanguinareFinished() {
        if (Helper.canBecomeVampire(this.player) && !this.isRemote()) {
            final FactionPlayerHandler handler = FactionPlayerHandler.get(this.player);
            handler.joinFaction(this.getFaction());
            this.player.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 300));
        }
    }
    
    @Override
    public void onUpdate() {
        this.player.func_130014_f_().field_72984_F.func_76320_a("vampirism_vampirePlayer");
        final int level = this.getLevel();
        if (level > 0) {
            if (this.player.field_70173_aa % 8 == 0) {
                this.isGettingSundamage(true);
            }
            if (this.player.field_70173_aa % 40 == 0) {
                this.isGettingGarlicDamage(true);
            }
        }
        else {
            this.sundamage_cache = false;
            this.garlic_cache = EnumStrength.NONE;
        }
        if (this.isPlayerSleeping()) {
            this.player.field_70145_X = true;
            final EntityPlayer player = this.player;
            final EntityPlayer player2 = this.player;
            final EntityPlayer player3 = this.player;
            final double field_70159_w = 0.0;
            player3.field_70179_y = field_70159_w;
            player2.field_70181_x = field_70159_w;
            player.field_70159_w = field_70159_w;
            ++this.sleepTimer;
            if (this.sleepTimer > 100) {
                this.sleepTimer = 100;
            }
            if (!this.player.func_130014_f_().field_72995_K) {
                final IBlockState state = this.player.func_130014_f_().func_180495_p(this.player.field_71081_bT);
                final boolean bed = state.func_177230_c().isBed(state, (IBlockAccess)this.player.func_130014_f_(), this.player.field_71081_bT, (Entity)this.player);
                if (!bed) {
                    this.wakeUpPlayer(true, true, false);
                }
                else if (!this.player.func_130014_f_().func_72935_r()) {
                    this.wakeUpPlayer(false, true, true);
                }
            }
        }
        else if (this.sleepTimer > 0) {
            ++this.sleepTimer;
            if (this.sleepTimer >= 110) {
                this.sleepTimer = 0;
            }
        }
        if (this.activatedVision != null) {
            this.activatedVision.onUpdate(this);
        }
        if (!this.isRemote()) {
            if (level > 0) {
                boolean sync = false;
                boolean syncToAll = false;
                final NBTTagCompound syncPacket = new NBTTagCompound();
                if (this.isGettingSundamage()) {
                    this.handleSunDamage(false);
                }
                else if (this.ticksInSun > 0) {
                    --this.ticksInSun;
                }
                if (this.isGettingGarlicDamage() != EnumStrength.NONE) {
                    DamageHandler.affectVampireGarlicAmbient(this, this.isGettingGarlicDamage(), this.player.field_70173_aa);
                }
                if (this.player.func_70089_S() && this.player.func_70090_H()) {
                    this.player.func_70050_g(300);
                    if (this.player.field_70173_aa % 16 == 4 && !this.getSpecialAttributes().waterResistance) {
                        this.player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 80, (int)(this.getLevel() / (float)this.getMaxLevel() * 3.0f)));
                    }
                }
                if (this.player.field_70173_aa % 9 == 3 && this.player.func_70644_a(MobEffects.field_76426_n)) {
                    final PotionEffect fireResistance = this.player.func_70660_b(MobEffects.field_76426_n);
                    this.player.func_70690_d(new PotionEffect(ModPotions.fire_protection, fireResistance.func_76459_b(), fireResistance.func_76458_c()));
                    this.player.func_184589_d(MobEffects.field_76426_n);
                }
                if (this.player.field_70173_aa % 9 == 3 && this.player.func_70644_a(MobEffects.field_76438_s)) {
                    final PotionEffect hunterEffect = this.player.func_70660_b(MobEffects.field_76438_s);
                    this.player.func_70690_d(new PotionEffect(ModPotions.thirst, hunterEffect.func_76459_b(), hunterEffect.func_76458_c()));
                    this.player.func_184589_d(MobEffects.field_76438_s);
                }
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
                if (this.feed_victim != -1 && this.feedBiteTickCounter++ >= 20) {
                    this.updateFeeding();
                    this.feedBiteTickCounter = 0;
                }
            }
            else {
                this.ticksInSun = 0;
            }
        }
        else {
            if (level > 0) {
                this.actionHandler.updateActions();
                if (this.isGettingSundamage()) {
                    this.handleSunDamage(true);
                }
                else if (this.ticksInSun > 0) {
                    --this.ticksInSun;
                }
            }
            else {
                this.ticksInSun = 0;
            }
            if (this.feed_victim != -1 && this.feedBiteTickCounter++ >= 5) {
                final Entity e = VampirismMod.proxy.getMouseOverEntity();
                if (e == null || e.func_145782_y() != this.feed_victim) {
                    VampirismMod.dispatcher.sendToServer((IMessage)new InputEventPacket("esb", ""));
                    return;
                }
                this.feedBiteTickCounter = 0;
            }
        }
        this.player.field_70170_p.field_72984_F.func_76319_b();
    }
    
    @Override
    public void onUpdatePlayer(final TickEvent.Phase phase) {
        if (phase == TickEvent.Phase.END) {
            if (this.getLevel() > 0) {
                this.player.field_70170_p.field_72984_F.func_76320_a("vampirism_bloodupdate");
                if (!this.player.field_70170_p.field_72995_K && this.bloodStats.onUpdate()) {
                    this.sync(this.bloodStats.writeUpdate(new NBTTagCompound()), false);
                }
                this.player.field_70170_p.field_72984_F.func_76319_b();
            }
            if (this.getSpecialAttributes().bat) {
                BatVampireAction.updatePlayerBatSize(this.player);
            }
            if (this.sleepingInCoffin) {
                this.setEntitySize(0.2f, 0.2f);
            }
        }
    }
    
    public void saveData(final NBTTagCompound nbt) {
        this.bloodStats.writeNBT(nbt);
        nbt.func_74768_a("eye_type", this.eyeType);
        nbt.func_74768_a("fang_type", this.fangType);
        nbt.func_74757_a("glowing_eyes", this.glowingEyes);
        this.actionHandler.saveToNbt(nbt);
        this.skillHandler.saveToNbt(nbt);
    }
    
    public boolean setEntitySize(final float width, final float height) {
        try {
            if (this.reflectionMethodSetSize == null) {
                this.reflectionMethodSetSize = ReflectionHelper.findMethod((Class)Entity.class, "setSize", "func_70105_a", new Class[] { Float.TYPE, Float.TYPE });
            }
            this.reflectionMethodSetSize.invoke(this.player, width, height);
            return true;
        }
        catch (final Exception e) {
            VampirismMod.log.e("VampirePlayer", e, "Could not change players size! ", new Object[0]);
            return false;
        }
    }
    
    public boolean setEyeType(final int eyeType) {
        if (eyeType >= 16 || eyeType < 0) {
            return false;
        }
        if (eyeType != this.eyeType) {
            this.eyeType = eyeType;
            if (!this.isRemote()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("eye_type", eyeType);
                this.sync(nbt, true);
            }
        }
        return true;
    }
    
    public boolean setFangType(final int fangType) {
        if (fangType >= 7 || fangType < 0) {
            return false;
        }
        if (fangType != this.fangType) {
            this.fangType = fangType;
            if (!this.isRemote()) {
                final NBTTagCompound nbt = new NBTTagCompound();
                nbt.func_74768_a("fang_type", fangType);
                this.sync(nbt, true);
            }
        }
        return true;
    }
    
    public void switchVision() {
        int id = -1;
        if (this.activatedVision != null) {
            id = this.unlockedVisions.indexOf(this.activatedVision);
        }
        if (++id > this.unlockedVisions.size() - 1) {
            id = -1;
        }
        this.activateVision((id == -1) ? null : this.unlockedVisions.get(id));
    }
    
    @Override
    public EntityPlayer.SleepResult trySleep(final BlockPos bedLocation) {
        if (!this.player.field_70170_p.field_72995_K) {
            if (this.player.func_70608_bn() || !this.player.func_70089_S()) {
                return EntityPlayer.SleepResult.OTHER_PROBLEM;
            }
            if (!this.player.field_70170_p.field_73011_w.func_76569_d()) {
                return EntityPlayer.SleepResult.NOT_POSSIBLE_HERE;
            }
            if (Math.abs(this.player.field_70165_t - bedLocation.func_177958_n()) > 3.0 || Math.abs(this.player.field_70163_u - bedLocation.func_177956_o()) > 2.0 || Math.abs(this.player.field_70161_v - bedLocation.func_177952_p()) > 3.0) {
                return EntityPlayer.SleepResult.TOO_FAR_AWAY;
            }
            final double d0 = 8.0;
            final double d2 = 5.0;
            final List<EntityMob> list = this.player.field_70170_p.func_72872_a((Class)EntityMob.class, new AxisAlignedBB(bedLocation.func_177958_n() - d0, bedLocation.func_177956_o() - d2, bedLocation.func_177952_p() - d0, bedLocation.func_177958_n() + d0, bedLocation.func_177956_o() + d2, bedLocation.func_177952_p() + d0));
            if (!list.isEmpty()) {
                return EntityPlayer.SleepResult.NOT_SAFE;
            }
            if (!this.player.field_70170_p.func_72935_r()) {
                this.player.field_71081_bT = bedLocation;
                return EntityPlayer.SleepResult.NOT_POSSIBLE_NOW;
            }
        }
        if (this.player.func_184218_aH()) {
            this.player.func_184210_p();
        }
        if (!this.setEntitySize(0.2f, 0.2f)) {
            return EntityPlayer.SleepResult.OTHER_PROBLEM;
        }
        IBlockState state = null;
        if (this.player.field_70170_p.func_175667_e(bedLocation)) {
            state = this.player.field_70170_p.func_180495_p(bedLocation);
        }
        if (state != null && state.func_177230_c().isBed(state, (IBlockAccess)this.player.field_70170_p, bedLocation, (Entity)this.player)) {
            final EnumFacing enumfacing = state.func_177230_c().getBedDirection(state, (IBlockAccess)this.player.field_70170_p, bedLocation);
            float f = 0.5f;
            float f2 = 0.5f;
            switch (enumfacing) {
                case SOUTH: {
                    f2 = 0.9f;
                    break;
                }
                case NORTH: {
                    f2 = 0.1f;
                    break;
                }
                case WEST: {
                    f = 0.1f;
                    break;
                }
                case EAST: {
                    f = 0.9f;
                    break;
                }
            }
            this.player.func_175139_a(enumfacing);
            this.player.func_70107_b((double)(bedLocation.func_177958_n() + f), (double)(bedLocation.func_177956_o() + 0.6875f), (double)(bedLocation.func_177952_p() + f2));
        }
        else {
            this.player.func_70107_b((double)(bedLocation.func_177958_n() + 0.5f), (double)(bedLocation.func_177956_o() + 0.6875f), (double)(bedLocation.func_177952_p() + 0.5f));
        }
        this.player.field_71075_bZ.field_75100_b = false;
        this.player.func_71016_p();
        this.sleepTimer = 0;
        this.sleepingInCoffin = true;
        this.player.field_70145_X = true;
        this.player.field_71081_bT = bedLocation;
        final EntityPlayer player = this.player;
        final EntityPlayer player2 = this.player;
        final EntityPlayer player3 = this.player;
        final double field_70159_w = 0.0;
        player3.field_70181_x = field_70159_w;
        player2.field_70179_y = field_70159_w;
        player.field_70159_w = field_70159_w;
        if (!this.player.field_70170_p.field_72995_K) {
            DaySleepHelper.updateAllPlayersSleeping(this.player.field_70170_p);
        }
        if (this.player instanceof EntityPlayerMP) {
            final EntityPlayerMP playerMP = (EntityPlayerMP)this.player;
            final Packet<?> packet = (Packet<?>)new SPacketUseBed(this.player, bedLocation);
            playerMP.func_71121_q().func_73039_n().func_151247_a((Entity)playerMP, (Packet)packet);
            playerMP.field_71135_a.func_147364_a(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, this.player.field_70177_z, this.player.field_70125_A);
            playerMP.field_71135_a.func_147359_a((Packet)packet);
        }
        return EntityPlayer.SleepResult.OK;
    }
    
    @Override
    public void unUnlockVision(@Nonnull final IVampireVision vision) {
        if (vision.equals(this.activatedVision)) {
            this.activateVision(null);
        }
        this.unlockedVisions.remove(vision);
    }
    
    @Override
    public void unlockVision(@Nonnull final IVampireVision vision) {
        if (((GeneralRegistryImpl)VampirismAPI.vampireVisionRegistry()).getIdOfVision(vision) == -1) {
            throw new IllegalArgumentException("You have to register the vision first: " + vision);
        }
        this.unlockedVisions.add(vision);
    }
    
    @Override
    public boolean useBlood(final int amt, final boolean allowPartial) {
        return this.bloodStats.removeBlood(amt, allowPartial);
    }
    
    @Override
    public void wakeUpPlayer(final boolean immediately, final boolean updateWorldFlag, final boolean setSpawn) {
        VampirismMod.log.d("VampirePlayer", "Waking up player", new Object[0]);
        if (this.isPlayerSleeping() && this.player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)this.player).func_71121_q().func_73039_n().func_151248_b((Entity)this.player, (Packet)new SPacketAnimation((Entity)this.player, 2));
        }
        this.player.func_70999_a(immediately, false, setSpawn);
        this.sleepingInCoffin = false;
        this.player.field_70145_X = true;
        if (updateWorldFlag) {
            DaySleepHelper.updateAllPlayersSleeping(this.player.field_70170_p);
        }
        if (this.player instanceof EntityPlayerMP && ((EntityPlayerMP)this.player).field_71135_a != null) {
            ((EntityPlayerMP)this.player).field_71135_a.func_147364_a(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, this.player.field_70177_z, this.player.field_70125_A);
        }
    }
    
    @Override
    public boolean wantsBlood() {
        return this.getLevel() > 0 && this.bloodStats.needsBlood();
    }
    
    protected void checkAttributes(final IAttribute... attributes) {
        for (final IAttribute attribute : attributes) {
            if (this.player.func_110148_a(attribute) == null) {
                this.applyEntityAttributes();
                return;
            }
        }
    }
    
    @Override
    protected VampirismPlayer copyFromPlayer(final EntityPlayer old) {
        final VampirePlayer oldVampire = get(old);
        final NBTTagCompound nbt = new NBTTagCompound();
        oldVampire.saveData(nbt);
        this.loadData(nbt);
        this.wasDead = oldVampire.wasDead;
        return oldVampire;
    }
    
    @Override
    protected void loadUpdate(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("eye_type")) {
            this.setEyeType(nbt.func_74762_e("eye_type"));
        }
        if (nbt.func_74764_b("fang_type")) {
            this.setFangType(nbt.func_74762_e("fang_type"));
        }
        if (nbt.func_74764_b("bite_particle")) {
            this.spawnBiteParticle(nbt.func_74762_e("bite_particle"));
        }
        if (nbt.func_74764_b("glowing_eyes")) {
            this.setGlowingEyes(nbt.func_74767_n("glowing_eyes"));
        }
        if (nbt.func_74764_b("feed_victim")) {
            this.feed_victim = nbt.func_74762_e("feed_victim");
        }
        this.bloodStats.loadUpdate(nbt);
        this.actionHandler.readUpdateFromServer(nbt);
        this.skillHandler.readUpdateFromServer(nbt);
        if (nbt.func_74764_b("vision")) {
            final int id = nbt.func_74762_e("vision");
            IVampireVision vision;
            if (id == -1) {
                vision = null;
            }
            else {
                vision = ((GeneralRegistryImpl)VampirismAPI.vampireVisionRegistry()).getVisionOfId(id);
                if (vision == null) {
                    VampirismMod.log.w("VampirePlayer", "Failed to find vision with id %d", id);
                }
            }
            this.activateVision(vision);
        }
    }
    
    @Override
    protected void writeFullUpdate(final NBTTagCompound nbt) {
        nbt.func_74768_a("eye_type", this.getEyeType());
        nbt.func_74768_a("fang_type", this.getFangType());
        nbt.func_74757_a("glowing_eyes", this.getGlowingEyes());
        nbt.func_74768_a("feed_victim", this.feed_victim);
        this.bloodStats.writeUpdate(nbt);
        this.actionHandler.writeUpdateForClient(nbt);
        this.skillHandler.writeUpdateForClient(nbt);
        nbt.func_74768_a("vision", (this.activatedVision == null) ? -1 : ((GeneralRegistryImpl)VampirismAPI.vampireVisionRegistry()).getIdOfVision(this.activatedVision));
    }
    
    private void applyEntityAttributes() {
        if (this.player.func_110140_aT().func_111151_a(VReference.sunDamage) == null) {
            this.player.func_110140_aT().func_111150_b(VReference.sunDamage).func_111128_a(Balance.vp.SUNDAMAGE_DAMAGE);
        }
        if (this.player.func_110140_aT().func_111151_a(VReference.bloodExhaustion) == null) {
            this.player.func_110140_aT().func_111150_b(VReference.bloodExhaustion).func_111128_a(Balance.vp.BLOOD_EXHAUSTION_BASIC_MOD);
        }
        if (this.player.func_110140_aT().func_111151_a(VReference.biteDamage) == null) {
            this.player.func_110140_aT().func_111150_b(VReference.biteDamage).func_111128_a((double)Balance.vp.BITE_DMG);
        }
    }
    
    private void biteAttack(final EntityLivingBase entity, final boolean hunter) {
        if (!PermissionAPI.hasPermission(this.player, "vampirism.bite.attack.player")) {
            return;
        }
        this.checkAttributes(VReference.biteDamage);
        final float damage = this.getSpecialAttributes().bat ? 0.1f : ((float)this.player.func_110148_a(VReference.biteDamage).func_111126_e());
        entity.func_70097_a(DamageSource.func_76365_a(this.player), damage);
        if (entity instanceof EntityCreature && ExtendedCreature.get((EntityCreature)entity).hasPoisonousBlood()) {
            this.player.func_70690_d(new PotionEffect(ModPotions.poison, 60));
            if (this.player instanceof EntityPlayerMP) {
                ModAdvancements.TRIGGER_VAMPIRE_ACTION.trigger((EntityPlayerMP)this.player, VampireActionTrigger.Action.POISONOUS_BITE);
            }
        }
        else if (hunter && entity instanceof EntityPlayer && ItemHunterCoat.isFullyEquipped((EntityPlayer)entity)) {
            this.player.func_70097_a(DamageSource.func_92087_a((Entity)entity), damage);
        }
    }
    
    private void biteBlock(@Nonnull final BlockPos pos, @Nonnull final IBlockState blockState, @Nullable final TileEntity tileEntity) {
        if (this.isRemote()) {
            return;
        }
        if (this.getLevel() == 0) {
            return;
        }
        if (!this.bloodStats.needsBlood()) {
            return;
        }
        int blood = 0;
        final int need = Math.min(8, this.bloodStats.getMaxBlood() - this.bloodStats.getBloodLevel());
        if (ModBlocks.blood_container.equals(blockState.func_177230_c()) && tileEntity != null && tileEntity.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null)) {
            final IFluidHandler handler = (IFluidHandler)tileEntity.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, (EnumFacing)null);
            final FluidStack drainable = handler.drain(new FluidStack(ModFluids.blood, need * 100), false);
            if (drainable != null && drainable.amount >= 100) {
                final FluidStack drained = handler.drain(drainable.amount / 100 * 100, true);
                if (drained != null) {
                    blood = drained.amount / 100;
                }
            }
        }
        if (blood > 0) {
            this.drinkBlood(blood, 0.3f);
            final NBTTagCompound updatePacket = this.bloodStats.writeUpdate(new NBTTagCompound());
            this.sync(updatePacket, true);
        }
    }
    
    private boolean biteFeed(final EntityLivingBase entity) {
        if (this.isRemote()) {
            return true;
        }
        if (this.getLevel() == 0) {
            return false;
        }
        int blood = 0;
        float saturationMod = 1.0f;
        boolean continue_feeding = true;
        if (this.feed_victim_bite_type == BITE_TYPE.SUCK_BLOOD_CREATURE) {
            final IExtendedCreatureVampirism extendedCreature = ExtendedCreature.get((EntityCreature)entity);
            blood = extendedCreature.onBite(this);
            saturationMod = extendedCreature.getBloodSaturation();
            if (this.isAdvancedBiter() && extendedCreature.getBlood() == 1) {
                continue_feeding = false;
            }
        }
        else if (this.feed_victim_bite_type == BITE_TYPE.SUCK_BLOOD_PLAYER || this.feed_victim_bite_type == BITE_TYPE.SUCK_BLOOD_HUNTER_PLAYER) {
            blood = get((EntityPlayer)entity).onBite(this);
            saturationMod = get((EntityPlayer)entity).getBloodSaturation();
            if (this.feed_victim_bite_type == BITE_TYPE.SUCK_BLOOD_HUNTER_PLAYER) {
                this.player.func_70690_d(new PotionEffect(ModPotions.poison, 15, 2));
            }
        }
        else if (this.feed_victim_bite_type == BITE_TYPE.SUCK_BLOOD) {
            blood = ((IBiteableEntity)entity).onBite(this);
            saturationMod = ((IBiteableEntity)entity).getBloodSaturation();
        }
        if (blood > 0) {
            this.drinkBlood(blood, saturationMod);
            final NBTTagCompound updatePacket = this.bloodStats.writeUpdate(new NBTTagCompound());
            updatePacket.func_74768_a("bite_particle", entity.func_145782_y());
            this.sync(updatePacket, true);
            if (this.player instanceof EntityPlayerMP) {
                ModAdvancements.TRIGGER_VAMPIRE_ACTION.trigger((EntityPlayerMP)this.player, VampireActionTrigger.Action.SUCK_BLOOD);
            }
            return continue_feeding;
        }
        return false;
    }
    
    private void handleSpareBlood(final int amt) {
        BloodHelper.fillBloodIntoInventory(this.player, amt * 100);
    }
    
    private void handleSunDamage(final boolean isRemote) {
        final PotionEffect potionEffect = this.player.func_70660_b(ModPotions.sunscreen);
        final int sunscreen = (potionEffect == null) ? -1 : potionEffect.func_76458_c();
        if (this.ticksInSun < 100) {
            ++this.ticksInSun;
        }
        if (sunscreen >= 5 && this.ticksInSun > 50) {
            this.ticksInSun = 50;
        }
        if (isRemote || this.player.field_71075_bZ.field_75098_d || this.player.field_71075_bZ.field_75102_a) {
            return;
        }
        if (Balance.vp.SUNDAMAGE_NAUSEA && this.getLevel() >= Balance.vp.SUNDAMAGE_NAUSEA_MINLEVEL && this.player.field_70173_aa % 300 == 1 && this.ticksInSun > 50 && sunscreen == -1) {
            this.player.func_70690_d(new PotionEffect(MobEffects.field_76431_k, 180));
        }
        if (this.getLevel() >= Balance.vp.SUNDAMAGE_WEAKNESS_MINLEVEL && this.player.field_70173_aa % 150 == 3 && sunscreen < 5) {
            this.player.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 152, 0));
        }
        if (this.getLevel() >= Balance.vp.SUNDAMAGE_MINLEVEL && this.ticksInSun >= 100 && this.player.field_70173_aa % 40 == 5) {
            this.checkAttributes(VReference.sunDamage);
            final float damage = (float)this.player.func_110148_a(VReference.sunDamage).func_111126_e();
            if (damage > 0.0f) {
                this.player.func_70097_a(VReference.SUNDAMAGE, damage);
            }
        }
    }
    
    private void spawnBiteParticle(final int entityId) {
        final Entity entity = this.player.field_70170_p.func_73045_a(entityId);
        if (entity != null) {
            UtilLib.spawnParticles(this.player.field_70170_p, EnumParticleTypes.CRIT_MAGIC, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, this.player.field_70165_t - entity.field_70165_t, this.player.field_70163_u - entity.field_70163_u, this.player.field_70161_v - entity.field_70161_v, 10, 1.0f, new int[0]);
        }
        for (int j = 0; j < 16; ++j) {
            Vec3d vec3 = new Vec3d((this.player.func_70681_au().nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            vec3 = vec3.func_178789_a(-this.player.field_70125_A * 3.1415927f / 180.0f);
            vec3 = vec3.func_178785_b(-this.player.field_70177_z * 3.1415927f / 180.0f);
            final double d0 = -this.player.func_70681_au().nextFloat() * 0.6 - 0.3;
            Vec3d vec4 = new Vec3d((this.player.func_70681_au().nextFloat() - 0.5) * 0.3, d0, 0.6);
            vec4 = vec4.func_178789_a(-this.player.field_70125_A * 3.1415927f / 180.0f);
            vec4 = vec4.func_178785_b(-this.player.field_70177_z * 3.1415927f / 180.0f);
            vec4 = vec4.func_72441_c(this.player.field_70165_t, this.player.field_70163_u + this.player.func_70047_e(), this.player.field_70161_v);
            this.player.field_70170_p.func_175688_a(EnumParticleTypes.ITEM_CRACK, vec4.field_72450_a, vec4.field_72448_b, vec4.field_72449_c, vec3.field_72450_a, vec3.field_72448_b + 0.05, vec3.field_72449_c, new int[] { Item.func_150891_b(Items.field_151034_e) });
        }
        this.player.field_70170_p.func_184134_a(this.player.field_70165_t, this.player.field_70163_u, this.player.field_70161_v, ModSounds.player_bite, SoundCategory.PLAYERS, 1.0f, 1.0f, false);
    }
    
    private void updateFeeding() {
        final Entity entity = this.player.field_70170_p.func_73045_a(this.feed_victim);
        if (!(entity instanceof EntityLivingBase)) {
            return;
        }
        final EntityLivingBase e = (EntityLivingBase)entity;
        if (e.func_110143_aJ() == 0.0f) {
            this.endFeeding(true);
            return;
        }
        e.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 20, 7, false, false));
        this.player.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 25, 4, false, false));
        VampLib.proxy.getParticleHandler().spawnParticles(this.player.field_70170_p, ModParticles.FLYING_BLOOD_ENTITY, e.field_70165_t + 0.5, e.field_70163_u + 0.5, e.field_70161_v + 0.5, 10, 0.10000000149011612, this.player.func_70681_au(), this.player, true);
        if (!this.biteFeed(e)) {
            this.endFeeding(true);
        }
        if (e.func_70032_d((Entity)this.player) > this.player.func_110148_a(EntityPlayer.REACH_DISTANCE).func_111126_e() + 1.0 || e.func_110143_aJ() == 0.0f) {
            this.endFeeding(true);
        }
    }
    
    static {
        CAP = UtilLib.getNull();
    }
    
    private static class Storage implements Capability.IStorage<IVampirePlayer>
    {
        public void readNBT(final Capability<IVampirePlayer> capability, final IVampirePlayer instance, final EnumFacing side, final NBTBase nbt) {
            ((VampirePlayer)instance).loadData((NBTTagCompound)nbt);
        }
        
        public NBTBase writeNBT(final Capability<IVampirePlayer> capability, final IVampirePlayer instance, final EnumFacing side) {
            final NBTTagCompound nbt = new NBTTagCompound();
            ((VampirePlayer)instance).saveData(nbt);
            return (NBTBase)nbt;
        }
    }
}
