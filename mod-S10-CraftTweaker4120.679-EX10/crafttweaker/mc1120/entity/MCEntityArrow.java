// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.entity;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityArrow;
import crafttweaker.api.entity.IEntityArrow;

public class MCEntityArrow extends MCEntity implements IEntityArrow
{
    private final EntityArrow entityArrow;
    
    public MCEntityArrow(final EntityArrow entityArrow) {
        super((Entity)entityArrow);
        this.entityArrow = entityArrow;
    }
    
    @Override
    public void shoot(final double x, final double y, final double z, final float velocity, final float inaccuracy) {
        this.entityArrow.func_70186_c(x, y, z, velocity, inaccuracy);
    }
    
    @Override
    public void shoot(final IEntity shooter, final float pitch, final float yaw, final float roll, final float velocity, final float inaccuracy) {
        this.entityArrow.func_184547_a(CraftTweakerMC.getEntity(shooter), pitch, yaw, roll, velocity, inaccuracy);
    }
    
    @Override
    public void setDamage(final double damage) {
        this.entityArrow.func_70239_b(damage);
    }
    
    @Override
    public double getDamage() {
        return this.entityArrow.func_70242_d();
    }
    
    @Override
    public void setIsCritical(final boolean critical) {
        this.entityArrow.func_70243_d(critical);
    }
    
    @Override
    public boolean getIsCritical() {
        return this.entityArrow.func_70241_g();
    }
    
    @Override
    public int getKnockbackStrength() {
        return this.entityArrow.field_70256_ap;
    }
    
    @Override
    public void setKnockbackStrength(final int knockbackStrength) {
        this.entityArrow.func_70240_a(knockbackStrength);
    }
    
    @Override
    public int arrowShake() {
        return this.entityArrow.field_70249_b;
    }
    
    @Override
    public IEntity getShooter() {
        return CraftTweakerMC.getIEntity(this.entityArrow.field_70250_c);
    }
    
    @Override
    public void setShooter(final IEntity shooter) {
        this.entityArrow.field_70250_c = CraftTweakerMC.getEntity(shooter);
    }
    
    @Override
    public String getPickupStatus() {
        return String.valueOf(this.entityArrow.field_70251_a);
    }
    
    @Override
    public void setPickupStatus(final String pickupStatus) {
        EntityArrow.PickupStatus.valueOf(pickupStatus);
    }
    
    @Override
    public void setPickupDisallowed() {
        this.entityArrow.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    @Override
    public void setPickupAllowed() {
        this.entityArrow.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
    }
    
    @Override
    public void setPickupCreativeOnly() {
        this.entityArrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
    }
}
