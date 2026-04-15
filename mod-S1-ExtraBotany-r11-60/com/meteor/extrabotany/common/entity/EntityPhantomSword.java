// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.util.math.AxisAlignedBB;
import com.meteor.extrabotany.common.item.ModItems;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import vazkii.botania.common.Botania;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.network.datasync.DataParameter;

public class EntityPhantomSword extends EntityThrowableCopy
{
    private static final String TAG_VARIETY = "variety";
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_PITCH = "pitch";
    private static final String TAG_TARGETPOS = "targetpos";
    private static final String TAG_DELAY = "delay";
    private static final String TAG_FAKE = "fake";
    private static final DataParameter<Integer> VARIETY;
    private static final DataParameter<Integer> DELAY;
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Float> PITCH;
    private static final DataParameter<BlockPos> TARGET_POS;
    private static final DataParameter<Boolean> FAKE;
    private static final float[][] rgb;
    private EntityLivingBase thrower;
    
    public EntityPhantomSword(final World worldIn) {
        super(worldIn);
    }
    
    public EntityPhantomSword(final World world, final EntityLivingBase thrower, final BlockPos targetpos) {
        super(world, thrower);
        this.thrower = thrower;
        this.setTargetPos(targetpos);
        this.setVariety((int)(10.0 * Math.random()));
        final double range = 13.0;
        final double k = 1.8849556670552816 * Math.random();
        final double j = -3.141592653589793 + 6.283185307179586 * Math.random();
        final double x = targetpos.func_177958_n() + range * Math.sin(k) * Math.cos(j);
        final double y = targetpos.func_177956_o() + range * Math.cos(k);
        final double z = targetpos.func_177952_p() + range * Math.sin(k) * Math.sin(j);
        this.func_70107_b(x, y, z);
        this.faceEntity(targetpos);
        final Vec3d vec = new Vec3d(this.getTargetPos().func_177958_n() - this.field_70165_t, this.getTargetPos().func_177956_o() - this.field_70163_u, this.getTargetPos().func_177952_p() - this.field_70161_v).func_72432_b();
        this.field_70159_w = vec.field_72450_a * 1.0499999523162842;
        this.field_70181_x = vec.field_72448_b * 1.0499999523162842;
        this.field_70179_y = vec.field_72449_c * 1.0499999523162842;
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.VARIETY, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.DELAY, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.PITCH, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.TARGET_POS, (Object)BlockPos.field_177992_a);
        this.field_70180_af.func_187214_a((DataParameter)EntityPhantomSword.FAKE, (Object)false);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    public void func_70071_h_() {
        if (this.getDelay() > 0) {
            this.setDelay(this.getDelay() - 1);
            return;
        }
        final EntityLivingBase thrower = this.getThrower();
        if (this.field_70173_aa >= 26) {
            this.func_70106_y();
        }
        if (this.getFake()) {
            this.field_70159_w = 0.0;
            this.field_70181_x = 0.0;
            this.field_70179_y = 0.0;
            return;
        }
        if (!this.getFake() && !this.field_70170_p.field_72995_K && (thrower == null || !(thrower instanceof EntityPlayer) || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        super.func_70071_h_();
        final EntityPlayer player = (EntityPlayer)thrower;
        Botania.proxy.wispFX(this.field_70165_t, this.field_70163_u, this.field_70161_v, EntityPhantomSword.rgb[this.getVariety()][0], EntityPhantomSword.rgb[this.getVariety()][1], EntityPhantomSword.rgb[this.getVariety()][2], 0.25f, 0.0f);
        if (!this.field_70170_p.field_72995_K && !this.getFake() && this.field_70173_aa % 6 == 0) {
            final EntityPhantomSword illusion = new EntityPhantomSword(this.field_70170_p);
            illusion.thrower = this.thrower;
            illusion.setFake(true);
            illusion.setRotation(this.getRotation());
            illusion.setPitch(this.getPitch());
            illusion.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
            illusion.setVariety(this.getVariety());
            this.field_70170_p.func_72838_d((Entity)illusion);
        }
        if (!this.field_70170_p.field_72995_K) {
            final double speed = player.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e();
            final float dmg = (!player.func_184614_ca().func_190926_b() && player.func_184614_ca().func_77973_b() == ModItems.firstfractal) ? ((float)(player.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e() * Math.min(1.0 + speed, 2.0))) : 10.0f;
            final float pP = 0.65f;
            final float mP = 0.3f;
            final float tP = Math.max(0.0f, 1.0f - pP - mP);
            final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t, this.field_70163_u, this.field_70161_v, this.field_70142_S, this.field_70137_T, this.field_70136_U).func_186662_g(2.0);
            final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            for (final EntityLivingBase living : entities) {
                if (living == thrower) {
                    continue;
                }
                if (living instanceof EntityAnimal) {
                    continue;
                }
                if (living.field_70172_ad > 5) {
                    continue;
                }
                ExtraBotanyAPI.dealTrueDamage((EntityLivingBase)player, living, dmg * tP);
                living.func_70097_a(DamageSource.field_76376_m, dmg * mP);
                attackedFrom(living, player, dmg * pP);
            }
        }
    }
    
    public static void attackedFrom(final EntityLivingBase target, final EntityPlayer player, final float i) {
        if (player != null) {
            target.func_70097_a(DamageSource.func_76365_a(player), i);
        }
        else {
            target.func_70097_a(DamageSource.field_76377_j, i);
        }
    }
    
    @Override
    protected void onImpact(final RayTraceResult result) {
    }
    
    public void faceEntity(final BlockPos target) {
        final double d0 = target.func_177958_n() - this.field_70165_t;
        final double d2 = target.func_177952_p() - this.field_70161_v;
        final double d3 = target.func_177956_o() - this.field_70163_u;
        final double d4 = MathHelper.func_76133_a(d0 * d0 + d2 * d2);
        final float f = (float)(MathHelper.func_181159_b(d2, d0) * 57.29577951308232) - 90.0f;
        final float f2 = (float)(-(MathHelper.func_181159_b(d3, d4) * 57.29577951308232));
        this.field_70125_A = this.updateRotation(this.field_70125_A, f2, 360.0f);
        this.field_70177_z = this.updateRotation(this.field_70177_z, f, 360.0f);
        this.setPitch(-this.field_70125_A);
        this.setRotation(MathHelper.func_76142_g(-this.field_70177_z + 180.0f));
    }
    
    private float updateRotation(final float angle, final float targetAngle, final float maxIncrease) {
        float f = MathHelper.func_76142_g(targetAngle - angle);
        if (f > maxIncrease) {
            f = maxIncrease;
        }
        if (f < -maxIncrease) {
            f = -maxIncrease;
        }
        return angle + f;
    }
    
    @Override
    public void func_70014_b(@Nonnull final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("variety", this.getVariety());
        cmp.func_74768_a("delay", this.getDelay());
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_74776_a("pitch", this.getPitch());
        cmp.func_74772_a("targetpos", this.getTargetPos().func_177986_g());
        cmp.func_74757_a("fake", this.getFake());
    }
    
    @Override
    public void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setVariety(cmp.func_74762_e("variety"));
        this.setDelay(cmp.func_74762_e("delay"));
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setPitch(cmp.func_74760_g("pitch"));
        this.setTargetPos(BlockPos.func_177969_a(cmp.func_74763_f("targetpos")));
        this.setFake(cmp.func_74767_n("fake"));
    }
    
    public int getVariety() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.VARIETY);
    }
    
    public void setVariety(final int var) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.VARIETY, (Object)var);
    }
    
    public int getDelay() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.DELAY);
    }
    
    public void setDelay(final int var) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.DELAY, (Object)var);
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.ROTATION, (Object)rot);
    }
    
    public float getPitch() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.PITCH);
    }
    
    public void setPitch(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.PITCH, (Object)rot);
    }
    
    public boolean getFake() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.FAKE);
    }
    
    public void setFake(final boolean rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.FAKE, (Object)rot);
    }
    
    public BlockPos getTargetPos() {
        return (BlockPos)this.field_70180_af.func_187225_a((DataParameter)EntityPhantomSword.TARGET_POS);
    }
    
    public void setTargetPos(final BlockPos pos) {
        this.field_70180_af.func_187227_b((DataParameter)EntityPhantomSword.TARGET_POS, (Object)pos);
    }
    
    static {
        VARIETY = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187192_b);
        DELAY = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187192_b);
        ROTATION = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187193_c);
        PITCH = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187193_c);
        TARGET_POS = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187200_j);
        FAKE = EntityDataManager.func_187226_a((Class)EntityPhantomSword.class, DataSerializers.field_187198_h);
        rgb = new float[][] { { 0.82f, 0.2f, 0.58f }, { 0.0f, 0.71f, 0.1f }, { 0.74f, 0.07f, 0.32f }, { 0.01f, 0.45f, 0.8f }, { 0.05f, 0.39f, 0.9f }, { 0.38f, 0.34f, 0.42f }, { 0.41f, 0.31f, 0.14f }, { 0.92f, 0.92f, 0.21f }, { 0.61f, 0.92f, 0.98f }, { 0.18f, 0.45f, 0.43f } };
    }
}
