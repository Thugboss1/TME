// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import com.google.common.collect.Lists;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import com.google.common.collect.ImmutableList;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.Explosion;
import com.brandon3055.draconicevolution.lib.DEDamageSources;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.effect.EntityLightningBolt;
import com.brandon3055.draconicevolution.blocks.tileentity.TileChaosCrystal;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.WeightedRandom;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.ArrayList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.MoverType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumParticleTypes;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.BossInfo;
import net.minecraft.world.World;
import net.minecraft.world.BossInfoServer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.block.Block;
import java.util.List;

public class EntityChaosGuardian extends EntityDragonOld
{
    private static final List<Block> DESTRUCTION_BLACKLIST;
    private static final DataParameter<Optional<BlockPos>> CRYSTAL_POSITION;
    private Entity target;
    public int homeX;
    public int homeY;
    public int homeZ;
    public boolean homeSet;
    public double targetX;
    public double targetY;
    public double targetZ;
    public boolean forceNewTarget;
    private int nextAttackTimer;
    private int attackInProgress;
    private int attackTimer;
    private EnumBehaviour previousBehaviour;
    private int ignitionChargeTimer;
    public List<EntityGuardianCrystal> crystals;
    public int activeCrystals;
    public EntityGuardianCrystal healingChaosCrystal;
    private static final int ATTACK_FIREBALL_CHARGE = 0;
    private static final int ATTACK_FIREBALL_CHASER = 1;
    private static final int ATTACK_ENERGY_CHASER = 2;
    private static final int ATTACK_CHAOS_CHASER = 3;
    private static final int ATTACK_TELEPORT = 4;
    public float circlePosition;
    public float circleDirection;
    public EnumBehaviour behaviour;
    private final BossInfoServer bossInfo;
    private static final List<WeightedAttack> weightedAttacks;
    private static final List<WeightedAttack> weightedLowHealthAttaxks;
    private static final List<WeightedBehaviour> weightedBehaviours;
    
    public EntityChaosGuardian(final World par1World) {
        super(par1World);
        this.homeX = 0;
        this.homeY = -1;
        this.homeZ = 0;
        this.homeSet = false;
        this.nextAttackTimer = 100;
        this.attackInProgress = -1;
        this.attackTimer = 0;
        this.previousBehaviour = EnumBehaviour.ROAMING;
        this.ignitionChargeTimer = 0;
        this.crystals = null;
        this.activeCrystals = 0;
        this.circlePosition = 0.0f;
        this.circleDirection = 1.0f;
        this.behaviour = EnumBehaviour.ROAMING;
        this.bossInfo = (BossInfoServer)new BossInfoServer(this.func_145748_c_(), BossInfo.Color.RED, BossInfo.Overlay.PROGRESS).func_186741_a(true).func_186743_c(true).func_186742_b(true);
        this.func_110163_bv();
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityChaosGuardian.CRYSTAL_POSITION, (Object)Optional.absent());
    }
    
    public boolean func_104002_bU() {
        return true;
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)DEConfig.chaosGuardianHealth);
    }
    
    @Override
    public void func_70636_d() {
        if (!this.homeSet) {
            this.homeX = (int)this.field_70165_t;
            this.homeY = (int)this.field_70163_u;
            this.homeZ = (int)this.field_70161_v;
            this.targetX = this.homeX;
            this.targetZ = this.homeZ;
            this.homeSet = true;
        }
        if (this.crystals == null) {
            this.updateCrystals();
        }
        float moveSpeedMultiplier = this.behaviour.dragonSpeed;
        if (this.field_70170_p.field_72995_K) {
            final float f = MathHelper.func_76134_b(this.animTime * 3.1415927f * 2.0f);
            final float f2 = MathHelper.func_76134_b(this.prevAnimTime * 3.1415927f * 2.0f);
            if (f2 <= -0.3f && f >= -0.3f && this.deathTicks <= 0) {
                this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187524_aN, SoundCategory.HOSTILE, 5.0f, 0.8f + this.field_70146_Z.nextFloat() * 0.3f, false);
            }
        }
        this.prevAnimTime = this.animTime;
        if (!this.field_70170_p.field_72995_K) {
            this.updateTarget();
            if (Utils.getClosestPlayer(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 500.0, true, true) == null && this.func_70011_f((double)this.homeX, (double)this.homeY, (double)this.homeZ) < 100.0) {
                DragonChunkLoader.stopLoading(this);
                return;
            }
            if (this.func_110143_aJ() > 0.0f) {
                DragonChunkLoader.updateLoaded(this);
            }
            if (this.deathTicks > 0) {
                DragonChunkLoader.stopLoading(this);
            }
            this.customAIUpdate();
            if (this.behaviour == EnumBehaviour.FIREBOMB && Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)this.homeX, (double)(this.homeY + 30), (double)this.homeZ) <= 3.0) {
                moveSpeedMultiplier = 0.0f;
            }
        }
        if (this.func_110143_aJ() <= 0.0f) {
            this.behaviour = EnumBehaviour.DEAD;
            final float f = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.field_70146_Z.nextFloat() - 0.5f) * 4.0f;
            final float f3 = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.field_70165_t + f, this.field_70163_u + 2.0 + f2, this.field_70161_v + f3, 0.0, 0.0, 0.0, new int[0]);
        }
        this.updateDragonEnderCrystal();
        float f = 0.2f / (MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y) * 10.0f + 1.0f);
        f *= ((moveSpeedMultiplier == 0.0f) ? 1.0f : moveSpeedMultiplier);
        f *= (float)Math.pow(2.0, this.field_70181_x);
        if (this.slowed) {
            this.animTime += f * 0.5f;
        }
        else {
            this.animTime += f;
        }
        this.field_70177_z = MathHelper.func_76142_g(this.field_70177_z);
        if (this.ringBufferIndex < 0) {
            for (int i = 0; i < this.ringBuffer.length; ++i) {
                this.ringBuffer[i][0] = this.field_70177_z;
                this.ringBuffer[i][1] = this.field_70163_u;
            }
        }
        if (++this.ringBufferIndex == this.ringBuffer.length) {
            this.ringBufferIndex = 0;
        }
        this.ringBuffer[this.ringBufferIndex][0] = this.field_70177_z;
        this.ringBuffer[this.ringBufferIndex][1] = this.field_70163_u;
        if (this.field_70170_p.field_72995_K) {
            if (this.field_70716_bi > 0) {
                final double d10 = this.field_70165_t + (this.field_184623_bh - this.field_70165_t) / this.field_70716_bi;
                final double d11 = this.field_70163_u + (this.field_184624_bi - this.field_70163_u) / this.field_70716_bi;
                final double d12 = this.field_70161_v + (this.field_184625_bj - this.field_70161_v) / this.field_70716_bi;
                final double d13 = MathHelper.func_76138_g(this.field_184626_bk - this.field_70177_z);
                this.field_70177_z += (float)(d13 / this.field_70716_bi);
                this.field_70125_A += (float)((this.field_70709_bj - this.field_70125_A) / this.field_70716_bi);
                --this.field_70716_bi;
                this.func_70107_b(d10, d11, d12);
                this.func_70101_b(this.field_70177_z, this.field_70125_A);
            }
        }
        else {
            if (this.target != null && (this.target.field_70128_L || !this.target.func_70089_S() || this.target.func_70011_f(this.field_70165_t, this.field_70163_u, this.field_70161_v) > 300.0)) {
                this.target = null;
            }
            final double d10 = this.targetX - this.field_70165_t;
            double d11 = this.targetY - this.field_70163_u;
            final double d12 = this.targetZ - this.field_70161_v;
            final double d13 = d10 * d10 + d11 * d11 + d12 * d12;
            if (this.target != null) {
                if (this.behaviour == EnumBehaviour.CIRCLE_PLAYER) {
                    this.targetX = this.target.field_70165_t + (int)(Math.cos(this.circlePosition) * 60.0);
                    this.targetZ = this.target.field_70161_v + (int)(Math.sin(this.circlePosition) * 60.0);
                    moveSpeedMultiplier = 1.0f + Math.min((float)Utils.getDistanceAtoB(this.targetX, this.targetZ, this.field_70165_t, this.field_70161_v) / 50.0f * 3.0f, 3.0f);
                }
                else {
                    this.targetX = this.target.field_70165_t;
                    this.targetZ = this.target.field_70161_v;
                }
                final double d14 = this.targetX - this.field_70165_t;
                final double d15 = this.targetZ - this.field_70161_v;
                final double d16 = Math.sqrt(d14 * d14 + d15 * d15);
                double d17 = 0.4000000059604645 + d16 / 80.0 - 1.0;
                if (d17 > 10.0) {
                    d17 = 10.0;
                }
                this.targetY = this.target.func_174813_aQ().field_72338_b + d17 + ((this.behaviour == EnumBehaviour.CIRCLE_PLAYER) ? 25 : 0);
            }
            else if (this.behaviour != EnumBehaviour.FIREBOMB) {
                this.targetX += this.field_70146_Z.nextGaussian() * 2.0;
                this.targetZ += this.field_70146_Z.nextGaussian() * 2.0;
            }
            if (this.forceNewTarget || d13 < 100.0 || d13 > 22500.0 || this.field_70123_F || this.field_70124_G) {
                this.setNewTarget();
            }
            d11 /= MathHelper.func_76133_a(d10 * d10 + d12 * d12);
            final float f4 = 0.6f;
            if (d11 < -f4) {
                d11 = -f4;
            }
            if (d11 > f4) {
                d11 = f4;
            }
            this.field_70181_x += d11 * 0.10000000149011612;
            this.field_70177_z = MathHelper.func_76142_g(this.field_70177_z);
            final double d18 = 180.0 - Math.atan2(d10, d12) * 180.0 / 3.141592653589793;
            double d19 = MathHelper.func_76138_g(d18 - this.field_70177_z);
            if (d19 > 50.0) {
                d19 = 50.0;
            }
            if (d19 < -50.0) {
                d19 = -50.0;
            }
            final Vec3d vec3 = new Vec3d(this.targetX - this.field_70165_t, this.targetY - this.field_70163_u, this.targetZ - this.field_70161_v).func_72432_b();
            final Vec3d vec4 = new Vec3d((double)MathHelper.func_76126_a(this.field_70177_z * 3.1415927f / 180.0f), this.field_70181_x, (double)(-MathHelper.func_76134_b(this.field_70177_z * 3.1415927f / 180.0f))).func_72432_b();
            float f5 = (float)(vec4.func_72430_b(vec3) + 0.5) / 1.5f;
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            this.field_70704_bt *= 0.8f;
            final float f6 = MathHelper.func_76133_a(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y) * 1.0f + 1.0f;
            double d20 = Math.sqrt(this.field_70159_w * this.field_70159_w + this.field_70179_y * this.field_70179_y) * 1.0 + 1.0;
            if (d20 > 40.0) {
                d20 = 40.0;
            }
            this.field_70704_bt += (float)(d19 * (0.699999988079071 / d20 / f6));
            this.field_70177_z += this.field_70704_bt * 0.1f;
            final float f7 = (float)(2.0 / (d20 + 1.0));
            final float f8 = 0.06f;
            this.func_191958_b(0.0f, 0.0f, -1.0f, 0.06f * (f7 * f8 + (1.0f - f8)));
            if (this.slowed) {
                this.func_70091_d(MoverType.SELF, this.field_70159_w * 0.800000011920929 * moveSpeedMultiplier, this.field_70181_x * 0.800000011920929 * moveSpeedMultiplier, this.field_70179_y * 0.800000011920929 * moveSpeedMultiplier);
            }
            else {
                this.func_70091_d(MoverType.SELF, this.field_70159_w * moveSpeedMultiplier, this.field_70181_x * moveSpeedMultiplier, this.field_70179_y * moveSpeedMultiplier);
            }
            final Vec3d vec5 = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y).func_72432_b();
            float f9 = (float)(vec5.func_72430_b(vec4) + 1.0) / 2.0f;
            f9 = 0.8f + 0.15f * f9;
            this.field_70159_w *= f9;
            this.field_70179_y *= f9;
            this.field_70181_x *= 0.9100000262260437;
        }
        this.field_70761_aq = this.field_70177_z;
        final MultiPartEntityPart dragonPartHead = this.dragonPartHead;
        final MultiPartEntityPart dragonPartHead2 = this.dragonPartHead;
        final float n = 3.0f;
        dragonPartHead2.field_70131_O = n;
        dragonPartHead.field_70130_N = n;
        final MultiPartEntityPart dragonPartTail1 = this.dragonPartTail1;
        final MultiPartEntityPart dragonPartTail2 = this.dragonPartTail1;
        final float n2 = 2.0f;
        dragonPartTail2.field_70131_O = n2;
        dragonPartTail1.field_70130_N = n2;
        final MultiPartEntityPart dragonPartTail3 = this.dragonPartTail2;
        final MultiPartEntityPart dragonPartTail4 = this.dragonPartTail2;
        final float n3 = 2.0f;
        dragonPartTail4.field_70131_O = n3;
        dragonPartTail3.field_70130_N = n3;
        final MultiPartEntityPart dragonPartTail5 = this.dragonPartTail3;
        final MultiPartEntityPart dragonPartTail6 = this.dragonPartTail3;
        final float n4 = 2.0f;
        dragonPartTail6.field_70131_O = n4;
        dragonPartTail5.field_70130_N = n4;
        this.dragonPartBody.field_70131_O = 3.0f;
        this.dragonPartBody.field_70130_N = 5.0f;
        this.dragonPartWing1.field_70131_O = 2.0f;
        this.dragonPartWing1.field_70130_N = 4.0f;
        this.dragonPartWing2.field_70131_O = 3.0f;
        this.dragonPartWing2.field_70130_N = 4.0f;
        final float f2 = (float)(this.getMovementOffsets(5, 1.0f)[1] - this.getMovementOffsets(10, 1.0f)[1]) * 10.0f / 180.0f * 3.1415927f;
        final float f3 = MathHelper.func_76134_b(f2);
        final float f10 = -MathHelper.func_76126_a(f2);
        final float f11 = this.field_70177_z * 3.1415927f / 180.0f;
        final float f12 = MathHelper.func_76126_a(f11);
        final float f13 = MathHelper.func_76134_b(f11);
        this.dragonPartBody.func_70071_h_();
        this.dragonPartBody.func_70012_b(this.field_70165_t + f12 * 0.5f, this.field_70163_u, this.field_70161_v - f13 * 0.5f, 0.0f, 0.0f);
        this.dragonPartWing1.func_70071_h_();
        this.dragonPartWing1.func_70012_b(this.field_70165_t + f13 * 4.5f, this.field_70163_u + 2.0, this.field_70161_v + f12 * 4.5f, 0.0f, 0.0f);
        this.dragonPartWing2.func_70071_h_();
        this.dragonPartWing2.func_70012_b(this.field_70165_t - f13 * 4.5f, this.field_70163_u + 2.0, this.field_70161_v - f12 * 4.5f, 0.0f, 0.0f);
        if (!this.field_70170_p.field_72995_K && this.field_70737_aN == 0) {
            this.collideWithEntities(this.field_70170_p.func_72839_b((Entity)this, this.dragonPartWing1.func_174813_aQ().func_72314_b(4.0, 2.0, 4.0).func_72317_d(0.0, -2.0, 0.0)));
            this.collideWithEntities(this.field_70170_p.func_72839_b((Entity)this, this.dragonPartWing2.func_174813_aQ().func_72314_b(4.0, 2.0, 4.0).func_72317_d(0.0, -2.0, 0.0)));
            this.attackEntitiesInList(this.field_70170_p.func_72839_b((Entity)this, this.dragonPartHead.func_174813_aQ().func_72314_b(1.0, 1.0, 1.0)));
        }
        final double[] adouble1 = this.getMovementOffsets(5, 1.0f);
        final double[] adouble2 = this.getMovementOffsets(0, 1.0f);
        final float f4 = MathHelper.func_76126_a(this.field_70177_z * 3.1415927f / 180.0f - this.field_70704_bt * 0.01f);
        final float f14 = MathHelper.func_76134_b(this.field_70177_z * 3.1415927f / 180.0f - this.field_70704_bt * 0.01f);
        this.dragonPartHead.func_70071_h_();
        this.dragonPartHead.func_70012_b(this.field_70165_t + f4 * 5.5f * f3, this.field_70163_u + (adouble2[1] - adouble1[1]) * 1.0 + f10 * 5.5f, this.field_70161_v - f14 * 5.5f * f3, 0.0f, 0.0f);
        for (int j = 0; j < 3; ++j) {
            MultiPartEntityPart entitydragonpart = null;
            if (j == 0) {
                entitydragonpart = this.dragonPartTail1;
            }
            if (j == 1) {
                entitydragonpart = this.dragonPartTail2;
            }
            if (j == 2) {
                entitydragonpart = this.dragonPartTail3;
            }
            final double[] adouble3 = this.getMovementOffsets(12 + j * 2, 1.0f);
            final float f15 = this.field_70177_z * 3.1415927f / 180.0f + this.simplifyAngle(adouble3[0] - adouble1[0]) * 3.1415927f / 180.0f * 1.0f;
            final float f16 = MathHelper.func_76126_a(f15);
            final float f17 = MathHelper.func_76134_b(f15);
            final float f18 = 1.5f;
            final float f19 = (j + 1) * 2.0f;
            entitydragonpart.func_70071_h_();
            entitydragonpart.func_70012_b(this.field_70165_t - (f12 * f18 + f16 * f19) * f3, this.field_70163_u + (adouble3[1] - adouble1[1]) * 1.0 - (f19 + f18) * f10 + 1.5, this.field_70161_v + (f13 * f18 + f17 * f19) * f3, 0.0f, 0.0f);
        }
        if (!this.field_70170_p.field_72995_K) {
            this.slowed = (this.destroyBlocksInAABB(this.dragonPartHead.func_174813_aQ()) | this.destroyBlocksInAABB(this.dragonPartBody.func_174813_aQ()));
        }
    }
    
    public void onCrystalTargeted(final EntityPlayer player, final boolean destroyed) {
        if (this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)(this.target = (Entity)player));
        if (destroyed || this.behaviour == EnumBehaviour.LOW_HEALTH_STRATEGY) {
            this.attackInProgress = 3;
            this.behaviour = EnumBehaviour.CHARGING;
            this.nextAttackTimer = 20;
            this.attackTimer = 100;
            this.updateCrystals();
        }
        else {
            this.attackInProgress = 0;
            this.previousBehaviour = this.behaviour;
            this.behaviour = EnumBehaviour.CHARGING;
            this.nextAttackTimer = 20;
            this.attackTimer = 1000;
        }
        if (this.deathTicks <= 0) {
            this.field_70170_p.func_184134_a(player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187525_aO, SoundCategory.HOSTILE, 20.0f, 0.8f + this.field_70146_Z.nextFloat() * 0.3f, false);
        }
    }
    
    public void updateCrystals() {
        if (this.crystals == null) {
            this.crystals = new ArrayList<EntityGuardianCrystal>();
        }
        final List<EntityGuardianCrystal> list = this.field_70170_p.func_72872_a((Class)EntityGuardianCrystal.class, new AxisAlignedBB((double)this.homeX, (double)this.homeY, (double)this.homeZ, (double)this.homeX, (double)this.homeY, (double)this.homeZ).func_72314_b(200.0, 200.0, 200.0));
        this.activeCrystals = 0;
        for (final EntityGuardianCrystal crystal : list) {
            if (!this.crystals.contains(crystal)) {
                this.crystals.add(crystal);
            }
            if (crystal.isAlive()) {
                ++this.activeCrystals;
            }
        }
    }
    
    private void customAIUpdate() {
        if (this.func_110143_aJ() > 0.0f && this.func_110143_aJ() < this.func_110138_aP() * 0.2f) {
            this.behaviour = EnumBehaviour.LOW_HEALTH_STRATEGY;
        }
        if (this.field_70173_aa % 200 == 0) {
            this.crystals = null;
            this.activeCrystals = 0;
            this.setCrystalPos(null);
            this.healingChaosCrystal = null;
            this.updateCrystals();
        }
        switch (this.behaviour) {
            case ROAMING: {
                if (Utils.getClosestPlayer(this.field_70170_p, (double)this.homeX, (double)this.homeY, (double)this.homeZ, 200.0, true) != null) {
                    this.selectNewBehaviour();
                    break;
                }
                break;
            }
            case GO_HOME: {
                if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70161_v, (double)this.homeX, (double)this.homeZ) < 70.0) {
                    this.selectNewBehaviour();
                    break;
                }
                break;
            }
            case CHARGING: {
                if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70161_v, (double)this.homeX, (double)this.homeZ) > 300.0) {
                    this.behaviour = EnumBehaviour.GO_HOME;
                    break;
                }
                break;
            }
            case CIRCLE_PLAYER: {
                this.circlePosition += 0.02f * this.circleDirection;
                if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70161_v, (double)this.homeX, (double)this.homeZ) > 300.0 || this.field_70163_u > 250.0) {
                    this.behaviour = EnumBehaviour.GO_HOME;
                    break;
                }
                break;
            }
            case LOW_HEALTH_STRATEGY: {
                if (Utils.getClosestPlayer(this.field_70170_p, this.targetX, this.targetY, this.targetZ, 60.0, true) != null && this.attackInProgress != 4) {
                    int escape = 0;
                    for (boolean flag = false; !flag && escape < 50; ++escape) {
                        this.targetX = this.homeX + (this.field_70146_Z.nextDouble() - 0.5) * 220.0;
                        this.targetY = this.homeY + 30 + this.field_70146_Z.nextDouble() * 20.0;
                        this.targetZ = this.homeZ + (this.field_70146_Z.nextDouble() - 0.5) * 220.0;
                        if (Utils.getClosestPlayer(this.field_70170_p, this.targetX, this.targetY, this.targetZ, 60.0, true) == null) {
                            flag = true;
                        }
                    }
                    this.target = null;
                    break;
                }
                break;
            }
            case DEAD: {
                this.target = null;
                this.targetX = this.homeX;
                this.targetY = this.homeY;
                this.targetZ = this.homeZ;
                break;
            }
        }
        if (this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        if (this.field_70173_aa % 1000 == 0 && this.field_70146_Z.nextBoolean()) {
            this.selectNewBehaviour();
        }
        if (this.ignitionChargeTimer > 1 || (this.ignitionChargeTimer == 1 && this.field_70173_aa % 20 == 0 && !DEConfig.disableGuardianCrystalRespawn)) {
            --this.ignitionChargeTimer;
        }
        if (this.ignitionChargeTimer <= 0 && !this.field_70170_p.field_72995_K) {
            if ((this.field_70173_aa - 19) % 20 == 0) {
                this.ignitionChargeTimer = ((this.behaviour == EnumBehaviour.LOW_HEALTH_STRATEGY) ? 1000 : 2000) + this.field_70146_Z.nextInt(600);
            }
            if (this.activeCrystals < this.crystals.size() && this.field_70173_aa % 10 == 0) {
                EntityGuardianCrystal closest = null;
                for (final EntityGuardianCrystal crystal : this.crystals) {
                    if (!crystal.isAlive() && (closest == null || this.func_70032_d((Entity)crystal) < this.func_70032_d((Entity)closest))) {
                        closest = crystal;
                    }
                }
                if (closest != null) {
                    final EntityGuardianProjectile charge = new EntityGuardianProjectile(this.field_70170_p, 7, closest, 0.0f, (Entity)this);
                    charge.func_70107_b(this.dragonPartHead.field_70165_t + Math.cos((this.field_70177_z - 90.0f) / 180.0f * 3.1415927f) * 2.0, this.dragonPartHead.field_70163_u + 1.5, this.dragonPartHead.field_70161_v + Math.sin((this.field_70177_z - 90.0f) / 180.0f * 3.1415927f) * 2.0);
                    this.field_70170_p.func_72838_d((Entity)charge);
                }
            }
        }
        this.updateAttack();
        this.bossInfo.func_186735_a(this.func_110143_aJ() / this.func_110138_aP());
    }
    
    private void updateAttack() {
        if (this.field_70170_p.field_72995_K || this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        if (this.behaviour == EnumBehaviour.FIREBOMB && Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)this.homeX, (double)(this.homeY + 30), (double)this.homeZ) <= 3.0) {
            if (this.target == null || this.field_70173_aa % 100 == 0) {
                this.setNewTarget();
            }
            if (this.target != null) {
                double distance = Utils.getDistanceAtoB(this.target.field_70165_t, this.target.field_70161_v, this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70161_v);
                if (Utils.getDistanceAtoB(this.target.field_70165_t, this.target.field_70161_v, this.field_70165_t, this.field_70161_v) < 5.0) {
                    distance *= -1.0;
                }
                final float anglePitch = (float)Math.toDegrees(Math.atan2(this.target.field_70163_u - this.dragonPartHead.field_70163_u, distance)) * -1.0f;
                final float angleYaw = (float)Math.toDegrees(Math.atan2(this.target.field_70165_t - this.dragonPartHead.field_70165_t, this.target.field_70161_v - this.field_70161_v)) * -1.0f;
                this.field_70125_A = anglePitch;
                if (Utils.getDistanceAtoB(this.target.field_70165_t, this.target.field_70161_v, this.field_70165_t, this.field_70161_v) > 8.0) {
                    this.field_70177_z = angleYaw + 180.0f;
                }
                if (this.field_70173_aa % 2 == 0) {
                    final EntityGuardianProjectile projectile = new EntityGuardianProjectile(this.field_70170_p, 1, (this.target instanceof EntityLivingBase) ? this.target : null, 5.0f + this.field_70146_Z.nextFloat() * 8.0f, (Entity)this);
                    projectile.func_70107_b(this.dragonPartHead.field_70165_t + Math.cos((this.field_70177_z - 90.0f) / 180.0f * 3.1415927f) * 2.0, this.dragonPartHead.field_70163_u + 1.5, this.dragonPartHead.field_70161_v + Math.sin((this.field_70177_z - 90.0f) / 180.0f * 3.1415927f) * 2.0);
                    this.field_70170_p.func_72838_d((Entity)projectile);
                }
            }
        }
        else if (this.nextAttackTimer > 0) {
            --this.nextAttackTimer;
        }
        else if (this.nextAttackTimer == 0) {
            Entity attackTarget = this.target;
            final List<EntityPlayer> targets = (attackTarget == null) ? this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB((double)this.homeX, (double)this.homeY, (double)this.homeZ, (double)this.homeX, (double)this.homeY, (double)this.homeZ).func_72314_b(100.0, 100.0, 100.0)) : null;
            if (targets != null && targets.size() > 0) {
                targets.removeIf(player -> player.field_71075_bZ.field_75098_d);
            }
            if (attackTarget == null && targets.size() > 0) {
                attackTarget = (Entity)targets.get(this.field_70146_Z.nextInt(targets.size()));
            }
            if (attackTarget == null) {
                return;
            }
            if (this.attackInProgress == -1) {
                this.selectNewAttack();
                switch (this.attackInProgress) {
                    case 0: {
                        this.attackTimer = 90 + this.field_70146_Z.nextInt(80);
                        this.previousBehaviour = this.behaviour;
                        this.behaviour = EnumBehaviour.CHARGING;
                        break;
                    }
                    case 1: {
                        this.attackTimer = 10 + this.field_70146_Z.nextInt(80);
                        break;
                    }
                    case 2: {
                        this.attackTimer = 10 + this.field_70146_Z.nextInt(80);
                        break;
                    }
                    case 3: {
                        this.attackTimer = 10 + this.field_70146_Z.nextInt(80);
                        break;
                    }
                    case 4: {
                        this.attackTimer = 90 + this.field_70146_Z.nextInt(80);
                        break;
                    }
                }
            }
            switch (this.attackInProgress) {
                case 0: {
                    if (this.target == null && this.behaviour == EnumBehaviour.CHARGING) {
                        this.target = attackTarget;
                        if (this.target instanceof EntityLivingBase) {
                            ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)this.target);
                        }
                    }
                    if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, attackTarget.field_70165_t, attackTarget.field_70163_u, attackTarget.field_70161_v) > 10.0) {
                        if (this.attackTimer % 2 == 0) {
                            final EntityGuardianProjectile projectile2 = new EntityGuardianProjectile(this.field_70170_p, 1, (attackTarget instanceof EntityLivingBase) ? attackTarget : null, 5.0f + this.field_70146_Z.nextFloat() * 8.0f, (Entity)this);
                            projectile2.func_70107_b(this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70163_u, this.dragonPartHead.field_70161_v);
                            this.field_70170_p.func_72838_d((Entity)projectile2);
                        }
                        final double distance2 = Utils.getDistanceAtoB(attackTarget.field_70165_t, attackTarget.field_70161_v, this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70161_v);
                        this.field_70125_A = (float)Math.toDegrees(Math.atan2(attackTarget.field_70163_u - this.dragonPartHead.field_70163_u, distance2)) * -1.0f;
                        break;
                    }
                    this.attackTimer = 0;
                    break;
                }
                case 1: {
                    if (this.attackTimer % 10 == 0) {
                        final EntityGuardianProjectile projectile2 = new EntityGuardianProjectile(this.field_70170_p, 3, (attackTarget instanceof EntityLivingBase) ? attackTarget : null, 5.0f + this.field_70146_Z.nextFloat() * 2.0f, (Entity)this);
                        projectile2.func_70107_b(this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70163_u, this.dragonPartHead.field_70161_v);
                        this.field_70170_p.func_72838_d((Entity)projectile2);
                        break;
                    }
                    break;
                }
                case 2: {
                    if (this.attackTimer % 10 == 0) {
                        final EntityGuardianProjectile projectile2 = new EntityGuardianProjectile(this.field_70170_p, 4, (attackTarget instanceof EntityLivingBase) ? attackTarget : null, 5.0f + this.field_70146_Z.nextFloat() * 10.0f, (Entity)this);
                        projectile2.func_70107_b(this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70163_u, this.dragonPartHead.field_70161_v);
                        this.field_70170_p.func_72838_d((Entity)projectile2);
                        break;
                    }
                    break;
                }
                case 3: {
                    if (this.attackTimer % 10 == 0) {
                        final EntityGuardianProjectile projectile2 = new EntityGuardianProjectile(this.field_70170_p, 5, (attackTarget instanceof EntityLivingBase) ? attackTarget : null, 5.0f + this.field_70146_Z.nextFloat() * 10.0f, (Entity)this);
                        projectile2.func_70107_b(this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70163_u, this.dragonPartHead.field_70161_v);
                        this.field_70170_p.func_72838_d((Entity)projectile2);
                        break;
                    }
                    break;
                }
                case 4: {
                    if (this.target == null) {
                        this.target = (Entity)Utils.getClosestPlayer(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, 100.0, false);
                        if (this.target != null) {
                            ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)this.target);
                        }
                    }
                    if (this.target == null) {
                        this.attackInProgress = -1;
                        return;
                    }
                    if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, attackTarget.field_70165_t, attackTarget.field_70163_u, attackTarget.field_70161_v) > 15.0) {
                        if (this.attackTimer % 2 == 0) {
                            final EntityGuardianProjectile projectile2 = new EntityGuardianProjectile(this.field_70170_p, 2, (attackTarget instanceof EntityLivingBase) ? attackTarget : null, 5.0f + this.field_70146_Z.nextFloat() * 8.0f, (Entity)this);
                            projectile2.func_70107_b(this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70163_u, this.dragonPartHead.field_70161_v);
                            this.field_70170_p.func_72838_d((Entity)projectile2);
                        }
                        final double distance2 = Utils.getDistanceAtoB(attackTarget.field_70165_t, attackTarget.field_70161_v, this.dragonPartHead.field_70165_t, this.dragonPartHead.field_70161_v);
                        this.field_70125_A = (float)Math.toDegrees(Math.atan2(attackTarget.field_70163_u - this.dragonPartHead.field_70163_u, distance2)) * -1.0f;
                        break;
                    }
                    this.attackTimer = 0;
                    break;
                }
            }
            --this.attackTimer;
            if (this.attackTimer <= -1) {
                if (this.attackInProgress == 0) {
                    this.behaviour = this.previousBehaviour;
                }
                this.attackInProgress = -1;
                this.nextAttackTimer = -1;
            }
        }
        else {
            this.nextAttackTimer = ((this.behaviour == EnumBehaviour.LOW_HEALTH_STRATEGY) ? (10 + this.field_70146_Z.nextInt(50)) : (60 + this.field_70146_Z.nextInt(200)));
        }
    }
    
    private void selectNewAttack() {
        if (this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        if (this.behaviour == EnumBehaviour.LOW_HEALTH_STRATEGY) {
            this.attackInProgress = ((WeightedAttack)WeightedRandom.func_76271_a(this.field_70146_Z, (List)EntityChaosGuardian.weightedLowHealthAttaxks)).attack;
        }
        else if (this.behaviour != EnumBehaviour.FIREBOMB) {
            this.attackInProgress = ((WeightedAttack)WeightedRandom.func_76271_a(this.field_70146_Z, (List)EntityChaosGuardian.weightedAttacks)).attack;
        }
        else {
            this.attackInProgress = 2;
        }
    }
    
    private void selectNewBehaviour() {
        if (this.field_70170_p.field_72995_K || this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        EnumBehaviour newBehaviour;
        for (newBehaviour = this.behaviour; newBehaviour == this.behaviour; newBehaviour = ((WeightedBehaviour)WeightedRandom.func_76271_a(this.field_70146_Z, (List)EntityChaosGuardian.weightedBehaviours)).randomBehaviour) {}
        this.behaviour = newBehaviour;
        this.previousBehaviour = this.behaviour;
    }
    
    private void updateTarget() {
        switch (this.behaviour) {
            case ROAMING: {}
            case GO_HOME: {}
            case GUARDING: {}
            case FIREBOMB: {
                if (Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)this.homeX, (double)(this.homeY + 30), (double)this.homeZ) > 3.0) {
                    this.targetX = this.homeX;
                    this.targetY = this.homeY + 30;
                    this.targetZ = this.homeZ;
                    break;
                }
                break;
            }
            case CIRCLE_PLAYER: {}
            case DEAD: {
                this.targetX = this.homeX;
                this.targetY = this.homeY;
                this.targetZ = this.homeZ;
                this.target = null;
                break;
            }
        }
    }
    
    private void setNewTarget() {
        if (this.behaviour == EnumBehaviour.DEAD) {
            return;
        }
        this.forceNewTarget = false;
        switch (this.behaviour) {
            case ROAMING: {
                boolean flag = false;
                do {
                    this.targetX = this.homeX;
                    this.targetY = this.homeY + 30 + this.field_70146_Z.nextDouble() * 30.0;
                    this.targetZ = this.homeZ;
                    this.targetX += this.field_70146_Z.nextFloat() * 120.0f - 60.0f;
                    this.targetZ += this.field_70146_Z.nextFloat() * 120.0f - 60.0f;
                    final double d0 = this.field_70165_t - this.targetX;
                    final double d2 = this.field_70163_u - this.targetY;
                    final double d3 = this.field_70161_v - this.targetZ;
                    flag = (d0 * d0 + d2 * d2 + d3 * d3 > 100.0);
                } while (!flag);
                this.target = null;
                break;
            }
            case GO_HOME:
            case GUARDING: {
                this.targetX = this.homeX;
                this.targetY = this.homeY + 25 + this.field_70146_Z.nextDouble() * 30.0;
                this.targetZ = this.homeZ;
                this.target = null;
                break;
            }
            case CHARGING:
            case CIRCLE_PLAYER: {
                this.target = (Entity)Utils.getClosestPlayer(this.field_70170_p, (double)this.homeX, (double)this.homeY, (double)this.homeZ, 200.0, false);
                if (this.target != null) {
                    ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)this.target);
                    break;
                }
                break;
            }
            case FIREBOMB: {
                final List<EntityPlayer> targets = this.field_70170_p.func_175647_a((Class)EntityPlayer.class, this.func_174813_aQ().func_72314_b(150.0, 150.0, 150.0), EntitySelectors.field_188444_d);
                this.target = null;
                while (targets.size() > 0 && this.target == null) {
                    final EntityPlayer potentialTarget = targets.get(this.field_70146_Z.nextInt(targets.size()));
                    if (this.field_70170_p.func_72933_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v), new Vec3d(potentialTarget.field_70165_t, potentialTarget.field_70163_u, potentialTarget.field_70161_v)) == null) {
                        this.target = (Entity)potentialTarget;
                        ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)this.target);
                    }
                    else {
                        targets.remove(potentialTarget);
                    }
                }
                break;
            }
        }
    }
    
    @Override
    public boolean func_70965_a(final MultiPartEntityPart part, final DamageSource damageSource, float dmg) {
        if (this.behaviour == EnumBehaviour.DEAD) {
            return false;
        }
        if (part != this.dragonPartHead) {
            dmg = dmg / 4.0f + 1.0f;
        }
        if (dmg > 50.0f) {
            dmg -= (float)((dmg - 50.0f) * 0.7);
        }
        switch (this.behaviour) {
            case ROAMING: {}
            case GUARDING: {
                if (this.field_70146_Z.nextInt(5) == 0) {
                    this.selectNewBehaviour();
                    break;
                }
                break;
            }
            case CHARGING: {
                if (this.field_70146_Z.nextInt(6) == 0) {
                    this.selectNewBehaviour();
                    break;
                }
                break;
            }
            case CIRCLE_PLAYER: {
                if (this.field_70146_Z.nextInt(6) == 0) {
                    this.selectNewBehaviour();
                    break;
                }
                if (this.field_70146_Z.nextInt(4) == 0) {
                    this.circleDirection *= -1.0f;
                    break;
                }
                break;
            }
            case LOW_HEALTH_STRATEGY: {
                if (this.field_70146_Z.nextInt(6) == 0 && this.func_110143_aJ() >= this.func_110138_aP() * 0.2f) {
                    this.selectNewBehaviour();
                }
                if (damageSource.func_76346_g() instanceof EntityPlayer && this.attackInProgress != 4) {
                    int escape = 0;
                    for (boolean flag = false; !flag && escape < 50; ++escape) {
                        this.targetX = this.homeX + (this.field_70146_Z.nextDouble() - 0.5) * 260.0;
                        this.targetY = this.homeY + 20 + (this.field_70146_Z.nextDouble() - 0.5) * 50.0;
                        this.targetZ = this.homeZ + (this.field_70146_Z.nextDouble() - 0.5) * 260.0;
                        if (this.func_70032_d(damageSource.func_76364_f()) >= 70.0f) {
                            flag = true;
                        }
                    }
                    this.target = null;
                    break;
                }
                break;
            }
            case FIREBOMB: {
                if ((this.target == null && Utils.getDistanceAtoB(this.field_70165_t, this.field_70163_u, this.field_70161_v, (double)this.homeX, (double)(this.homeY + 30), (double)this.homeZ) <= 3.0) || this.field_70146_Z.nextInt(5) == 0) {
                    this.selectNewBehaviour();
                }
                if (!(damageSource.func_76346_g() instanceof EntityPlayer) || damageSource.func_76346_g() == this.target || this.field_70170_p.func_72933_a(new Vec3d(this.field_70165_t, this.field_70163_u, this.field_70161_v), new Vec3d(damageSource.func_76346_g().field_70165_t, damageSource.func_76346_g().field_70163_u, damageSource.func_76346_g().field_70161_v)) != null) {
                    break;
                }
                this.target = damageSource.func_76346_g();
                if (this.target instanceof EntityLivingBase) {
                    ForgeHooks.onLivingSetAttackTarget((EntityLivingBase)this, (EntityLivingBase)this.target);
                    break;
                }
                break;
            }
        }
        if ((damageSource.func_76346_g() instanceof EntityPlayer || damageSource.func_94541_c()) && this.healingChaosCrystal == null) {
            super.func_70097_a(damageSource, dmg);
        }
        else if (damageSource.func_76346_g() instanceof EntityPlayer) {
            ((EntityPlayer)damageSource.func_76346_g()).func_145747_a(new TextComponentTranslation("msg.de.guardianAttackBlocked.txt", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.DARK_PURPLE)));
        }
        return true;
    }
    
    @Override
    protected void func_70609_aI() {
        if (this.deathTicks == 0) {
            TileEntity tile = this.field_70170_p.func_175625_s(new BlockPos(this.homeX, this.homeY, this.homeZ));
            if (tile instanceof TileChaosCrystal) {
                ((TileChaosCrystal)tile).setDefeated();
            }
            else {
                boolean breac = false;
                for (int x = this.homeX - 100; x < this.homeX + 100; ++x) {
                    for (int y = this.homeY - 100; y < this.homeY + 100; ++y) {
                        if (y >= 0) {
                            if (y <= 255) {
                                for (int z = this.homeZ - 100; z < this.homeZ + 100; ++z) {
                                    tile = this.field_70170_p.func_175625_s(new BlockPos(x, y, z));
                                    if (tile instanceof TileChaosCrystal) {
                                        ((TileChaosCrystal)tile).setDefeated();
                                        breac = true;
                                    }
                                    if (breac) {
                                        break;
                                    }
                                }
                                if (breac) {
                                    break;
                                }
                            }
                        }
                    }
                    if (breac) {
                        break;
                    }
                }
            }
        }
        ++this.deathTicks;
        if (this.deathTicks >= 180 && this.deathTicks <= 200) {
            final float f = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.field_70146_Z.nextFloat() - 0.5f) * 4.0f;
            final float f3 = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.field_70165_t + f, this.field_70163_u + 2.0 + f2, this.field_70161_v + f3, 0.0, 0.0, 0.0, new int[0]);
        }
        if (this.deathTicks == 1) {
            this.field_70170_p.func_184134_a(this.field_70165_t, this.field_70163_u, this.field_70161_v, SoundEvents.field_187522_aL, SoundCategory.HOSTILE, 50.0f, 1.0f, false);
        }
        if (this.func_70011_f((double)this.homeX, (double)this.homeY, (double)this.homeZ) < 20.0 && this.deathTicks % 2 == 0) {
            final EntityLightningBolt bolt = new EntityLightningBolt(this.field_70170_p, (double)this.homeX, (double)(this.homeY + 1), (double)this.homeZ, true);
            bolt.field_70158_ak = true;
            this.field_70170_p.func_72942_c((Entity)bolt);
        }
        if (this.func_70011_f((double)this.homeX, (double)this.homeY, (double)this.homeZ) < 5.0 && !this.field_70170_p.field_72995_K) {
            int i = 200000;
            while (i > 0) {
                final int j = EntityXPOrb.func_70527_a(i);
                i -= j;
                this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, j));
            }
            this.updateCrystals();
            for (final EntityGuardianCrystal crystal : this.crystals) {
                crystal.setDeathTimer();
            }
            this.func_70106_y();
        }
    }
    
    private void collideWithEntities(final List par1List) {
    }
    
    private void attackEntitiesInList(final List par1List) {
        if (this.behaviour == EnumBehaviour.CHARGING) {
            boolean hasAttacked = false;
            for (int i = 0; i < par1List.size(); ++i) {
                final Entity entity = par1List.get(i);
                if (entity instanceof EntityPlayer) {
                    entity.func_70097_a((DamageSource)new DEDamageSources.DamageSourceChaos((Entity)this), 50.0f);
                    hasAttacked = true;
                }
            }
            if (hasAttacked && this.field_70146_Z.nextInt(2) == 0) {
                this.behaviour = EnumBehaviour.GUARDING;
            }
        }
    }
    
    private void updateDragonEnderCrystal() {
        if (this.field_70170_p.field_72995_K) {
            final BlockPos pos = this.getCrystalPos();
            if (this.healingChaosCrystal == null && pos != null && this.field_70173_aa % 10 == 0) {
                final List<EntityGuardianCrystal> list = this.field_70170_p.func_72872_a((Class)EntityGuardianCrystal.class, new AxisAlignedBB(pos.func_177982_a(-2, -2, -2), pos.func_177982_a(3, 3, 3)));
                if (list.size() > 0) {
                    this.healingChaosCrystal = list.get(0);
                }
            }
            else if (this.healingChaosCrystal != null && (pos == null || Utils.getDistanceSq(this.healingChaosCrystal.field_70165_t, this.healingChaosCrystal.field_70163_u, this.healingChaosCrystal.field_70161_v, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p()) > 10.0)) {
                this.healingChaosCrystal = null;
            }
            return;
        }
        if (this.func_110143_aJ() <= 0.0f) {
            this.healingChaosCrystal = null;
            this.setCrystalPos(null);
            return;
        }
        if (this.healingChaosCrystal != null) {
            if (!this.healingChaosCrystal.isAlive()) {
                this.func_70965_a(this.dragonPartHead, DamageSource.func_94539_a((Explosion)null), 10.0f);
                this.healingChaosCrystal = null;
            }
            else if (this.field_70173_aa % 10 == 0 && this.func_110143_aJ() < this.func_110138_aP()) {
                this.func_70606_j(this.func_110143_aJ() + 2.0f);
            }
        }
        if (this.field_70146_Z.nextInt(10) == 0) {
            EntityGuardianCrystal closest = null;
            for (final EntityGuardianCrystal crystal : this.crystals) {
                if (crystal.isAlive() && (closest == null || this.func_70032_d((Entity)crystal) < this.func_70032_d((Entity)closest))) {
                    closest = crystal;
                }
            }
            this.healingChaosCrystal = closest;
            if (this.healingChaosCrystal != null) {
                this.setCrystalPos(new BlockPos((int)Math.floor(this.healingChaosCrystal.field_70165_t), (int)Math.floor(this.healingChaosCrystal.field_70163_u), (int)Math.floor(this.healingChaosCrystal.field_70161_v)));
            }
            else {
                this.setCrystalPos(null);
            }
        }
    }
    
    private float simplifyAngle(final double par1) {
        return (float)MathHelper.func_76138_g(par1);
    }
    
    private boolean destroyBlocksInAABB(final AxisAlignedBB par1AxisAlignedBB) {
        final int i = MathHelper.func_76128_c(par1AxisAlignedBB.field_72340_a);
        final int j = MathHelper.func_76128_c(par1AxisAlignedBB.field_72338_b);
        final int k = MathHelper.func_76128_c(par1AxisAlignedBB.field_72339_c);
        final int l = MathHelper.func_76128_c(par1AxisAlignedBB.field_72336_d);
        final int i2 = MathHelper.func_76128_c(par1AxisAlignedBB.field_72337_e);
        final int j2 = MathHelper.func_76128_c(par1AxisAlignedBB.field_72334_f);
        boolean flag = false;
        boolean flag2 = false;
        for (int x = i; x <= l; ++x) {
            for (int y = j; y <= i2; ++y) {
                for (int z = k; z <= j2; ++z) {
                    final BlockPos pos = new BlockPos(x, y, z);
                    final IBlockState state = this.field_70170_p.func_180495_p(pos);
                    final Block block = state.func_177230_c();
                    if (!this.field_70170_p.func_175623_d(pos) && !EntityChaosGuardian.DESTRUCTION_BLACKLIST.contains(block)) {
                        if (block.canEntityDestroy(state, (IBlockAccess)this.field_70170_p, pos, (Entity)this) && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
                            flag2 = (this.field_70170_p.func_175698_g(pos) || flag2);
                        }
                        else {
                            flag = true;
                        }
                    }
                }
            }
        }
        if (flag2) {
            final double d1 = par1AxisAlignedBB.field_72340_a + (par1AxisAlignedBB.field_72336_d - par1AxisAlignedBB.field_72340_a) * this.field_70146_Z.nextFloat();
            final double d2 = par1AxisAlignedBB.field_72338_b + (par1AxisAlignedBB.field_72337_e - par1AxisAlignedBB.field_72338_b) * this.field_70146_Z.nextFloat();
            final double d3 = par1AxisAlignedBB.field_72339_c + (par1AxisAlignedBB.field_72334_f - par1AxisAlignedBB.field_72339_c) * this.field_70146_Z.nextFloat();
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, d1, d2, d3, 0.0, 0.0, 0.0, new int[0]);
        }
        return flag;
    }
    
    private void spawnEgg() {
    }
    
    private void createEnderPortal(final int par1, final int par2) {
    }
    
    public NBTTagCompound func_189511_e(final NBTTagCompound compound) {
        super.func_189511_e(compound);
        compound.func_74768_a("HomeXCoord", this.homeX);
        compound.func_74768_a("HomeYCoord", this.homeY);
        compound.func_74768_a("HomeZCoord", this.homeZ);
        compound.func_74778_a("Behaviour", this.behaviour.name());
        compound.func_74757_a("HomeSet", this.homeSet);
        final int chunkX = MathHelper.func_76128_c(this.field_70165_t / 16.0);
        final int chunkZ = MathHelper.func_76128_c(this.field_70161_v / 16.0);
        return compound;
    }
    
    public void func_70020_e(final NBTTagCompound compound) {
        super.func_70020_e(compound);
        this.homeX = compound.func_74762_e("HomeXCoord");
        this.homeY = compound.func_74762_e("HomeYCoord");
        this.homeZ = compound.func_74762_e("HomeZCoord");
        if (compound.func_74764_b("Behaviour")) {
            this.behaviour = EnumBehaviour.valueOf(compound.func_74779_i("Behaviour"));
        }
        this.homeSet = compound.func_74767_n("HomeSet");
        this.targetX = this.homeX;
        this.targetZ = this.homeZ;
        final int chunkX = MathHelper.func_76128_c(this.field_70165_t / 16.0);
        final int chunkZ = MathHelper.func_76128_c(this.field_70161_v / 16.0);
    }
    
    protected boolean func_70692_ba() {
        return false;
    }
    
    @Override
    protected void func_70623_bb() {
    }
    
    @Override
    public boolean func_70097_a(final DamageSource damageSource, final float dmg) {
        return super.func_70097_a(damageSource, dmg);
    }
    
    @Nullable
    public Entity func_184204_a(final int dimensionIn) {
        return (Entity)this;
    }
    
    public void setCrystalPos(@Nullable final BlockPos pos) {
        this.func_184212_Q().func_187227_b((DataParameter)EntityChaosGuardian.CRYSTAL_POSITION, (Object)Optional.fromNullable((Object)pos));
    }
    
    @Nullable
    public BlockPos getCrystalPos() {
        return (BlockPos)((Optional)this.func_184212_Q().func_187225_a((DataParameter)EntityChaosGuardian.CRYSTAL_POSITION)).orNull();
    }
    
    public void func_184178_b(final EntityPlayerMP player) {
        super.func_184178_b(player);
        this.bossInfo.func_186760_a(player);
    }
    
    public void func_184203_c(final EntityPlayerMP player) {
        super.func_184203_c(player);
        this.bossInfo.func_186761_b(player);
    }
    
    public boolean func_184222_aU() {
        return false;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return null;
    }
    
    public double func_70042_X() {
        return this.field_70131_O * 0.37;
    }
    
    static {
        DESTRUCTION_BLACKLIST = (List)ImmutableList.of((Object)Blocks.field_150377_bs, (Object)Blocks.field_150343_Z);
        CRYSTAL_POSITION = EntityDataManager.func_187226_a((Class)EntityChaosGuardian.class, DataSerializers.field_187201_k);
        weightedAttacks = Lists.newArrayList((Object[])new WeightedAttack[] { new WeightedAttack(16, 0), new WeightedAttack(14, 1), new WeightedAttack(12, 2), new WeightedAttack(10, 3) });
        weightedLowHealthAttaxks = Lists.newArrayList((Object[])new WeightedAttack[] { new WeightedAttack(5, 1), new WeightedAttack(5, 4), new WeightedAttack(10, 2), new WeightedAttack(15, 3) });
        weightedBehaviours = Lists.newArrayList((Object[])new WeightedBehaviour[] { new WeightedBehaviour(1, EnumBehaviour.LOW_HEALTH_STRATEGY), new WeightedBehaviour(10, EnumBehaviour.GUARDING), new WeightedBehaviour(4, EnumBehaviour.CHARGING), new WeightedBehaviour(12, EnumBehaviour.FIREBOMB), new WeightedBehaviour(20, EnumBehaviour.CIRCLE_PLAYER) });
    }
    
    private enum EnumBehaviour
    {
        ROAMING(1.0f), 
        GO_HOME(1.3f), 
        GUARDING(0.8f), 
        CHARGING(2.0f), 
        FIREBOMB(1.5f), 
        CIRCLE_PLAYER(1.2f), 
        LOW_HEALTH_STRATEGY(2.0f), 
        DEAD(0.5f);
        
        public float dragonSpeed;
        
        private EnumBehaviour(final float dragonSpeed) {
            this.dragonSpeed = dragonSpeed;
        }
    }
    
    private static class WeightedAttack extends WeightedRandom.Item
    {
        public int attack;
        
        public WeightedAttack(final int weight, final int attack) {
            super(weight);
            this.attack = attack;
        }
    }
    
    private static class WeightedBehaviour extends WeightedRandom.Item
    {
        public EnumBehaviour randomBehaviour;
        
        public WeightedBehaviour(final int weight, final EnumBehaviour randomBehaviour) {
            super(weight);
            this.randomBehaviour = randomBehaviour;
        }
    }
}
