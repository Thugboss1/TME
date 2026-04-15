// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.world.IWorld;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import crafttweaker.api.event.PlayerChangedDimensionEvent;

public class MCPlayerChangedDimensionEvent implements PlayerChangedDimensionEvent
{
    private final PlayerEvent.PlayerChangedDimensionEvent event;
    
    public MCPlayerChangedDimensionEvent(final PlayerEvent.PlayerChangedDimensionEvent event) {
        this.event = event;
    }
    
    @Override
    public int getFrom() {
        return this.event.fromDim;
    }
    
    @Override
    public int getTo() {
        return this.event.toDim;
    }
    
    @Override
    public IWorld getFromWorld() {
        return CraftTweakerMC.getWorldByID(this.getFrom());
    }
    
    @Override
    public IWorld getToWorld() {
        return CraftTweakerMC.getWorldByID(this.getTo());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.player);
    }
}
