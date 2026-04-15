// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import hellfirepvp.modularmachinery.common.crafting.RecipeRegistry;
import crafttweaker.mc1120.events.ScriptRunEvent;

public class ModIntegrationCrafttweaker
{
    @SubscribeEvent
    public void onScriptsReloading(final ScriptRunEvent.Pre event) {
        RecipeRegistry.getRegistry().clearLingeringRecipes();
    }
    
    @SubscribeEvent
    public void onScriptsReloaded(final ScriptRunEvent.Post event) {
        RecipeRegistry.getRegistry().reloadAdapters();
    }
}
