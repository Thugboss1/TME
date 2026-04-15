// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.entity.IEntity;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IBlockPos;
import crafttweaker.api.event.MinecartUpdateEvent;

public class MCMinecartUpdateEvent implements MinecartUpdateEvent
{
    private net.minecraftforge.event.entity.minecart.MinecartUpdateEvent event;
    
    public MCMinecartUpdateEvent(final net.minecraftforge.event.entity.minecart.MinecartUpdateEvent event) {
        this.event = event;
    }
    
    @Override
    public IBlockPos getPosition() {
        return CraftTweakerMC.getIBlockPos(this.event.getPos());
    }
    
    @Override
    public IEntity getEntity() {
        return CraftTweakerMC.getIEntity(this.event.getEntity());
    }
}
