// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.event;

import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import net.minecraftforge.fml.common.eventhandler.Event;

public class AltarCraftedEvent extends Event
{
    private final AltarRecipeRegistry.AltarRecipe altarRecipe;
    private final ItemStack output;
    
    public AltarCraftedEvent(final AltarRecipeRegistry.AltarRecipe altarRecipe, final ItemStack output) {
        this.altarRecipe = altarRecipe;
        this.output = output;
    }
    
    public AltarRecipeRegistry.AltarRecipe getAltarRecipe() {
        return this.altarRecipe;
    }
    
    public ItemStack getOutput() {
        return this.output;
    }
}
