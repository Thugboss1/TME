// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntityLivingBase;
import net.minecraftforge.event.entity.living.LivingEvent;
import crafttweaker.api.event.EntityLivingJumpEvent;

public class MCEntityLivingJumpEvent implements EntityLivingJumpEvent
{
    private final LivingEvent.LivingJumpEvent event;
    
    public MCEntityLivingJumpEvent(final LivingEvent.LivingJumpEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntityLivingBase getEntityLivingBase() {
        return CraftTweakerMC.getIEntityLivingBase(this.event.getEntityLiving());
    }
}
