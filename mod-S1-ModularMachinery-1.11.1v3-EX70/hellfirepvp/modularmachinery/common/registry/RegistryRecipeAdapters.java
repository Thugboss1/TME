// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import hellfirepvp.modularmachinery.common.CommonProxy;
import hellfirepvp.modularmachinery.common.crafting.adapter.RecipeAdapter;
import hellfirepvp.modularmachinery.common.lib.RecipeAdaptersMM;
import hellfirepvp.modularmachinery.common.crafting.adapter.AdapterMinecraftFurnace;

public class RegistryRecipeAdapters
{
    private RegistryRecipeAdapters() {
    }
    
    public static void initialize() {
        RecipeAdaptersMM.MINECRAFT_FURNACE = register(new AdapterMinecraftFurnace());
    }
    
    private static <T extends RecipeAdapter> T register(final T adapter) {
        CommonProxy.registryPrimer.register(adapter);
        return adapter;
    }
}
