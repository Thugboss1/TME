// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.event.PlayerBrewedPotionEvent;

public class MCPlayerBrewedPotionEvent implements PlayerBrewedPotionEvent
{
    private final net.minecraftforge.event.brewing.PlayerBrewedPotionEvent event;
    
    public MCPlayerBrewedPotionEvent(final net.minecraftforge.event.brewing.PlayerBrewedPotionEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getPotion() {
        return CraftTweakerMC.getIItemStack(this.event.getStack());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
