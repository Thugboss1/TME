// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.ArcFurnaceRecipe;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.ArcFurnace")
public class ArcFurnace
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final IItemStack slag, final int time, final int energyPerTick, @Optional final IIngredient[] additives, @Optional final String specialRecipeType) {
        final Object oInput = CraftTweakerHelper.toObject(input);
        if (oInput == null) {
            return;
        }
        Object[] adds = null;
        if (additives != null) {
            adds = new Object[additives.length];
            for (int i = 0; i < additives.length; ++i) {
                adds[i] = CraftTweakerHelper.toObject(additives[i]);
            }
        }
        final ArcFurnaceRecipe r = new ArcFurnaceRecipe(CraftTweakerHelper.toStack(output), oInput, CraftTweakerHelper.toStack(slag), time, energyPerTick, adds);
        if (specialRecipeType != null) {
            r.setSpecialRecipeType(specialRecipeType);
        }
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
        private final ArcFurnaceRecipe recipe;
        
        public Add(final ArcFurnaceRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            ArcFurnaceRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding ArcFurnace Recipe for " + this.recipe.output.func_82833_r();
        }
    }
    
    private static class Remove implements IAction
    {
        private final ItemStack output;
        List<ArcFurnaceRecipe> removedRecipes;
        
        public Remove(final ItemStack output) {
            this.output = output;
        }
        
        public void apply() {
            this.removedRecipes = ArcFurnaceRecipe.removeRecipes(this.output);
        }
        
        public String describe() {
            return "Removing ArcFurnace Recipe for " + this.output.func_82833_r();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<ArcFurnaceRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<ArcFurnaceRecipe>(ArcFurnaceRecipe.recipeList);
            ArcFurnaceRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all ArcFurnace Recipes";
        }
    }
}
