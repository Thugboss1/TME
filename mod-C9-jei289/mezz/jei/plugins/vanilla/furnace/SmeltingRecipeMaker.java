// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import java.util.Iterator;
import mezz.jei.api.recipe.IStackHelper;
import net.minecraft.item.ItemStack;
import java.util.Map;
import java.util.ArrayList;
import net.minecraft.item.crafting.FurnaceRecipes;
import java.util.List;
import mezz.jei.api.IJeiHelpers;

public final class SmeltingRecipeMaker
{
    private SmeltingRecipeMaker() {
    }
    
    public static List<SmeltingRecipe> getFurnaceRecipes(final IJeiHelpers helpers) {
        final IStackHelper stackHelper = helpers.getStackHelper();
        final FurnaceRecipes furnaceRecipes = FurnaceRecipes.func_77602_a();
        final Map<ItemStack, ItemStack> smeltingMap = furnaceRecipes.func_77599_b();
        final List<SmeltingRecipe> recipes = new ArrayList<SmeltingRecipe>();
        for (final Map.Entry<ItemStack, ItemStack> entry : smeltingMap.entrySet()) {
            final ItemStack input = entry.getKey();
            final ItemStack output = entry.getValue();
            final List<ItemStack> inputs = stackHelper.getSubtypes(input);
            final SmeltingRecipe recipe = new SmeltingRecipe(inputs, output);
            recipes.add(recipe);
        }
        return recipes;
    }
}
