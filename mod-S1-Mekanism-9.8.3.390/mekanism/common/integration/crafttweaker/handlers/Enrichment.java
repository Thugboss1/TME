// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import mekanism.common.integration.crafttweaker.util.RemoveAllMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.RemoveMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.machines.EnrichmentRecipe;
import java.util.ArrayList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.enrichment")
@ZenRegister
public class Enrichment
{
    public static final String NAME = "Mekanism Enrichment Chamber";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Enrichment Chamber", ingredientInput, (IIngredient)itemOutput)) {
            final ItemStack output = CraftTweakerMC.getItemStack(itemOutput);
            final List<EnrichmentRecipe> recipes = new ArrayList<EnrichmentRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new EnrichmentRecipe(stack, output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Enrichment Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENRICHMENT_CHAMBER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemInput, @Optional final IIngredient itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Enrichment Chamber", itemInput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Enrichment Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENRICHMENT_CHAMBER, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Enrichment Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENRICHMENT_CHAMBER));
    }
}
