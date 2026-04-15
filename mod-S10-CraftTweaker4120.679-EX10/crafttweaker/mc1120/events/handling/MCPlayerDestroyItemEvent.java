// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.event.PlayerDestroyItemEvent;

public class MCPlayerDestroyItemEvent implements PlayerDestroyItemEvent
{
    private final net.minecraftforge.event.entity.player.PlayerDestroyItemEvent event;
    
    public MCPlayerDestroyItemEvent(final net.minecraftforge.event.entity.player.PlayerDestroyItemEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getOriginalItem() {
        return CraftTweakerMC.getIItemStack(this.event.getOriginal());
    }
    
    @Override
    public String getHand() {
        return String.valueOf(this.event.getHand());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
