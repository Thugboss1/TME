// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import crafttweaker.api.event.PlayerAdvancementEvent;

public class MCPlayerAdvancementEvent implements PlayerAdvancementEvent
{
    private final AdvancementEvent event;
    
    public MCPlayerAdvancementEvent(final AdvancementEvent event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
    
    @Override
    public String getId() {
        return this.event.getAdvancement().func_192067_g().toString();
    }
}
