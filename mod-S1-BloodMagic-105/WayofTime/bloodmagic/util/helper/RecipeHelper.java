// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import WayofTime.bloodmagic.core.registry.TartaricForgeRecipeRegistry;
import WayofTime.bloodmagic.recipe.TartaricForgeRecipe;
import WayofTime.bloodmagic.core.registry.AltarRecipeRegistry;
import java.util.Iterator;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;

public class RecipeHelper
{
    public static IRecipe getRecipeForOutput(final ItemStack stack) {
        for (final IRecipe recipe : ForgeRegistries.RECIPES.getValues()) {
            if (recipe != null) {
                final ItemStack resultStack = recipe.func_77571_b();
                if (!resultStack.func_190926_b() && resultStack.func_77973_b() == stack.func_77973_b() && resultStack.func_77952_i() == stack.func_77952_i()) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
    
    public static AltarRecipeRegistry.AltarRecipe getAltarRecipeForOutput(final ItemStack stack) {
        for (final AltarRecipeRegistry.AltarRecipe recipe : AltarRecipeRegistry.getRecipes().values()) {
            if (recipe != null && !recipe.isFillable()) {
                final ItemStack resultStack = recipe.getOutput();
                if (!resultStack.func_190926_b() && resultStack.func_77973_b() == stack.func_77973_b() && resultStack.func_77952_i() == stack.func_77952_i()) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
    
    public static TartaricForgeRecipe getForgeRecipeForOutput(final ItemStack stack) {
        for (final TartaricForgeRecipe recipe : TartaricForgeRecipeRegistry.getRecipeList()) {
            if (recipe != null) {
                final ItemStack resultStack = recipe.getRecipeOutput();
                if (!resultStack.func_190926_b() && resultStack.func_77973_b() == stack.func_77973_b() && resultStack.func_77952_i() == stack.func_77952_i()) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
}
