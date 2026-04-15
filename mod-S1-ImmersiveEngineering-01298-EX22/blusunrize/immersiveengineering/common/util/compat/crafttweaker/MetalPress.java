// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import com.google.common.collect.Multimap;
import com.google.common.collect.ArrayListMultimap;
import java.util.Collection;
import java.util.ArrayList;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.List;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.MetalPressRecipe;
import blusunrize.immersiveengineering.api.ApiUtils;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.MetalPress")
public class MetalPress
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final IItemStack mold, final int energy, @Optional final int inputSize) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            return;
        }
        final ItemStack sOut = CraftTweakerHelper.toStack(output);
        final ItemStack sMold = CraftTweakerHelper.toStack(mold);
        if (!sOut.func_190926_b() && !sMold.func_190926_b()) {
            final MetalPressRecipe r = new MetalPressRecipe(sOut, oInput, ApiUtils.createComparableItemStack(sMold, true), energy);
            if (inputSize > 0) {
                r.setInputSize(inputSize);
            }
            CraftTweakerAPI.apply((IAction)new Add(r));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeRecipeByMold(final IItemStack mold) {
        CraftTweakerAPI.apply((IAction)new RemoveByMold(CraftTweakerHelper.toStack(mold)));
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final MetalPressRecipe recipe;
        
        public Add(final MetalPressRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            MetalPressRecipe.recipeList.put((Object)this.recipe.mold, (Object)this.recipe);
        }
        
        public String describe() {
            return "Adding Metal Press Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<MetalPressRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = MetalPressRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing Metal Press Recipes for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveByMold implements IAction
    {
        private final ComparableItemStack mold;
        List<MetalPressRecipe> removedRecipes;
        
        public RemoveByMold(final ItemStack mold) {
            this.mold = ApiUtils.createComparableItemStack(mold, true);
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<MetalPressRecipe>(MetalPressRecipe.recipeList.get((Object)this.mold));
            MetalPressRecipe.recipeList.removeAll((Object)this.mold);
        }
        
        public String describe() {
            return "Removing Metal Press Recipes for Mold: " + this.mold.stack.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        ArrayListMultimap<ComparableItemStack, MetalPressRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = (ArrayListMultimap<ComparableItemStack, MetalPressRecipe>)ArrayListMultimap.create((Multimap)MetalPressRecipe.recipeList);
            MetalPressRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Metal Press Recipes";
        }
    }
}
