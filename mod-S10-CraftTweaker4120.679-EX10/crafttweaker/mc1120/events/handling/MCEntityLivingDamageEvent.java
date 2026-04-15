// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntityLivingBase;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.damage.IDamageSource;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import crafttweaker.api.event.EntityLivingDamageEvent;

public class MCEntityLivingDamageEvent implements EntityLivingDamageEvent
{
    private final LivingDamageEvent event;
    
    public MCEntityLivingDamageEvent(final LivingDamageEvent event) {
        this.event = event;
    }
    
    @Override
    public IDamageSource getDamageSource() {
        return CraftTweakerMC.getIDamageSource(this.event.getSource());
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
