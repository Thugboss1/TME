// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import com.google.common.collect.Multimap;
import com.google.common.collect.ArrayListMultimap;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Blueprint")
public class Blueprint
{
    @ZenMethod
    public static void addRecipe(final String category, final IItemStack output, final IIngredient[] inputs) {
        final Object[] oInputs = new Object[inputs.length];
        for (int i = 0; i < inputs.length; ++i) {
            oInputs[i] = CraftTweakerHelper.toObject(inputs[i]);
        }
        final BlueprintCraftingRecipe r = new BlueprintCraftingRecipe(category, CraftTweakerHelper.toStack(output), oInputs);
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        CraftTweakerAPI.apply((IAction)new Remove(CraftTweakerHelper.toStack(output)));
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final BlueprintCraftingRecipe recipe;
        
        public Add(final BlueprintCraftingRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            if (!BlueprintCraftingRecipe.blueprintCategories.contains(this.recipe.blueprintCategory)) {
                BlueprintCraftingRecipe.blueprintCategories.add(this.recipe.blueprintCategory);
            }
            BlueprintCraftingRecipe.recipeList.put((Object)this.recipe.blueprintCategory, (Object)this.recipe);
        }
        
        public String describe() {
            return "Adding Blueprint Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<BlueprintCraftingRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<BlueprintCraftingRecipe>();
            final Iterator<String> itCat = BlueprintCraftingRecipe.blueprintCategories.iterator();
            while (itCat.hasNext()) {
                final String category = itCat.next();
                final Iterator<BlueprintCraftingRecipe> it = BlueprintCraftingRecipe.recipeList.get((Object)category).iterator();
                while (it.hasNext()) {
                    final BlueprintCraftingRecipe ir = it.next();
                    if (OreDictionary.itemMatches(ir.output, this.output, true) && ItemStack.func_77970_a(ir.output, this.output)) {
                        this.removedRecipes.add(ir);
                        it.remove();
                    }
                }
                if (BlueprintCraftingRecipe.recipeList.get((Object)category).isEmpty()) {
                    itCat.remove();
                }
            }
        }
        
        public String describe() {
            return "Removing Blueprint Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        ArrayListMultimap<String, BlueprintCraftingRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = (ArrayListMultimap<String, BlueprintCraftingRecipe>)ArrayListMultimap.create((Multimap)BlueprintCraftingRecipe.recipeList);
            BlueprintCraftingRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Blueprint Recipes";
        }
    }
}
