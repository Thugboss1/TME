// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.pathfinding.Path;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIStealthRetreat extends EntityAIBase
{
    private final double farSpeed;
    private final double nearSpeed;
    private final float avoidDistance;
    private final PathNavigate entityPathNavigate;
    protected EntityCorruptedChicken entity;
    private Path entityPathEntity;
    private int ticksLeft;
    
    public EntityAIStealthRetreat(final EntityCorruptedChicken theEntityIn, final float avoidDistanceIn, final double farSpeedIn, final double nearSpeedIn) {
        this.ticksLeft = 0;
        this.entity = theEntityIn;
        this.avoidDistance = avoidDistanceIn;
        this.farSpeed = farSpeedIn;
        this.nearSpeed = nearSpeedIn;
        this.entityPathNavigate = theEntityIn.func_70661_as();
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (this.entity.attackStateMachine != 2) {
            return false;
        }
        final EntityLivingBase attacked = this.entity.func_70638_az();
        if (attacked == null) {
            return false;
        }
        final Vec3d vec3d = RandomPositionGenerator.func_75461_b((EntityCreature)this.entity, 16, 7, new Vec3d(attacked.field_70165_t, attacked.field_70163_u, attacked.field_70161_v));
        if (vec3d == null) {
            return false;
        }
        if (attacked.func_70092_e(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c) < attacked.func_70068_e((Entity)this.entity)) {
            return false;
        }
        this.entityPathEntity = this.entityPathNavigate.func_75488_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        return this.entityPathEntity != null;
    }
    
    public boolean func_75253_b() {
        if (this.entityPathNavigate.func_75500_f()) {
            this.entity.attackStateMachine = 0;
            return false;
        }
        return this.entity.attackStateMachine == 2;
    }
    
    public void func_75251_c() {
        this.ticksLeft = 0;
    }
    
    public void func_75249_e() {
        this.ticksLeft = this.entity.func_130014_f_().field_73012_v.nextInt(100) + 100;
        this.entityPathNavigate.func_75484_a(this.entityPathEntity, this.farSpeed);
    }
    
    public void func_75246_d() {
        --this.ticksLeft;
        if (this.ticksLeft <= 0 || this.entity.func_70638_az() == null) {
            this.entity.attackStateMachine = 0;
            return;
        }
        if (this.entity.func_70068_e((Entity)this.entity.func_70638_az()) < 49.0) {
            this.entity.func_70661_as().func_75489_a(this.nearSpeed);
        }
        else {
            this.entity.func_70661_as().func_75489_a(this.farSpeed);
        }
    }
}
