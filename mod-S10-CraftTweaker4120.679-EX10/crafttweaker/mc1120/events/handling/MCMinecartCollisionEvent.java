// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.entity.IEntity;
import crafttweaker.api.event.MinecartCollisionEvent;

public class MCMinecartCollisionEvent implements MinecartCollisionEvent
{
    private net.minecraftforge.event.entity.minecart.MinecartCollisionEvent event;
    
    public MCMinecartCollisionEvent(final net.minecraftforge.event.entity.minecart.MinecartCollisionEvent event) {
        this.event = event;
    }
    
    @Override
    public IEntity getCollider() {
        return CraftTweakerMC.getIEntity(this.event.getCollider());
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
}
