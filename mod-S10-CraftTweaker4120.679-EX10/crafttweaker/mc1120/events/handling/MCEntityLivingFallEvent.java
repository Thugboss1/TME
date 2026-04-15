// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import crafttweaker.api.event.EntityLivingFallEvent;

public class MCEntityLivingFallEvent implements EntityLivingFallEvent
{
    private final LivingFallEvent event;
    
    public MCEntityLivingFallEvent(final LivingFallEvent event) {
        this.event = event;
    }
    
    @Override
    public float getDistance() {
        return this.event.getDistance();
    }
    
    @Override
    public void setDistance(final float distance) {
        this.event.setDistance(distance);
    }
    
    @Override
    public float getDamageMultiplier() {
        return this.event.getDamageMultiplier();
    }
    
    @Override
    public void setDamageMultiplier(final float damageMultiplier) {
        this.event.setDamageMultiplier(damageMultiplier);
    }
    
    @Override
    public boolean isCanceled() {
        return this.event.isCanceled();
    }
    
    @Override
    public void setCanceled(final boolean canceled) {
        this.event.setCanceled(canceled);
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
}
