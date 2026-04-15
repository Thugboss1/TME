// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.entity;

import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraft.world.Explosion;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.EntityLiving;

public class EntityDragonOld extends EntityLiving implements IEntityMultiPart, IMob
{
    public double targetX;
    public double targetY;
    public double targetZ;
    public double[][] ringBuffer;
    public int ringBufferIndex;
    public MultiPartEntityPart[] dragonPartArray;
    public MultiPartEntityPart dragonPartHead;
    public MultiPartEntityPart dragonPartBody;
    public MultiPartEntityPart dragonPartTail1;
    public MultiPartEntityPart dragonPartTail2;
    public MultiPartEntityPart dragonPartTail3;
    public MultiPartEntityPart dragonPartWing1;
    public MultiPartEntityPart dragonPartWing2;
    public float prevAnimTime;
    public float animTime;
    public boolean forceNewTarget;
    public boolean slowed;
    private Entity target;
    public int deathTicks;
    public EntityEnderCrystal healingEnderCrystal;
    
    public EntityDragonOld(final World p_i1700_1_) {
        super(p_i1700_1_);
        this.ringBuffer = new double[64][3];
        this.ringBufferIndex = -1;
        this.dragonPartArray = new MultiPartEntityPart[] { this.dragonPartHead = new MultiPartEntityPart((IEntityMultiPart)this, "head", 6.0f, 6.0f), this.dragonPartBody = new MultiPartEntityPart((IEntityMultiPart)this, "body", 8.0f, 8.0f), this.dragonPartTail1 = new MultiPartEntityPart((IEntityMultiPart)this, "tail", 4.0f, 4.0f), this.dragonPartTail2 = new MultiPartEntityPart((IEntityMultiPart)this, "tail", 4.0f, 4.0f), this.dragonPartTail3 = new MultiPartEntityPart((IEntityMultiPart)this, "tail", 4.0f, 4.0f), this.dragonPartWing1 = new MultiPartEntityPart((IEntityMultiPart)this, "wing", 4.0f, 4.0f), this.dragonPartWing2 = new MultiPartEntityPart((IEntityMultiPart)this, "wing", 4.0f, 4.0f) };
        this.func_70606_j(this.func_110138_aP());
        this.func_70105_a(16.0f, 8.0f);
        this.field_70145_X = true;
        this.field_70178_ae = true;
        this.targetY = 100.0;
        this.field_70158_ak = true;
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(200.0);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
    }
    
    public double[] getMovementOffsets(final int p_70974_1_, float p_70974_2_) {
        if (this.func_110143_aJ() <= 0.0f) {
            p_70974_2_ = 0.0f;
        }
        p_70974_2_ = 1.0f - p_70974_2_;
        final int j = this.ringBufferIndex - p_70974_1_ * 1 & 0x3F;
        final int k = this.ringBufferIndex - p_70974_1_ * 1 - 1 & 0x3F;
        final double[] adouble = new double[3];
        double d0 = this.ringBuffer[j][0];
        double d2 = MathHelper.func_76138_g(this.ringBuffer[k][0] - d0);
        adouble[0] = d0 + d2 * p_70974_2_;
        d0 = this.ringBuffer[j][1];
        d2 = this.ringBuffer[k][1] - d0;
        adouble[1] = d0 + d2 * p_70974_2_;
        adouble[2] = this.ringBuffer[j][2] + (this.ringBuffer[k][2] - this.ringBuffer[j][2]) * p_70974_2_;
        return adouble;
    }
    
    public void func_70636_d() {
    }
    
    private void updateDragonEnderCrystal() {
        if (this.healingEnderCrystal != null) {
            if (this.healingEnderCrystal.field_70128_L) {
                if (!this.field_70170_p.field_72995_K) {
                    this.func_70965_a(this.dragonPartHead, DamageSource.func_94539_a((Explosion)null), 10.0f);
                }
                this.healingEnderCrystal = null;
            }
            else if (this.field_70173_aa % 10 == 0 && this.func_110143_aJ() < this.func_110138_aP()) {
                this.func_70606_j(this.func_110143_aJ() + 1.0f);
            }
        }
        if (this.field_70146_Z.nextInt(10) == 0) {
            final float f = 32.0f;
            final List list = this.field_70170_p.func_72872_a((Class)EntityEnderCrystal.class, this.func_174813_aQ().func_72314_b((double)f, (double)f, (double)f));
            EntityEnderCrystal entityendercrystal = null;
            double d0 = Double.MAX_VALUE;
            for (final EntityEnderCrystal entityendercrystal2 : list) {
                final double d2 = entityendercrystal2.func_70068_e((Entity)this);
                if (d2 < d0) {
                    d0 = d2;
                    entityendercrystal = entityendercrystal2;
                }
            }
            this.healingEnderCrystal = entityendercrystal;
        }
    }
    
    private void collideWithEntities(final List p_70970_1_) {
        final double d0 = (this.dragonPartBody.func_174813_aQ().field_72340_a + this.dragonPartBody.func_174813_aQ().field_72336_d) / 2.0;
        final double d2 = (this.dragonPartBody.func_174813_aQ().field_72339_c + this.dragonPartBody.func_174813_aQ().field_72334_f) / 2.0;
        for (final Entity entity : p_70970_1_) {
            if (entity instanceof EntityLivingBase) {
                final double d3 = entity.field_70165_t - d0;
                final double d4 = entity.field_70161_v - d2;
                final double d5 = d3 * d3 + d4 * d4;
                entity.func_70024_g(d3 / d5 * 4.0, 0.20000000298023224, d4 / d5 * 4.0);
            }
        }
    }
    
    private void attackEntitiesInList(final List p_70971_1_) {
        for (int i = 0; i < p_70971_1_.size(); ++i) {
            final Entity entity = p_70971_1_.get(i);
            if (entity instanceof EntityLivingBase) {
                entity.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 10.0f);
            }
        }
    }
    
    private void setNewTarget() {
        this.forceNewTarget = false;
        if (this.field_70146_Z.nextInt(2) == 0 && !this.field_70170_p.field_73010_i.isEmpty()) {
            this.target = this.field_70170_p.field_73010_i.get(this.field_70146_Z.nextInt(this.field_70170_p.field_73010_i.size()));
        }
        else {
            boolean flag = false;
            do {
                this.targetX = 0.0;
                this.targetY = 70.0f + this.field_70146_Z.nextFloat() * 50.0f;
                this.targetZ = 0.0;
                this.targetX += this.field_70146_Z.nextFloat() * 120.0f - 60.0f;
                this.targetZ += this.field_70146_Z.nextFloat() * 120.0f - 60.0f;
                final double d0 = this.field_70165_t - this.targetX;
                final double d2 = this.field_70163_u - this.targetY;
                final double d3 = this.field_70161_v - this.targetZ;
                flag = (d0 * d0 + d2 * d2 + d3 * d3 > 100.0);
            } while (!flag);
            this.target = null;
        }
    }
    
    private float simplifyAngle(final double p_70973_1_) {
        return (float)MathHelper.func_76138_g(p_70973_1_);
    }
    
    private boolean destroyBlocksInAABB(final AxisAlignedBB p_70972_1_) {
        final int i = MathHelper.func_76128_c(p_70972_1_.field_72340_a);
        final int j = MathHelper.func_76128_c(p_70972_1_.field_72338_b);
        final int k = MathHelper.func_76128_c(p_70972_1_.field_72339_c);
        final int l = MathHelper.func_76128_c(p_70972_1_.field_72336_d);
        final int i2 = MathHelper.func_76128_c(p_70972_1_.field_72337_e);
        final int j2 = MathHelper.func_76128_c(p_70972_1_.field_72334_f);
        boolean flag = false;
        boolean flag2 = false;
        for (int k2 = i; k2 <= l; ++k2) {
            for (int l2 = j; l2 <= i2; ++l2) {
                for (int i3 = k; i3 <= j2; ++i3) {
                    final BlockPos pos = new BlockPos(k2, l2, i3);
                    final IBlockState state = this.field_70170_p.func_180495_p(pos);
                    if (!this.field_70170_p.func_175623_d(pos)) {
                        if (state.func_177230_c().canEntityDestroy(state, (IBlockAccess)this.field_70170_p, pos, (Entity)this) && this.field_70170_p.func_82736_K().func_82766_b("mobGriefing")) {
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
            final double d1 = p_70972_1_.field_72340_a + (p_70972_1_.field_72336_d - p_70972_1_.field_72340_a) * this.field_70146_Z.nextFloat();
            final double d2 = p_70972_1_.field_72338_b + (p_70972_1_.field_72337_e - p_70972_1_.field_72338_b) * this.field_70146_Z.nextFloat();
            final double d3 = p_70972_1_.field_72339_c + (p_70972_1_.field_72334_f - p_70972_1_.field_72339_c) * this.field_70146_Z.nextFloat();
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, d1, d2, d3, 0.0, 0.0, 0.0, new int[0]);
        }
        return flag;
    }
    
    public World func_82194_d() {
        return this.field_70170_p;
    }
    
    public boolean func_70965_a(final MultiPartEntityPart p_70965_1_, final DamageSource p_70965_2_, float p_70965_3_) {
        if (p_70965_1_ != this.dragonPartHead) {
            p_70965_3_ = p_70965_3_ / 4.0f + 1.0f;
        }
        final float f1 = this.field_70177_z * 3.1415927f / 180.0f;
        final float f2 = MathHelper.func_76126_a(f1);
        final float f3 = MathHelper.func_76134_b(f1);
        this.targetX = this.field_70165_t + f2 * 5.0f + (this.field_70146_Z.nextFloat() - 0.5f) * 2.0f;
        this.targetY = this.field_70163_u + this.field_70146_Z.nextFloat() * 3.0f + 1.0;
        this.targetZ = this.field_70161_v - f3 * 5.0f + (this.field_70146_Z.nextFloat() - 0.5f) * 2.0f;
        this.target = null;
        if (p_70965_2_.func_76346_g() instanceof EntityPlayer || p_70965_2_.func_94541_c()) {
            this.func_70097_a(p_70965_2_, p_70965_3_);
        }
        return true;
    }
    
    public boolean func_70097_a(final DamageSource p_70097_1_, final float p_70097_2_) {
        return super.func_70097_a(p_70097_1_, p_70097_2_);
    }
    
    protected void func_70609_aI() {
        ++this.deathTicks;
        if (this.deathTicks >= 180 && this.deathTicks <= 200) {
            final float f = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.field_70146_Z.nextFloat() - 0.5f) * 4.0f;
            final float f3 = (this.field_70146_Z.nextFloat() - 0.5f) * 8.0f;
            this.field_70170_p.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.field_70165_t + f, this.field_70163_u + 2.0 + f2, this.field_70161_v + f3, 0.0, 0.0, 0.0, new int[0]);
        }
        if (!this.field_70170_p.field_72995_K) {
            if (this.deathTicks > 150 && this.deathTicks % 5 == 0) {
                int i = 1000;
                while (i > 0) {
                    final int j = EntityXPOrb.func_70527_a(i);
                    i -= j;
                    this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, j));
                }
            }
            if (this.deathTicks == 1) {
                this.field_70170_p.func_175669_a(1018, new BlockPos((Entity)this), 0);
            }
        }
        this.func_70091_d(MoverType.SELF, 0.0, 0.10000000149011612, 0.0);
        final float n = this.field_70177_z + 20.0f;
        this.field_70177_z = n;
        this.field_70761_aq = n;
        if (this.deathTicks == 200 && !this.field_70170_p.field_72995_K) {
            int i = 2000;
            while (i > 0) {
                final int j = EntityXPOrb.func_70527_a(i);
                i -= j;
                this.field_70170_p.func_72838_d((Entity)new EntityXPOrb(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, j));
            }
            this.createEnderPortal(MathHelper.func_76128_c(this.field_70165_t), MathHelper.func_76128_c(this.field_70161_v));
            this.func_70106_y();
        }
    }
    
    private void createEnderPortal(final int p_70975_1_, final int p_70975_2_) {
    }
    
    protected void func_70623_bb() {
    }
    
    public Entity[] func_70021_al() {
        return (Entity[])this.dragonPartArray;
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public SoundCategory func_184176_by() {
        return SoundCategory.HOSTILE;
    }
    
    protected SoundEvent func_184601_bQ(final DamageSource p_184601_1_) {
        return SoundEvents.field_187526_aP;
    }
    
    protected float func_70599_aP() {
        return 5.0f;
    }
}
