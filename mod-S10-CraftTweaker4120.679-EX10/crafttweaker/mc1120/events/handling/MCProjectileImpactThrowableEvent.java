// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraft.entity.Entity;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityThrowable;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import crafttweaker.api.event.ProjectileImpactThrowableEvent;

public class MCProjectileImpactThrowableEvent extends MCProjectileImpactEvent implements ProjectileImpactThrowableEvent
{
    private final ProjectileImpactEvent.Throwable event;
    private final EntityThrowable throwable;
    
    public MCProjectileImpactThrowableEvent(final ProjectileImpactEvent.Throwable event) {
        super((ProjectileImpactEvent)event);
        this.event = event;
        this.throwable = event.getThrowable();
    }
    
    @Override
    public IEntityThrowable getThrowableNew() {
        return CraftTweakerMC.getIEntityThrowable(this.throwable);
    }
    
    @Override
    public IEntity getThrowable() {
        return CraftTweakerMC.getIEntity((Entity)this.throwable);
    }
    
    @Override
    public IEntityLivingBase getThrower() {
        return CraftTweakerMC.getIEntityLivingBase(this.throwable.func_85052_h());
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
