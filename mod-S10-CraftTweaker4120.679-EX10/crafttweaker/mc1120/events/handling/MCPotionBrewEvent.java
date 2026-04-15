// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events.handling;

import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import net.minecraftforge.event.brewing.PotionBrewEvent;
import crafttweaker.api.event.IPotionBrewEvent;

public class MCPotionBrewEvent implements IPotionBrewEvent
{
    private final PotionBrewEvent event;
    
    public MCPotionBrewEvent(final PotionBrewEvent event) {
        this.event = event;
    }
    
    @Override
    public int getLength() {
        return this.event.getLength();
    }
    
    @Override
    public IItemStack getItem(final int index) {
        return CraftTweakerMC.getIItemStack(this.event.getItem(index));
    }
    
    @Override
    public void setItem(final int index, final IItemStack stack) {
        this.event.setItem(index, CraftTweakerMC.getItemStack(stack));
    }
}
