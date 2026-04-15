// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.util.EnumHand;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.Path;
import net.minecraft.world.World;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIAttackStealthMelee extends EntityAIBase
{
    protected final int attackInterval = 20;
    protected EntityCorruptedChicken chicken;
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
    
    public EntityAIAttackStealthMelee(final EntityCorruptedChicken creature, final double speedIn, final boolean useLongMemory) {
        this.failedPathFindingPenalty = 0;
        this.canPenalize = false;
        this.chicken = creature;
        this.worldObj = creature.func_130014_f_();
        this.speedTowardsTarget = speedIn;
        this.longMemory = useLongMemory;
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        if (this.chicken.attackStateMachine != 1) {
            return false;
        }
        final EntityLivingBase entitylivingbase = this.chicken.func_70638_az();
        if (entitylivingbase == null) {
            return false;
        }
        if (!entitylivingbase.func_70089_S()) {
            return false;
        }
        if (!this.canPenalize) {
            this.entityPathEntity = this.chicken.func_70661_as().func_75494_a((Entity)entitylivingbase);
            return this.entityPathEntity != null;
        }
        if (--this.delayCounter <= 0) {
            this.entityPathEntity = this.chicken.func_70661_as().func_75494_a((Entity)entitylivingbase);
            this.delayCounter = 4 + this.chicken.func_70681_au().nextInt(7);
            return this.entityPathEntity != null;
        }
        return true;
    }
    
    public boolean func_75253_b() {
        return this.chicken.attackStateMachine == 1 && super.func_75253_b();
    }
    
    public void func_75251_c() {
        if (this.chicken.attackStateMachine == 1) {
            this.chicken.attackStateMachine = 0;
        }
    }
    
    public void func_75246_d() {
        final EntityLivingBase entitylivingbase = this.chicken.func_70638_az();
        this.chicken.func_70671_ap().func_75651_a((Entity)entitylivingbase, 30.0f, 30.0f);
        final double d0 = this.chicken.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
        --this.delayCounter;
        if ((this.longMemory || this.chicken.func_70635_at().func_75522_a((Entity)entitylivingbase)) && this.delayCounter <= 0 && ((this.targetX == 0.0 && this.targetY == 0.0 && this.targetZ == 0.0) || entitylivingbase.func_70092_e(this.targetX, this.targetY, this.targetZ) >= 1.0 || this.chicken.func_70681_au().nextFloat() < 0.05f)) {
            this.targetX = entitylivingbase.field_70165_t;
            this.targetY = entitylivingbase.func_174813_aQ().field_72338_b;
            this.targetZ = entitylivingbase.field_70161_v;
            this.delayCounter = 4 + this.chicken.func_70681_au().nextInt(7);
            if (this.canPenalize) {
                this.delayCounter += this.failedPathFindingPenalty;
                if (this.chicken.func_70661_as().func_75505_d() != null) {
                    final PathPoint finalPathPoint = this.chicken.func_70661_as().func_75505_d().func_75870_c();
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
            if (!this.chicken.func_70661_as().func_75497_a((Entity)entitylivingbase, this.speedTowardsTarget)) {
                this.delayCounter += 15;
            }
        }
        this.attackTick = Math.max(this.attackTick - 1, 0);
        this.attackEntity(entitylivingbase, d0);
    }
    
    protected void attackEntity(final EntityLivingBase attacked, final double distance) {
        final double d0 = this.getAttackReachSqr(attacked);
        if (distance <= d0 && this.attackTick <= 0) {
            this.attackTick = 20;
            this.chicken.func_184609_a(EnumHand.MAIN_HAND);
            this.chicken.func_70652_k((Entity)attacked);
            this.chicken.attackStateMachine = 2;
        }
    }
    
    protected double getAttackReachSqr(final EntityLivingBase attackTarget) {
        return this.chicken.field_70130_N * 2.0f * this.chicken.field_70130_N * 2.0f + attackTarget.field_70130_N;
    }
}
