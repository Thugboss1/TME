// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.hunter;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import de.teamlapen.vampirism.config.Balance;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.vampirism.world.villages.VampirismVillageHelper;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import de.teamlapen.vampirism.VampirismMod;
import de.teamlapen.vampirism.player.hunter.HunterLevelingConf;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import net.minecraft.entity.monster.EntityZombie;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.entity.ai.EntityAIDefendVillage;
import de.teamlapen.vampirism.entity.ai.EntityAIAttackVillage;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import de.teamlapen.vampirism.entity.vampire.EntityVampireBase;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIWander;
import de.teamlapen.vampirism.entity.ai.EntityAIMoveThroughVillageCustom;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIOpenDoor;
import de.teamlapen.vampirism.world.loot.LootHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.ai.EntityAIBase;
import de.teamlapen.vampirism.api.difficulty.Difficulty;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import de.teamlapen.vampirism.inventory.HunterBasicContainer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import de.teamlapen.vampirism.items.VampirismItemCrossbow;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import de.teamlapen.vampirism.api.VReference;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.action.EntityActionHandler;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.entity.EntityVampirism;
import net.minecraft.entity.EntityCreature;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.world.World;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.world.IVampirismVillage;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.network.datasync.DataParameter;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import de.teamlapen.vampirism.entity.ai.EntityAIAttackRangedCrossbow;
import de.teamlapen.vampirism.entity.ai.HunterAILookAtTrainee;
import de.teamlapen.vampirism.api.entity.hunter.IBasicHunter;

public class EntityBasicHunter extends EntityHunterBase implements IBasicHunter, HunterAILookAtTrainee.ITrainer, EntityAIAttackRangedCrossbow.IAttackWithCrossbow, IEntityActionUser
{
    private static final DataParameter<Integer> LEVEL;
    private static final DataParameter<Boolean> SWINGING_ARMS;
    private static final DataParameter<Integer> WATCHED_ID;
    private final int MAX_LEVEL = 3;
    private final int MOVE_TO_RESTRICT_PRIO = 3;
    private final EntityAIAttackMelee attackMelee;
    private final EntityAIAttackRangedCrossbow attackRange;
    @Nullable
    private EntityPlayer trainee;
    @Nullable
    private IVampirismVillage cachedVillage;
    private float targetAngle;
    @Nullable
    private AxisAlignedBB village_attack_area;
    @Nullable
    private AxisAlignedBB village_defense_area;
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        final IVampirismVillage v = this.getCurrentFriendlyVillage();
        if (v != null) {
            v.addOrRenewAggressor(source.func_76346_g());
        }
        return super.func_70097_a(source, amount);
    }
    
    public EntityBasicHunter(final World world) {
        super(world, true);
        this.targetAngle = 0.0f;
        this.saveHome = true;
        ((PathNavigateGround)this.func_70661_as()).func_179691_c(true);
        this.func_70105_a(0.6f, 1.95f);
        this.setDontDropEquipment();
        this.attackMelee = new EntityAIAttackMelee((EntityCreature)this, 1.0, false);
        this.attackRange = new EntityAIAttackRangedCrossbow(this, this, 0.6, 60, 20.0f);
        this.updateCombatTask();
        this.entitytier = EntityActionTier.Medium;
        this.entityActionHandler = new EntityActionHandler<Object>(this);
    }
    
    @Override
    public boolean func_70652_k(final Entity entity) {
        final boolean flag = super.func_70652_k(entity);
        if (flag && this.func_184614_ca().func_190926_b()) {
            this.func_184609_a(EnumHand.MAIN_HAND);
        }
        return flag;
    }
    
    @Nonnull
    @Override
    public ItemStack getArrowStackForAttack(final EntityLivingBase target) {
        return new ItemStack((Item)ModItems.crossbow_arrow);
    }
    
    @Nullable
    @Override
    public IVampirismVillage getCurrentFriendlyVillage() {
        return (this.cachedVillage != null) ? ((this.cachedVillage.getControllingFaction() == VReference.HUNTER_FACTION) ? this.cachedVillage : null) : null;
    }
    
    @Override
    public int getLevel() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityBasicHunter.LEVEL);
    }
    
    @Override
    public void setLevel(final int level) {
        if (level >= 0) {
            this.func_184212_Q().func_187227_b((DataParameter)EntityBasicHunter.LEVEL, (Object)level);
            this.updateEntityAttributes();
            if (level == 3) {
                this.func_70690_d(new PotionEffect(MobEffects.field_76429_m, 1000000, 1));
            }
        }
    }
    
    @Override
    public int getMaxLevel() {
        return 3;
    }
    
    public float getTargetAngle() {
        return this.targetAngle;
    }
    
    @Override
    public EntityPlayer getTrainee() {
        return this.trainee;
    }
    
    @Override
    public boolean isCrossbowInMainhand() {
        return !this.func_184614_ca().func_190926_b() && this.func_184614_ca().func_77973_b() instanceof VampirismItemCrossbow;
    }
    
    @Override
    public boolean isLookingForHome() {
        return !this.func_110175_bO();
    }
    
    public boolean isSwingingArms() {
        return (boolean)this.func_184212_Q().func_187225_a((DataParameter)EntityBasicHunter.SWINGING_ARMS);
    }
    
    public void setSwingingArms(final boolean b) {
        this.func_184212_Q().func_187227_b((DataParameter)EntityBasicHunter.SWINGING_ARMS, (Object)b);
    }
    
    @Override
    public void makeCampHunter(final AxisAlignedBB box) {
        super.setHome(box);
        this.setMoveTowardsRestriction(3, true);
    }
    
    @Override
    public void makeNormalHunter() {
        super.setHome(null);
        this.disableMoveTowardsRestriction();
    }
    
    @Override
    public void makeVillageHunter(final AxisAlignedBB box) {
        super.setHome(box);
        this.setMoveTowardsRestriction(3, true);
    }
    
    @Nullable
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable IEntityLivingData livingdata) {
        livingdata = super.func_180482_a(difficulty, livingdata);
        if (this.func_70681_au().nextInt(4) == 0) {
            this.func_184641_n(true);
            final Item crossBow = (this.getLevel() > 1) ? ModItems.enhanced_crossbow : ModItems.basic_crossbow;
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack(crossBow));
        }
        else {
            this.func_184641_n(false);
        }
        this.updateCombatTask();
        return livingdata;
    }
    
    @Override
    public void func_70636_d() {
        super.func_70636_d();
        if (this.trainee != null && !(this.trainee.field_71070_bA instanceof HunterBasicContainer)) {
            this.trainee = null;
        }
        if (!this.field_70170_p.field_72995_K) {
            final EntityLivingBase target = this.func_70638_az();
            final int id = (target == null) ? 0 : target.func_145782_y();
            this.updateWatchedId(id);
        }
        else {
            this.targetAngle = 0.0f;
            if (this.isSwingingArms()) {
                final int id2 = this.getWatchedId();
                if (id2 != 0) {
                    final Entity target2 = this.field_70170_p.func_73045_a(id2);
                    if (target2 instanceof EntityLivingBase) {
                        final double dx = target2.field_70165_t - this.field_70165_t;
                        final double dy = target2.field_70163_u - this.field_70163_u;
                        final double dz = target2.field_70161_v - this.field_70161_v;
                        final float dist = MathHelper.func_76133_a(dx * dx + dz * dz);
                        this.targetAngle = (float)Math.atan(dy / dist);
                    }
                }
            }
        }
    }
    
    public void func_70020_e(final NBTTagCompound tagCompund) {
        super.func_70020_e(tagCompund);
        if (tagCompund.func_74764_b("level")) {
            this.setLevel(tagCompund.func_74762_e("level"));
        }
        if (tagCompund.func_74764_b("crossbow") && tagCompund.func_74767_n("crossbow")) {
            this.func_184641_n(true);
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, new ItemStack((Item)ModItems.basic_crossbow));
        }
        else {
            this.func_184641_n(false);
            this.func_184201_a(EntityEquipmentSlot.MAINHAND, ItemStack.field_190927_a);
        }
        this.updateCombatTask();
        if (tagCompund.func_74764_b("village_attack_area")) {
            this.attackVillage(UtilLib.intToBB(tagCompund.func_74759_k("village_attack_area")));
        }
        else if (tagCompund.func_74764_b("village_defense_area")) {
            this.defendVillage(UtilLib.intToBB(tagCompund.func_74759_k("village_defense_area")));
        }
    }
    
    @Override
    public void startTargeting() {
        this.setSwingingArms(true);
    }
    
    @Override
    public void stopTargeting() {
        this.setSwingingArms(false);
    }
    
    @Override
    public int suggestLevel(final Difficulty d) {
        switch (this.field_70146_Z.nextInt(5)) {
            case 0: {
                return (int)(d.minPercLevel / 100.0f * 3.0f);
            }
            case 1: {
                return (int)(d.avgPercLevel / 100.0f * 3.0f);
            }
            case 2: {
                return (int)(d.maxPercLevel / 100.0f * 3.0f);
            }
            default: {
                return this.field_70146_Z.nextInt(4);
            }
        }
    }
    
    public void updateCombatTask() {
        if (this.field_70170_p != null && !this.field_70170_p.field_72995_K) {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.attackMelee);
            this.field_70714_bg.func_85156_a((EntityAIBase)this.attackRange);
            final ItemStack stack = this.func_184614_ca();
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof VampirismItemCrossbow) {
                this.field_70714_bg.func_75776_a(2, (EntityAIBase)this.attackRange);
            }
            else {
                this.field_70714_bg.func_75776_a(2, (EntityAIBase)this.attackMelee);
            }
        }
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74768_a("level", this.getLevel());
        nbt.func_74757_a("crossbow", this.isCrossbowInMainhand());
        if (this.village_attack_area != null) {
            nbt.func_74783_a("village_attack_area", UtilLib.bbToInt(this.village_attack_area));
        }
        else if (this.village_defense_area != null) {
            nbt.func_74783_a("village_defense_area", UtilLib.bbToInt(this.village_defense_area));
        }
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.updateEntityAttributes();
    }
    
    protected boolean func_70692_ba() {
        return this.isLookingForHome() && super.func_70692_ba();
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_184212_Q().func_187214_a((DataParameter)EntityBasicHunter.LEVEL, (Object)(-1));
        this.func_184212_Q().func_187214_a((DataParameter)EntityBasicHunter.SWINGING_ARMS, (Object)false);
        this.func_184212_Q().func_187214_a((DataParameter)EntityBasicHunter.WATCHED_ID, (Object)0);
    }
    
    protected int func_70693_a(final EntityPlayer player) {
        return 6 + this.getLevel();
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return LootHandler.BASIC_HUNTER;
    }
    
    @Override
    public void attackVillage(final AxisAlignedBB area) {
        this.village_attack_area = area;
    }
    
    @Override
    protected void func_184651_r() {
        super.func_184651_r();
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIOpenDoor((EntityLiving)this, true));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new HunterAILookAtTrainee((EntityLiving)this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveThroughVillageCustom(this, 0.699999988079071, false, 300));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.7, 50));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 13.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityVampireBase.class, 17.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIAttackVillage(this));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAIDefendVillage(this));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, 5, true, false, (Predicate)VampirismAPI.factionRegistry().getPredicate(this.getFaction(), true, false, false, false, null)));
        this.field_70715_bh.func_75776_a(5, (EntityAIBase)new EntityAINearestAttackableTarget<EntityCreature>(this, EntityCreature.class, 5, true, false, VampirismAPI.factionRegistry().getPredicate(this.getFaction(), false, true, false, false, null)) {
            protected double func_111175_f() {
                return super.func_111175_f() / 2.0;
            }
        });
        this.field_70715_bh.func_75776_a(6, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityZombie.class, true, true));
    }
    
    protected boolean func_184645_a(final EntityPlayer player, final EnumHand hand) {
        final int hunterLevel = HunterPlayer.get(player).getLevel();
        if (this.func_70089_S() && !player.func_70093_af()) {
            if (!this.field_70170_p.field_72995_K) {
                if (HunterLevelingConf.instance().isLevelValidForBasicHunter(hunterLevel + 1)) {
                    if (this.trainee == null) {
                        player.openGui((Object)VampirismMod.instance, 8, this.field_70170_p, (int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v);
                        this.trainee = player;
                    }
                    else {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.i_am_busy_right_now", new Object[0]));
                    }
                }
                else if (hunterLevel > 0) {
                    player.func_145747_a((ITextComponent)new TextComponentTranslation("text.vampirism.basic_hunter.cannot_train_you_any_further", new Object[0]));
                }
            }
            return true;
        }
        return super.func_184645_a(player, hand);
    }
    
    @Override
    public void defendVillage(final AxisAlignedBB area) {
        this.village_defense_area = area;
    }
    
    @Nullable
    @Override
    public AxisAlignedBB getTargetVillageArea() {
        return (this.village_attack_area == null) ? this.village_defense_area : this.village_attack_area;
    }
    
    @Override
    public boolean isAttackingVillage() {
        return this.village_attack_area != null;
    }
    
    @Override
    public void stopVillageAttackDefense() {
        this.func_96094_a("");
        if (this.village_defense_area != null) {
            this.village_defense_area = null;
        }
        else if (this.village_attack_area != null) {
            this.village_attack_area = null;
        }
    }
    
    @Override
    protected void onRandomTick() {
        super.onRandomTick();
        this.cachedVillage = VampirismVillageHelper.getNearestVillage((Entity)this);
    }
    
    protected void updateEntityAttributes() {
        final int l = Math.max(this.getLevel(), 0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(Balance.mobProps.VAMPIRE_HUNTER_MAX_HEALTH + Balance.mobProps.VAMPIRE_HUNTER_MAX_HEALTH_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(Balance.mobProps.VAMPIRE_HUNTER_ATTACK_DAMAGE + Balance.mobProps.VAMPIRE_HUNTER_ATTACK_DAMAGE_PL * l);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(Balance.mobProps.VAMPIRE_HUNTER_SPEED);
    }
    
    private int getWatchedId() {
        return (int)this.func_184212_Q().func_187225_a((DataParameter)EntityBasicHunter.WATCHED_ID);
    }
    
    private void updateWatchedId(final int id) {
        this.func_184212_Q().func_187227_b((DataParameter)EntityBasicHunter.WATCHED_ID, (Object)id);
    }
    
    static {
        LEVEL = EntityDataManager.func_187226_a((Class)EntityBasicHunter.class, DataSerializers.field_187192_b);
        SWINGING_ARMS = EntityDataManager.func_187226_a((Class)EntityBasicHunter.class, DataSerializers.field_187198_h);
        WATCHED_ID = EntityDataManager.func_187226_a((Class)EntityBasicHunter.class, DataSerializers.field_187192_b);
    }
}
