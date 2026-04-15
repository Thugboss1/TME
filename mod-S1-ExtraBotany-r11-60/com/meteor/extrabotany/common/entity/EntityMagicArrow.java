// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.DamageSource;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;

public class EntityMagicArrow extends EntityThrowableCopy
{
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_LIFE = "life";
    private static final String TAG_ROTATION = "rotation";
    private static final DataParameter<Integer> DAMAGE;
    private static final DataParameter<Integer> LIFE;
    private static final DataParameter<Float> ROTATION;
    
    public EntityMagicArrow(final World worldIn) {
        super(worldIn);
    }
    
    public EntityMagicArrow(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityMagicArrow.DAMAGE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityMagicArrow.LIFE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityMagicArrow.ROTATION, (Object)0.0f);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    protected float getGravityVelocity() {
        return 0.0f;
    }
    
    @Override
    public void func_70071_h_() {
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || !(thrower instanceof EntityPlayer) || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        final EntityPlayer player = (EntityPlayer)thrower;
        if (!this.field_70170_p.field_72995_K) {
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 2.0, this.field_70163_u - 2.0, this.field_70161_v - 2.0, this.field_70142_S + 2.0, this.field_70137_T + 2.0, this.field_70136_U + 2.0);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living == thrower) {
                    continue;
                }
                final double attribute = player.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
                if (living.field_70737_aN != 0) {
                    continue;
                }
                attackedFrom(living, player, (int)(this.getDamage() + attribute * 0.800000011920929));
            }
        }
        super.func_70071_h_();
        Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, 0.1f, 0.85f, 0.1f, 0.2f, 0.0f);
        if (this.field_70173_aa > this.getLife()) {
            this.func_70106_y();
        }
    }
    
    public static void attackedFrom(final EntityLivingBase target, final EntityPlayer player, final int i) {
        if (player != null) {
            target.func_70097_a(DamageSource.func_76365_a(player), (float)i);
        }
        else {
            target.func_70097_a(DamageSource.field_76377_j, (float)i);
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult pos) {
        final EntityLivingBase thrower = this.getThrower();
        if (pos.field_72308_g == null || pos.field_72308_g != thrower) {}
    }
    
    @Override
    public void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("life", this.getLife());
        cmp.func_74768_a("damage", this.getDamage());
        cmp.func_74776_a("rotation", this.getRotation());
    }
    
    @Override
    public void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setLife(cmp.func_74762_e("life"));
        this.setDamage(cmp.func_74762_e("damage"));
        this.setRotation(cmp.func_74760_g("rotation"));
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityMagicArrow.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityMagicArrow.ROTATION, (Object)rot);
    }
    
    public int getLife() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityMagicArrow.LIFE);
    }
    
    public void setLife(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityMagicArrow.LIFE, (Object)delay);
    }
    
    public int getDamage() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityMagicArrow.DAMAGE);
    }
    
    public void setDamage(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntityMagicArrow.DAMAGE, (Object)delay);
    }
    
    public boolean func_70067_L() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    public boolean func_96092_aw() {
        return false;
    }
    
    static {
        DAMAGE = EntityDataManager.func_187226_a((Class)EntityMagicArrow.class, DataSerializers.field_187192_b);
        LIFE = EntityDataManager.func_187226_a((Class)EntityMagicArrow.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntityMagicArrow.class, DataSerializers.field_187193_c);
    }
}
