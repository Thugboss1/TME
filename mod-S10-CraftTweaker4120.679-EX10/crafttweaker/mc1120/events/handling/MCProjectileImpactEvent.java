// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IRayTraceResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import crafttweaker.api.event.IProjectileImpactEvent;

public class MCProjectileImpactEvent implements IProjectileImpactEvent
{
    private final ProjectileImpactEvent event;
    
    public MCProjectileImpactEvent(final ProjectileImpactEvent event) {
        this.event = event;
    }
    
    @Override
    public IRayTraceResult getRayTraceResult() {
        return CraftTweakerMC.getIRayTraceResult(this.event.getRayTraceResult());
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
}
