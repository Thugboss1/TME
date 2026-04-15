// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.entity;

import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockBush;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import com.google.common.base.Predicates;
import net.minecraft.entity.monster.IMob;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.Botania;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.entity.projectile.EntityThrowable;

public class EntityMagicMissile extends EntityThrowable
{
    private static final String TAG_TIME = "time";
    private static final DataParameter<Boolean> EVIL;
    private static final DataParameter<Integer> TARGET;
    double lockX;
    double lockY;
    double lockZ;
    int time;
    
    public EntityMagicMissile(final World world) {
        super(world);
        this.lockY = -1.0;
        this.time = 0;
        this.func_70105_a(0.0f, 0.0f);
    }
    
    public EntityMagicMissile(final EntityLivingBase thrower, final boolean evil) {
        super(thrower.field_70170_p, thrower);
        this.lockY = -1.0;
        this.time = 0;
        this.func_70105_a(0.0f, 0.0f);
        this.setEvil(evil);
    }
    
    protected void func_70088_a() {
        this.field_70180_af.func_187214_a((DataParameter)EntityMagicMissile.EVIL, (Object)false);
        this.field_70180_af.func_187214_a((DataParameter)EntityMagicMissile.TARGET, (Object)0);
    }
    
    public void setEvil(final boolean evil) {
        this.field_70180_af.func_187227_b((DataParameter)EntityMagicMissile.EVIL, (Object)evil);
    }
    
    public boolean isEvil() {
        return (boolean)this.field_70180_af.func_187225_a((DataParameter)EntityMagicMissile.EVIL);
    }
    
    public void setTarget(final EntityLivingBase e) {
        this.field_70180_af.func_187227_b((DataParameter)EntityMagicMissile.TARGET, (Object)((e == null) ? -1 : e.func_145782_y()));
    }
    
    public EntityLivingBase getTargetEntity() {
        final int id = (int)this.field_70180_af.func_187225_a((DataParameter)EntityMagicMissile.TARGET);
        final Entity e = this.field_70170_p.func_73045_a(id);
        if (e != null && e instanceof EntityLivingBase) {
            return (EntityLivingBase)e;
        }
        return null;
    }
    
    public void func_70071_h_() {
        final double lastTickPosX = this.field_70142_S;
        final double lastTickPosY = this.field_70137_T;
        final double lastTickPosZ = this.field_70136_U;
        super.func_70071_h_();
        if (!this.field_70170_p.field_72995_K && (!this.findTarget() || this.time > 40)) {
            this.func_70106_y();
            return;
        }
        final boolean evil = this.isEvil();
        final Vector3 thisVec = Vector3.fromEntityCenter((Entity)this);
        final Vector3 oldPos = new Vector3(lastTickPosX, lastTickPosY, lastTickPosZ);
        final Vector3 diff = thisVec.subtract(oldPos);
        final Vector3 step = diff.normalize().multiply(0.05);
        final int steps = (int)(diff.mag() / step.mag());
        Vector3 particlePos = oldPos;
        Botania.proxy.setSparkleFXCorrupt(evil);
        for (int i = 0; i < steps; ++i) {
            Botania.proxy.sparkleFX(particlePos.x, particlePos.y, particlePos.z, 1.0f, evil ? 0.0f : 0.4f, 1.0f, 0.8f, 2);
            if (this.field_70170_p.field_73012_v.nextInt(steps) <= 1) {
                Botania.proxy.sparkleFX(particlePos.x + (Math.random() - 0.5) * 0.4, particlePos.y + (Math.random() - 0.5) * 0.4, particlePos.z + (Math.random() - 0.5) * 0.4, 1.0f, evil ? 0.0f : 0.4f, 1.0f, 0.8f, 2);
            }
            particlePos = particlePos.add(step);
        }
        Botania.proxy.setSparkleFXCorrupt(false);
        final EntityLivingBase target = this.getTargetEntity();
        if (target != null) {
            if (this.lockY == -1.0) {
                this.lockX = target.field_70165_t;
                this.lockY = target.field_70163_u;
                this.lockZ = target.field_70161_v;
            }
            final Vector3 targetVec = evil ? new Vector3(this.lockX, this.lockY, this.lockZ) : Vector3.fromEntityCenter((Entity)target);
            final Vector3 diffVec = targetVec.subtract(thisVec);
            final Vector3 motionVec = diffVec.normalize().multiply(evil ? 0.5 : 0.6);
            this.field_70159_w = motionVec.x;
            this.field_70181_x = motionVec.y;
            if (this.time < 10) {
                this.field_70181_x = Math.abs(this.field_70181_x);
            }
            this.field_70179_y = motionVec.z;
            final List<EntityLivingBase> targetList = this.field_70170_p.func_72872_a((Class)EntityLivingBase.class, new AxisAlignedBB(this.field_70165_t - 0.5, this.field_70163_u - 0.5, this.field_70161_v - 0.5, this.field_70165_t + 0.5, this.field_70163_u + 0.5, this.field_70161_v + 0.5));
            if (targetList.contains(target)) {
                final EntityLivingBase thrower = this.func_85052_h();
                if (thrower != null) {
                    final EntityPlayer player = (thrower instanceof EntityPlayer) ? thrower : null;
                    target.func_70097_a((player == null) ? DamageSource.func_76358_a(thrower) : DamageSource.func_76365_a(player), evil ? 12.0f : 7.0f);
                }
                else {
                    target.func_70097_a(DamageSource.field_76377_j, evil ? 12.0f : 7.0f);
                }
                this.func_70106_y();
            }
            if (evil && diffVec.mag() < 1.0) {
                this.func_70106_y();
            }
        }
        ++this.time;
    }
    
    public void func_70014_b(final NBTTagCompound cmp) {
        super.func_70014_b(cmp);
        cmp.func_74768_a("time", this.time);
    }
    
    public void func_70037_a(final NBTTagCompound cmp) {
        super.func_70037_a(cmp);
        this.time = cmp.func_74762_e("time");
    }
    
    public boolean findTarget() {
        EntityLivingBase target = this.getTargetEntity();
        if (target != null && target.func_110143_aJ() > 0.0f && !target.field_70128_L && this.field_70170_p.field_72996_f.contains(target)) {
            return true;
        }
        if (target != null) {
            this.setTarget(null);
        }
        final double range = 12.0;
        final AxisAlignedBB bounds = new AxisAlignedBB(this.field_70165_t - range, this.field_70163_u - range, this.field_70161_v - range, this.field_70165_t + range, this.field_70163_u + range, this.field_70161_v + range);
        List entities;
        if (this.isEvil()) {
            entities = this.field_70170_p.func_72872_a((Class)EntityPlayer.class, bounds);
        }
        else {
            entities = this.field_70170_p.func_175647_a((Class)Entity.class, bounds, Predicates.instanceOf((Class)IMob.class));
        }
        while (entities.size() > 0) {
            final Entity e = entities.get(this.field_70170_p.field_73012_v.nextInt(entities.size()));
            if (e instanceof EntityLivingBase && !e.field_70128_L) {
                target = (EntityLivingBase)e;
                this.setTarget(target);
                break;
            }
            entities.remove(e);
        }
        return target != null;
    }
    
    protected void func_70184_a(@Nonnull final RayTraceResult pos) {
        switch (pos.field_72313_a) {
            case BLOCK: {
                final Block block = this.field_70170_p.func_180495_p(pos.func_178782_a()).func_177230_c();
                if (!(block instanceof BlockBush) && !(block instanceof BlockLeaves)) {
                    this.func_70106_y();
                    break;
                }
                break;
            }
            case ENTITY: {
                if (pos.field_72308_g == this.getTargetEntity()) {
                    this.func_70106_y();
                    break;
                }
                break;
            }
            default: {
                this.func_70106_y();
                break;
            }
        }
    }
    
    static {
        EVIL = EntityDataManager.func_187226_a((Class)EntityMagicMissile.class, DataSerializers.field_187198_h);
        TARGET = EntityDataManager.func_187226_a((Class)EntityMagicMissile.class, DataSerializers.field_187192_b);
    }
}
