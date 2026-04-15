// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import crafttweaker.api.event.EntityLivingHealEvent;

public class MCEntityLivingHealEvent implements EntityLivingHealEvent
{
    private final LivingHealEvent event;
    
    public MCEntityLivingHealEvent(final LivingHealEvent event) {
        this.event = event;
    }
    
    @Override
    public float getAmount() {
        return this.event.getAmount();
    }
    
    @Override
    public void setAmount(final float amount) {
        this.event.setAmount(amount);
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
