// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.crafttweaker;

import crafttweaker.CraftTweakerAPI;
import net.minecraft.util.ResourceLocation;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.modularmachinery.RecipeBuilder")
public class RecipeBuilder
{
    @ZenMethod
    public static RecipePrimer newBuilder(final String recipeRegistryName, final String associatedMachineRegistryName, final int processingTickTime) {
        return newBuilder(recipeRegistryName, associatedMachineRegistryName, processingTickTime, 0);
    }
    
    @ZenMethod
    public static RecipePrimer newBuilder(final String recipeRegistryName, final String associatedMachineRegistryName, final int processingTickTime, final int sortingPriority) {
        return newBuilder(recipeRegistryName, associatedMachineRegistryName, processingTickTime, sortingPriority, false);
    }
    
    @ZenMethod
    public static RecipePrimer newBuilder(final String recipeRegistryName, final String associatedMachineRegistryName, final int processingTickTime, final int sortingPriority, final boolean cancelIfPerTickFails) {
        ResourceLocation recipeLoc = new ResourceLocation(recipeRegistryName);
        if (recipeLoc.func_110624_b().equals("minecraft")) {
            recipeLoc = new ResourceLocation("modularmachinery", recipeLoc.func_110623_a());
        }
        ResourceLocation machineLoc = new ResourceLocation(associatedMachineRegistryName);
        if (machineLoc.func_110624_b().equals("minecraft")) {
            machineLoc = new ResourceLocation("modularmachinery", machineLoc.func_110623_a());
        }
        if (processingTickTime <= 0) {
            CraftTweakerAPI.logError("Recipe processing tick time has to be at least 1 tick!");
            return null;
        }
        return new RecipePrimer(recipeLoc, machineLoc, processingTickTime, sortingPriority, cancelIfPerTickFails);
    }
}
