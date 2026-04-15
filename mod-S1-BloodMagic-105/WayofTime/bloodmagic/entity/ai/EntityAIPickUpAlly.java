// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import WayofTime.bloodmagic.util.BMLog;
import net.minecraft.pathfinding.PathPoint;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import com.google.common.base.Predicate;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.pathfinding.Path;
import net.minecraft.world.World;
import WayofTime.bloodmagic.entity.mob.EntityAspectedDemonBase;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIPickUpAlly extends EntityAIBase
{
    protected final int attackInterval = 20;
    protected EntityAspectedDemonBase entity;
    protected int attackTick;
    World worldObj;
    double speedTowardsTarget;
    boolean longMemory;
    Path entityPathEntity;
    private int delayCounter;
    private double targetX;
    private double targetY;
    private double targetZ;
    private int failedPathFindingPenalty;
    private boolean canPenalize;
    private EntityLivingBase pickupTarget;
    
    public EntityAIPickUpAlly(final EntityAspectedDemonBase creature, final double speedIn, final boolean useLongMemory) {
        this.failedPathFindingPenalty = 0;
        this.canPenalize = false;
        this.pickupTarget = null;
        this.entity = creature;
        this.worldObj = creature.func_130014_f_();
        this.speedTowardsTarget = speedIn;
        this.longMemory = useLongMemory;
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        if (this.entity.func_184187_bx() != null) {
            return false;
        }
        final AxisAlignedBB bb = new AxisAlignedBB(this.entity.field_70165_t - 0.5, this.entity.field_70163_u - 0.5, this.entity.field_70161_v - 0.5, this.entity.field_70165_t + 0.5, this.entity.field_70163_u + 0.5, this.entity.field_70161_v + 0.5).func_186662_g(5.0);
        final List<EntityLivingBase> list = this.entity.func_130014_f_().func_175647_a((Class)EntityLivingBase.class, bb, (Predicate)new EntityAspectedDemonBase.WillTypePredicate(this.entity.getType()));
        for (final EntityLivingBase testEntity : list) {
            if (testEntity != this.entity) {
                final Path path = this.entity.func_70661_as().func_75494_a((Entity)testEntity);
                if (path != null) {
                    this.entityPathEntity = path;
                    this.pickupTarget = testEntity;
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    public boolean continueExecuting() {
        return this.entity.func_184187_bx() != null;
    }
    
    public void func_75249_e() {
        this.entity.func_70661_as().func_75484_a(this.entityPathEntity, this.speedTowardsTarget);
        this.delayCounter = 0;
    }
    
    public void func_75251_c() {
        this.entity.func_70661_as().func_75499_g();
        this.pickupTarget = null;
    }
    
    public void func_75246_d() {
        final EntityLivingBase entitylivingbase = this.pickupTarget;
        this.entity.func_70671_ap().func_75651_a((Entity)entitylivingbase, 30.0f, 30.0f);
        final double d0 = this.entity.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
        --this.delayCounter;
        if ((this.longMemory || this.entity.func_70635_at().func_75522_a((Entity)entitylivingbase)) && this.delayCounter <= 0 && ((this.targetX == 0.0 && this.targetY == 0.0 && this.targetZ == 0.0) || entitylivingbase.func_70092_e(this.targetX, this.targetY, this.targetZ) >= 1.0 || this.entity.func_70681_au().nextFloat() < 0.05f)) {
            this.targetX = entitylivingbase.field_70165_t;
            this.targetY = entitylivingbase.func_174813_aQ().field_72338_b;
            this.targetZ = entitylivingbase.field_70161_v;
            this.delayCounter = 4 + this.entity.func_70681_au().nextInt(7);
            if (this.canPenalize) {
                this.delayCounter += this.failedPathFindingPenalty;
                if (this.entity.func_70661_as().func_75505_d() != null) {
                    final PathPoint finalPathPoint = this.entity.func_70661_as().func_75505_d().func_75870_c();
                    if (finalPathPoint != null && entitylivingbase.func_70092_e((double)finalPathPoint.field_75839_a, (double)finalPathPoint.field_75837_b, (double)finalPathPoint.field_75838_c) < 1.0) {
                        this.failedPathFindingPenalty = 0;
                    }
                    else {
                        this.failedPathFindingPenalty += 10;
                    }
                }
                else {
                    this.failedPathFindingPenalty += 10;
                }
            }
            if (d0 > 1024.0) {
                this.delayCounter += 10;
            }
            else if (d0 > 256.0) {
                this.delayCounter += 5;
            }
            if (!this.entity.func_70661_as().func_75497_a((Entity)entitylivingbase, this.speedTowardsTarget)) {
                this.delayCounter += 15;
            }
        }
        this.attackTick = Math.max(this.attackTick - 1, 0);
        this.pickUpEntity(entitylivingbase, d0);
    }
    
    protected void pickUpEntity(final EntityLivingBase potentialPickup, final double distance) {
        final double d0 = this.getAttackReachSqr(potentialPickup);
        if (distance <= d0 && this.attackTick <= 0 && !potentialPickup.func_184218_aH()) {
            BMLog.DEBUG.info("Hai!", new Object[0]);
            potentialPickup.func_184205_a((Entity)this.entity, true);
        }
    }
    
    protected double getAttackReachSqr(final EntityLivingBase attackTarget) {
        return this.entity.field_70130_N * 2.0f * this.entity.field_70130_N * 2.0f + attackTarget.field_70130_N;
    }
}
