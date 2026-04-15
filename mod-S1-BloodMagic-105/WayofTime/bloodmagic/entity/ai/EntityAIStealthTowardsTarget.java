// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.EntityCreature;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIStealthTowardsTarget extends EntityAIBase
{
    private final EntityCorruptedChicken entity;
    private final double speed;
    private double xPosition;
    private double yPosition;
    private double zPosition;
    private int ticksLeft;
    
    public EntityAIStealthTowardsTarget(final EntityCorruptedChicken creatureIn, final double speedIn) {
        this.ticksLeft = 0;
        this.entity = creatureIn;
        this.speed = speedIn;
        this.func_75248_a(1);
    }
    
    public boolean func_75250_a() {
        if (this.entity.attackStateMachine != 0 || this.entity.func_70638_az() == null) {
            return false;
        }
        final EntityLivingBase target = this.entity.func_70638_az();
        Vec3d vec3d = null;
        if (target instanceof EntityCreature) {
            vec3d = RandomPositionGenerator.func_75463_a((EntityCreature)target, 10, 7);
        }
        else {
            vec3d = RandomPositionGenerator.func_75463_a((EntityCreature)this.entity, 10, 7);
        }
        if (vec3d == null) {
            return false;
        }
        this.ticksLeft = this.entity.func_130014_f_().field_73012_v.nextInt(200) + 100;
        this.xPosition = vec3d.field_72450_a;
        this.yPosition = vec3d.field_72448_b;
        this.zPosition = vec3d.field_72449_c;
        return true;
    }
    
    public void func_75251_c() {
        this.ticksLeft = 0;
    }
    
    public boolean func_75253_b() {
        --this.ticksLeft;
        if (this.ticksLeft <= 0) {
            this.entity.attackStateMachine = 1;
        }
        this.entity.cloak();
        if (this.entity.func_70661_as().func_75500_f()) {
            final EntityLivingBase target = this.entity.func_70638_az();
            Vec3d vec3d;
            if (target instanceof EntityCreature) {
                vec3d = RandomPositionGenerator.func_75463_a((EntityCreature)target, 10, 7);
            }
            else {
                vec3d = RandomPositionGenerator.func_75463_a((EntityCreature)this.entity, 10, 7);
            }
            if (vec3d != null) {
                this.xPosition = vec3d.field_72450_a;
                this.yPosition = vec3d.field_72448_b;
                this.zPosition = vec3d.field_72449_c;
                this.entity.func_70661_as().func_75492_a(this.xPosition, this.yPosition, this.zPosition, this.speed);
            }
        }
        return this.entity.attackStateMachine == 0;
    }
    
    public void func_75249_e() {
        this.entity.func_70661_as().func_75492_a(this.xPosition, this.yPosition, this.zPosition, this.speed);
    }
}
