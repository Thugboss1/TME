// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.mc1120.recipes.MCCraftingInventorySquared;
import crafttweaker.api.recipes.ICraftingInventory;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import crafttweaker.api.event.PlayerCraftedEvent;

public class MCPlayerCraftedEvent implements PlayerCraftedEvent
{
    private final PlayerEvent.ItemCraftedEvent event;
    
    public MCPlayerCraftedEvent(final PlayerEvent.ItemCraftedEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getOutput() {
        return CraftTweakerMC.getIItemStack(this.event.crafting);
    }
    
    @Override
    public ICraftingInventory getInventory() {
        return new MCCraftingInventorySquared(this.event.craftMatrix, this.getPlayer());
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.player);
    }
}
