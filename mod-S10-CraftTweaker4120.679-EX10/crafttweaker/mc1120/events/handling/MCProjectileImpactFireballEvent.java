// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraft.entity.Entity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import crafttweaker.api.event.ProjectileImpactFireballEvent;

public class MCProjectileImpactFireballEvent extends MCProjectileImpactEvent implements ProjectileImpactFireballEvent
{
    private final ProjectileImpactEvent.Fireball event;
    private final EntityFireball fireball;
    
    public MCProjectileImpactFireballEvent(final ProjectileImpactEvent.Fireball event) {
        super((ProjectileImpactEvent)event);
        this.event = event;
        this.fireball = event.getFireball();
    }
    
    @Override
    public IEntity getFireball() {
        return CraftTweakerMC.getIEntity((Entity)this.fireball);
    }
    
    @Override
    public IEntityLivingBase getShooter() {
        return CraftTweakerMC.getIEntityLivingBase(this.fireball.field_70235_a);
    }
    
    @Override
    public double getAccelerationX() {
        return this.fireball.field_70232_b;
    }
    
    @Override
    public void setAccelerationX(final double accelerationX) {
        this.fireball.field_70232_b = accelerationX;
    }
    
    @Override
    public double getAccelerationY() {
        return this.fireball.field_70233_c;
    }
    
    @Override
    public void setAccelerationY(final double accelerationY) {
        this.fireball.field_70233_c = accelerationY;
    }
    
    @Override
    public double getAccelerationZ() {
        return this.fireball.field_70230_d;
    }
    
    @Override
    public void setAccelerationZ(final double accelerationZ) {
        this.fireball.field_70230_d = accelerationZ;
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
