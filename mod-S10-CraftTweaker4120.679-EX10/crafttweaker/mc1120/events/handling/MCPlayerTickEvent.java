// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.api.event.PlayerTickEvent;

public class MCPlayerTickEvent implements PlayerTickEvent
{
    private final TickEvent.PlayerTickEvent event;
    
    @Deprecated
    public MCPlayerTickEvent(final IPlayer player, final String phase) {
        this(new TickEvent.PlayerTickEvent(TickEvent.Phase.valueOf(phase), CraftTweakerMC.getPlayer(player)));
    }
    
    public MCPlayerTickEvent(final TickEvent.PlayerTickEvent event) {
        this.event = event;
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.player);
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
