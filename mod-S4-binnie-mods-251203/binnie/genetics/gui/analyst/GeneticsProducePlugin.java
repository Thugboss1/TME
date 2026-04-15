// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraft.item.crafting.Ingredient;
import java.util.Iterator;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.FurnaceRecipes;
import binnie.core.util.ForestryRecipeUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import binnie.genetics.api.analyst.IProducePlugin;

public class GeneticsProducePlugin implements IProducePlugin
{
    @Override
    public void getFluids(final ItemStack inputStack, final NonNullList<FluidStack> outputFluids) {
        ForestryRecipeUtil.getSqueezerFluidOutputs(inputStack, outputFluids);
    }
    
    @Override
    public void getFluids(final FluidStack inputFluid, final NonNullList<FluidStack> outputFluids) {
    }
    
    @Override
    public void getItems(final ItemStack inputStack, final NonNullList<ItemStack> outputItems) {
        ForestryRecipeUtil.getCentrifugeOutputs(inputStack, outputItems);
        ForestryRecipeUtil.getSqueezerOutputs(inputStack, outputItems);
        final ItemStack smeltingResult = FurnaceRecipes.func_77602_a().func_151395_a(inputStack);
        if (!smeltingResult.func_190926_b()) {
            outputItems.add((Object)smeltingResult);
        }
        getCrafting(inputStack, outputItems);
    }
    
    private static void getCrafting(final ItemStack inputStack, final NonNullList<ItemStack> outputItems) {
        for (final IRecipe recipe : ForgeRegistries.RECIPES.getValuesCollection()) {
            final ItemStack recipeOutput = recipe.func_77571_b();
            if (!recipeOutput.func_190926_b() && matches(recipe, inputStack)) {
                outputItems.add((Object)recipeOutput);
            }
        }
    }
    
    private static boolean matches(final IRecipe recipe, final ItemStack inputStack) {
        final NonNullList<Ingredient> ingredients = (NonNullList<Ingredient>)recipe.func_192400_c();
        if (ingredients.isEmpty()) {
            return false;
        }
        for (final Ingredient ingredient : ingredients) {
            if (!ingredient.apply(inputStack)) {
                return false;
            }
        }
        return true;
    }
}
