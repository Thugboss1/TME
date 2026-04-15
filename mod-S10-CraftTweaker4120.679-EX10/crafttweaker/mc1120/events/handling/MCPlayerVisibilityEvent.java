// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.player.IPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;
import crafttweaker.api.event.PlayerVisibilityEvent;

public class MCPlayerVisibilityEvent implements PlayerVisibilityEvent
{
    private PlayerEvent.Visibility event;
    
    public MCPlayerVisibilityEvent(final PlayerEvent.Visibility event) {
        this.event = event;
    }
    
    @Override
    public void modifyVisibility(final double modifier) {
        this.event.modifyVisibility(modifier);
    }
    
    @Override
    public double getModifier() {
        return this.event.getVisibilityModifier();
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
