// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.entity.monster;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.DamageSource;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.monster.EntityMob;

public abstract class EntityElemental extends EntityMob
{
    private static final DataParameter<Boolean> ATTACK_MODE;
    protected int SOUND_AMBIENT_FREQUENCY;
    protected float heightOffset;
    protected int heightOffsetUpdateTime;
    protected EnumParticleTypes ambientParticle;
    protected SoundEvent ambientSound;
    
    public EntityElemental(final World world) {
        super(world);
        this.SOUND_AMBIENT_FREQUENCY = 400;
        this.heightOffset = 0.5f;
        this.field_70728_aV = 10;
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.23000000417232513);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(48.0);
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityElemental.ATTACK_MODE, (Object)false);
    }
    
    protected void func_70619_bc() {
        --this.heightOffsetUpdateTime;
        if (this.heightOffsetUpdateTime <= 0) {
            this.heightOffsetUpdateTime = 100;
            this.heightOffset = 0.5f + (float)this.field_70146_Z.nextGaussian() * 3.0f;
        }
        final EntityLivingBase target = this.func_70638_az();
        if (target != null && target.field_70163_u + target.func_70047_e() > this.field_70163_u + this.func_70047_e() + this.heightOffset) {
            this.field_70181_x += (0.30000001192092896 - this.field_70181_x) * 0.30000001192092896;
        }
        super.func_70619_bc();
    }
    
    protected boolean func_70814_o() {
        if (!this.restrictLightLevel()) {
            return true;
        }
        final BlockPos blockpos = new BlockPos(this.field_70165_t, this.func_174813_aQ().field_72338_b, this.field_70161_v);
        if (this.field_70170_p.func_175642_b(EnumSkyBlock.SKY, blockpos) > this.field_70146_Z.nextInt(32)) {
            return false;
        }
        int i = this.field_70170_p.func_175671_l(blockpos);
        if (this.field_70170_p.func_72911_I()) {
            final int j = this.field_70170_p.func_175657_ab();
            this.field_70170_p.func_175692_b(10);
            i = this.field_70170_p.func_175671_l(blockpos);
            this.field_70170_p.func_175692_b(j);
        }
        return i < this.field_70146_Z.nextInt(1 + this.getSpawnLightLevel());
    }
    
    protected SoundEvent func_184639_G() {
        return this.ambientSound;
    }
    
    protected SoundEvent func_184601_bQ(final DamageSource source) {
        return SoundEvents.field_187603_D;
    }
    
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187600_C;
    }
    
    protected abstract boolean restrictLightLevel();
    
    protected abstract int getSpawnLightLevel();
    
    public void func_180430_e(final float distance, final float damageMultiplier) {
    }
    
    public void func_70636_d() {
        if (!this.field_70122_E && this.field_70181_x < 0.0) {
            this.field_70181_x *= 0.6;
        }
        if (ServerHelper.isClientWorld(this.field_70170_p)) {
            for (int i = 0; i < 2; ++i) {
                this.field_70170_p.func_175688_a(this.ambientParticle, this.field_70165_t + (this.field_70146_Z.nextDouble() - 0.5) * this.field_70130_N, this.field_70163_u + this.field_70146_Z.nextDouble() * this.field_70131_O, this.field_70161_v + (this.field_70146_Z.nextDouble() - 0.5) * this.field_70130_N, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        super.func_70636_d();
    }
    
    public void setInAttackMode(final boolean mode) {
        this.field_70180_af.func_187227_b((DataParameter)EntityElemental.ATTACK_MODE, (Object)mode);
    }
    
    static {
        ATTACK_MODE = EntityDataManager.func_187226_a((Class)EntityElemental.class, DataSerializers.field_187198_h);
    }
}
