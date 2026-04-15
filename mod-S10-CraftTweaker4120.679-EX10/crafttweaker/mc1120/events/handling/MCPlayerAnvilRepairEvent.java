// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.player.IPlayer;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import crafttweaker.api.event.PlayerAnvilRepairEvent;

public class MCPlayerAnvilRepairEvent implements PlayerAnvilRepairEvent
{
    private final AnvilRepairEvent event;
    
    public MCPlayerAnvilRepairEvent(final AnvilRepairEvent event) {
        this.event = event;
    }
    
    @Override
    public IItemStack getItemResult() {
        return CraftTweakerMC.getIItemStack(this.event.getItemResult());
    }
    
    @Override
    public IItemStack getItemIngredient() {
        return CraftTweakerMC.getIItemStack(this.event.getIngredientInput());
    }
    
    @Override
    public IItemStack getItemInput() {
        return CraftTweakerMC.getIItemStack(this.event.getItemInput());
    }
    
    @Override
    public float getBreakChance() {
        return this.event.getBreakChance();
    }
    
    @Override
    public void setBreakChance(final float breakChance) {
        this.event.setBreakChance(breakChance);
    }
    
    @Override
    public IPlayer getPlayer() {
        return CraftTweakerMC.getIPlayer(this.event.getEntityPlayer());
    }
}
