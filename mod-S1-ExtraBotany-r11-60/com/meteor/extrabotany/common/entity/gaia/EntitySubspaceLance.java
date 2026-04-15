// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.entity.gaia;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import java.util.function.Predicate;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import java.util.Random;
import java.util.ArrayList;
import net.minecraft.util.math.RayTraceResult;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.Botania;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.common.core.helper.MathHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import com.meteor.extrabotany.api.entity.IBossProjectile;
import com.meteor.extrabotany.common.entity.EntityThrowableCopy;

public class EntitySubspaceLance extends EntityThrowableCopy implements IBossProjectile
{
    private static final String TAG_ROTATION = "rotation";
    private static final String TAG_DAMAGE = "damage";
    private static final String TAG_LIFE = "life";
    private static final String TAG_PITCH = "pitch";
    private static final String TAG_LIGHTNING_SEED = "lightningSeed";
    private static final DataParameter<Float> ROTATION;
    private static final DataParameter<Integer> DAMAGE;
    private static final DataParameter<Integer> LIFE;
    private static final DataParameter<Float> PITCH;
    private static final DataParameter<Float> SEED;
    private Status preStatus;
    private Status status;
    
    public EntitySubspaceLance(final World worldIn) {
        super(worldIn);
    }
    
    public EntitySubspaceLance(final World world, final EntityLivingBase thrower) {
        super(world, thrower);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.func_70105_a(0.0f, 0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceLance.ROTATION, (Object)0.0f);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceLance.DAMAGE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceLance.LIFE, (Object)0);
        this.field_70180_af.func_187214_a((DataParameter)EntitySubspaceLance.PITCH, (Object)0.0f);
    }
    
    public boolean func_180427_aV() {
        return true;
    }
    
    @Override
    protected float getGravityVelocity() {
        return 0.15f;
    }
    
    @Override
    public void func_70071_h_() {
        this.preStatus = this.status;
        if (this.status != Status.STANDBY) {
            this.func_70634_a(this.field_70165_t, this.field_70163_u - 0.15000000596046448, this.field_70161_v);
            this.status = this.getStatus();
        }
        else {
            this.field_70179_y = 0.0;
            this.field_70181_x = 0.0;
            this.field_70159_w = 0.0;
        }
        super.func_70071_h_();
        if (this.field_70173_aa > this.getLife()) {
            this.func_70106_y();
        }
        final EntityLivingBase thrower = this.getThrower();
        if (!this.field_70170_p.field_72995_K && (thrower == null || thrower.field_70128_L)) {
            this.func_70106_y();
            return;
        }
        final AxisAlignedBB axis = new AxisAlignedBB(this.field_70165_t - 1.5, this.field_70163_u - 2.0, this.field_70161_v - 1.5, this.field_70142_S + 1.5, this.field_70137_T + 2.0, this.field_70136_U + 1.5);
        final List<EntityLivingBase> entities = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        for (final EntityLivingBase living : entities) {
            if (living == thrower) {
                continue;
            }
            if (living.field_70737_aN != 0 || this.field_70173_aa % 35 != 0 || living.func_110143_aJ() <= 20.0f || this.field_70170_p.field_72995_K || !living.func_70089_S()) {
                continue;
            }
            this.lightning(living);
        }
        final List<EntitySubspaceLance> lances = this.field_70170_p.func_72872_a((Class)EntitySubspaceLance.class, new AxisAlignedBB(this.field_70165_t - 15.0, this.field_70163_u - 15.0, this.field_70161_v - 15.0, this.field_70142_S + 15.0, this.field_70137_T + 15.0, this.field_70136_U + 15.0));
        for (final EntitySubspaceLance lance : lances) {
            final float distance = MathHelper.pointDistanceSpace(this.field_70165_t, this.field_70163_u, this.field_70161_v, lance.field_70165_t, lance.field_70163_u, lance.field_70161_v);
            final Vec3d oldPosVec = new Vec3d(this.field_70165_t, this.field_70163_u + this.field_70131_O / 2.0f + 1.5, this.field_70161_v);
            final Vec3d newPosVec = new Vec3d(lance.field_70165_t, lance.field_70163_u + this.field_70131_O / 2.0f + 1.5, lance.field_70161_v);
            for (final EntityPlayer player : this.getPlayersAround()) {
                final RayTraceResult rtr = player.func_174813_aQ().func_186662_g(0.4).func_72327_a(oldPosVec, newPosVec);
                if (rtr != null && this.field_70173_aa % 5 == 0 && player.func_110143_aJ() > 8.0f) {
                    player.func_70097_a(DamageSource.field_76377_j.func_76348_h().func_151518_m(), 1.2f);
                    player.func_70097_a(DamageSource.field_180137_b.func_76348_h().func_151518_m(), 1.2f);
                    ExtraBotanyAPI.dealTrueDamage(this.getThrower(), (EntityLivingBase)player, 0.4f);
                    player.func_70690_d(new PotionEffect(MobEffects.field_189112_A, 100, 1));
                }
            }
            for (int i = 0; i < distance; ++i) {
                final float x = (float)(this.field_70165_t + (lance.field_70165_t - this.field_70165_t) * i / distance) + 0.5f;
                final float y = (float)(this.field_70163_u + (lance.field_70163_u - this.field_70163_u) * i / distance) + 2.2f;
                final float z = (float)(this.field_70161_v + (lance.field_70161_v - this.field_70161_v) * i / distance) + 0.5f;
                Botania.proxy.sparkleFX((double)x, (double)y, (double)z, 0.1f, 0.0f, 1.0f, 1.2f, 5);
            }
        }
    }
    
    public void lightning(final EntityLivingBase entity) {
        final double range = 8.0;
        final List<EntityLivingBase> alreadyTargetedEntities = new ArrayList<EntityLivingBase>();
        int dmg = 4;
        final Predicate<Entity> selector = e -> e instanceof EntityLivingBase && !alreadyTargetedEntities.contains(e);
        final Random rand = new Random();
        EntityLivingBase lightningSource = entity;
        if (lightningSource == null) {
            return;
        }
        for (int hops = entity.field_70170_p.func_72911_I() ? 10 : 4, i = 0; i < hops; ++i) {
            final List<Entity> entities = entity.field_70170_p.func_175674_a((Entity)lightningSource, new AxisAlignedBB(lightningSource.field_70165_t - range, lightningSource.field_70163_u - range, lightningSource.field_70161_v - range, lightningSource.field_70165_t + range, lightningSource.field_70163_u + range, lightningSource.field_70161_v + range), selector::test);
            if (entities.isEmpty()) {
                break;
            }
            final EntityLivingBase target = (EntityLivingBase)entities.get(rand.nextInt(entities.size()));
            if (!(target instanceof EntityVoidHerrscher)) {
                if (target.func_110143_aJ() > 10.0f) {
                    ExtraBotanyAPI.dealTrueDamage(this.getThrower(), target, dmg + target.func_110138_aP() * 0.1f);
                }
                target.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 100, 1));
            }
            Botania.proxy.lightningFX(Vector3.fromEntityCenter((Entity)lightningSource), Vector3.fromEntityCenter((Entity)target), 1.0f, 96708, 11198463);
            alreadyTargetedEntities.add(target);
            lightningSource = target;
            --dmg;
        }
    }
    
    public List<EntityPlayer> getPlayersAround() {
        final BlockPos source = this.func_180425_c();
        final float range = 24.0f;
        return this.field_70170_p.func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(source.func_177958_n() + 0.5 - range, source.func_177956_o() + 0.5 - range, source.func_177952_p() + 0.5 - range, source.func_177958_n() + 0.5 + range, source.func_177956_o() + 0.5 + range, source.func_177952_p() + 0.5 + range));
    }
    
    public static void attackedFrom(final EntityLivingBase target, final EntityLivingBase player, final int i) {
        if (player != null && player instanceof EntityPlayer) {
            target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)player), (float)i);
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
        cmp.func_74776_a("rotation", this.getRotation());
        cmp.func_74768_a("life", this.getLife());
        cmp.func_74768_a("damage", this.getDamage());
        cmp.func_74776_a("pitch", this.getPitch());
    }
    
    @Override
    public void func_70037_a(@Nonnull final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.setRotation(cmp.func_74760_g("rotation"));
        this.setLife(cmp.func_74762_e("life"));
        this.setDamage(cmp.func_74762_e("damage"));
        this.setPitch(cmp.func_74760_g("pitch"));
    }
    
    public float getRotation() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceLance.ROTATION);
    }
    
    public void setRotation(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceLance.ROTATION, (Object)rot);
    }
    
    public float getPitch() {
        return (float)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceLance.PITCH);
    }
    
    public void setPitch(final float rot) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceLance.PITCH, (Object)rot);
    }
    
    public int getLife() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceLance.LIFE);
    }
    
    public void setLife(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceLance.LIFE, (Object)delay);
    }
    
    public int getDamage() {
        return (int)this.field_70180_af.func_187225_a((DataParameter)EntitySubspaceLance.DAMAGE);
    }
    
    public void setDamage(final int delay) {
        this.field_70180_af.func_187227_b((DataParameter)EntitySubspaceLance.DAMAGE, (Object)delay);
    }
    
    private Status getStatus() {
        if (this.field_70170_p.func_180495_p(this.func_180425_c().func_177963_a(0.0, -1.899999976158142, 0.0)).func_177230_c() != Blocks.field_150350_a) {
            return Status.STANDBY;
        }
        return Status.INAIR;
    }
    
    @Override
    public boolean isBoss(final Entity p) {
        return true;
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
        ROTATION = EntityDataManager.func_187226_a((Class)EntitySubspaceLance.class, DataSerializers.field_187193_c);
        DAMAGE = EntityDataManager.func_187226_a((Class)EntitySubspaceLance.class, DataSerializers.field_187192_b);
        LIFE = EntityDataManager.func_187226_a((Class)EntitySubspaceLance.class, DataSerializers.field_187192_b);
        PITCH = EntityDataManager.func_187226_a((Class)EntitySubspaceLance.class, DataSerializers.field_187193_c);
        SEED = EntityDataManager.func_187226_a((Class)EntitySubspaceLance.class, DataSerializers.field_187193_c);
    }
    
    public enum Status
    {
        INAIR, 
        STANDBY;
    }
}
