// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.WorldTickEvent;

public class MCWorldTickEvent implements WorldTickEvent
{
    private final TickEvent.WorldTickEvent event;
    
    public MCWorldTickEvent(final TickEvent.WorldTickEvent event) {
        this.event = event;
    }
    
    @Override
    public IWorld getWorld() {
        return CraftTweakerMC.getIWorld(this.event.world);
    }
    
    @Override
    public String getSide() {
        return this.event.side.name().toUpperCase();
    }
    
    @Override
    public String getPhase() {
        return this.event.phase.name().toUpperCase();
    }
}
