// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityArrow;
import net.minecraft.entity.Entity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import crafttweaker.api.event.ProjectileImpactArrowEvent;

public class MCProjectileImpactArrowEvent extends MCProjectileImpactEvent implements ProjectileImpactArrowEvent
{
    private final ProjectileImpactEvent.Arrow event;
    private final EntityArrow arrow;
    
    public MCProjectileImpactArrowEvent(final ProjectileImpactEvent.Arrow event) {
        super((ProjectileImpactEvent)event);
        this.event = event;
        this.arrow = event.getArrow();
    }
    
    @Override
    public IEntity getArrow() {
        return CraftTweakerMC.getIEntity((Entity)this.arrow);
    }
    
    @Override
    public IEntityArrow getArrowNew() {
        return CraftTweakerMC.getIEntityArrow(this.arrow);
    }
    
    @Override
    public IEntity getShooter() {
        return CraftTweakerMC.getIEntity(this.arrow.field_70250_c);
    }
    
    @Override
    public double getDamage() {
        return this.arrow.func_70242_d();
    }
    
    @Override
    public void setDamage(final double damage) {
        this.arrow.func_70239_b(damage);
    }
    
    @Override
    public void setKnockbackStrength(final int knockbackStrength) {
        this.arrow.func_70240_a(knockbackStrength);
    }
    
    @Override
    public boolean getIsCritical() {
        return this.arrow.func_70241_g();
    }
    
    @Override
    public void setIsCritical(final boolean isCritical) {
        this.arrow.func_70243_d(isCritical);
    }
    
    @Override
    public String getPickupStatus() {
        return String.valueOf(this.arrow.field_70251_a);
    }
    
    @Override
    public void setPickupDisallowed() {
        this.arrow.field_70251_a = EntityArrow.PickupStatus.DISALLOWED;
    }
    
    @Override
    public void setPickupAllowed() {
        this.arrow.field_70251_a = EntityArrow.PickupStatus.ALLOWED;
    }
    
    @Override
    public void setPickupCreativeOnly() {
        this.arrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
}
