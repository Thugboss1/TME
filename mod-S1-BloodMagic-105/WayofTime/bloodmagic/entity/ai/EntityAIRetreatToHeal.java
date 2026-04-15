// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import java.util.List;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EntitySelectors;
import com.google.common.base.Predicates;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.Path;
import WayofTime.bloodmagic.entity.mob.EntityDemonBase;
import com.google.common.base.Predicate;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.Entity;

public class EntityAIRetreatToHeal<T extends Entity> extends EntityAIBase
{
    private final Predicate<Entity> canBeSeenSelector;
    protected EntityDemonBase theEntity;
    protected T closestLivingEntity;
    private double farSpeed;
    private double nearSpeed;
    private double safeHealDistance;
    private float avoidDistance;
    private Path entityPathEntity;
    private PathNavigate entityPathNavigate;
    private Class<T> classToAvoid;
    private Predicate<? super T> avoidTargetSelector;
    
    public EntityAIRetreatToHeal(final EntityDemonBase theEntityIn, final Class<T> classToAvoidIn, final float avoidDistanceIn, final double farSpeedIn, final double nearSpeedIn) {
        this(theEntityIn, (Class)classToAvoidIn, Predicates.alwaysTrue(), avoidDistanceIn, farSpeedIn, nearSpeedIn);
    }
    
    public EntityAIRetreatToHeal(final EntityDemonBase theEntityIn, final Class<T> classToAvoidIn, final Predicate<? super T> avoidTargetSelectorIn, final float avoidDistanceIn, final double farSpeedIn, final double nearSpeedIn) {
        this.safeHealDistance = 3.0;
        this.canBeSeenSelector = (Predicate<Entity>)(p_apply_1_ -> p_apply_1_.func_70089_S() && this.theEntity.func_70635_at().func_75522_a(p_apply_1_));
        this.theEntity = theEntityIn;
        this.classToAvoid = classToAvoidIn;
        this.avoidTargetSelector = avoidTargetSelectorIn;
        this.avoidDistance = avoidDistanceIn;
        this.farSpeed = farSpeedIn;
        this.nearSpeed = nearSpeedIn;
        this.entityPathNavigate = theEntityIn.func_70661_as();
        this.func_75248_a(3);
    }
    
    public boolean func_75250_a() {
        if (!this.theEntity.shouldEmergencyHeal()) {
            return false;
        }
        final List<T> list = this.theEntity.func_130014_f_().func_175647_a((Class)this.classToAvoid, this.theEntity.func_174813_aQ().func_72321_a((double)this.avoidDistance, 3.0, (double)this.avoidDistance), Predicates.and(new Predicate[] { EntitySelectors.field_188444_d, this.canBeSeenSelector, this.avoidTargetSelector }));
        if (list.isEmpty()) {
            return true;
        }
        this.closestLivingEntity = list.get(0);
        final Vec3d vec3d = RandomPositionGenerator.func_75461_b((EntityCreature)this.theEntity, 16, 7, new Vec3d(this.closestLivingEntity.field_70165_t, this.closestLivingEntity.field_70163_u, this.closestLivingEntity.field_70161_v));
        if (vec3d == null) {
            return false;
        }
        if (this.closestLivingEntity.func_70092_e(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c) < this.closestLivingEntity.func_70068_e((Entity)this.theEntity)) {
            return false;
        }
        this.entityPathEntity = this.entityPathNavigate.func_75488_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        return this.entityPathEntity != null;
    }
    
    public boolean func_75253_b() {
        return this.theEntity.shouldEmergencyHeal();
    }
    
    public void func_75249_e() {
        if (this.entityPathEntity != null) {
            this.entityPathNavigate.func_75484_a(this.entityPathEntity, this.farSpeed);
        }
    }
    
    public void func_75251_c() {
        this.closestLivingEntity = null;
    }
    
    public void func_75246_d() {
        if (this.closestLivingEntity != null) {
            if (this.theEntity.func_70068_e((Entity)this.closestLivingEntity) < 49.0) {
                this.theEntity.func_70661_as().func_75489_a(this.nearSpeed);
            }
            else {
                this.theEntity.func_70661_as().func_75489_a(this.farSpeed);
            }
            if (this.theEntity.field_70173_aa % 20 == 0 && this.theEntity.func_70068_e((Entity)this.closestLivingEntity) >= this.safeHealDistance * this.safeHealDistance) {
                this.healEntity();
                return;
            }
        }
        if (this.theEntity.field_70173_aa % 20 == 0) {
            this.healEntity();
        }
    }
    
    public void healEntity() {
        this.theEntity.performEmergencyHeal(2.0);
    }
}
