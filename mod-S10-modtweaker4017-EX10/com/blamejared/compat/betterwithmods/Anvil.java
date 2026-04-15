// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.registry.anvil.ShapelessAnvilRecipe;
import java.util.Iterator;
import net.minecraft.item.crafting.IRecipe;
import betterwithmods.common.registry.anvil.AnvilCraftingManager;
import betterwithmods.common.registry.anvil.ShapedAnvilRecipe;
import betterwithmods.module.gameplay.AnvilRecipes;
import net.minecraft.util.ResourceLocation;
import com.blamejared.mtlib.utils.BaseAction;
import com.blamejared.mtlib.helpers.InputHelper;
import java.util.ArrayList;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import com.blamejared.ModTweaker;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Anvil")
@ModOnly("betterwithmods")
@ZenRegister
public class Anvil
{
    @ZenMethod
    public static void addShaped(final IItemStack output, final IIngredient[][] inputs) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddShaped(output, inputs));
    }
    
    @ZenMethod
    public static void addShapeless(final IItemStack output, final IIngredient[] inputs) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new AddShapeless(output, inputs));
    }
    
    @ZenMethod
    public static void removeShaped(final IItemStack output, @Optional final IIngredient[][] ingredients) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveShaped(output, ingredients));
    }
    
    @ZenMethod
    public static void removeShapeless(final IItemStack output, @Optional final IIngredient[] ingredients) {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveShapeless(output, ingredients));
    }
    
    @ZenMethod
    public static void removeAll() {
        ModTweaker.LATE_REMOVALS.add((IAction)new RemoveAll());
    }
    
    public static Object[] toShapedAnvilObjects(final IIngredient[][] ingredients) {
        if (ingredients == null) {
            return null;
        }
        final ArrayList prep = new ArrayList();
        char chr = 'a';
        for (int y = 0; y < 4; ++y) {
            final StringBuilder matrix = new StringBuilder();
            for (int x = 0; x < 4; ++x) {
                if (x < ingredients.length && ingredients[x] != null && y < ingredients[x].length) {
                    if (ingredients[x][y] != null) {
                        prep.add(chr);
                        prep.add(InputHelper.toObject(ingredients[x][y]));
                        matrix.append(chr);
                        ++chr;
                    }
                    else {
                        matrix.append(' ');
                    }
                }
            }
            if (matrix.length() > 0) {
                prep.add(y, matrix.toString());
            }
        }
        return prep.toArray();
    }
    
    public static class AddShaped extends BaseAction
    {
        private final IItemStack output;
        private final IIngredient[][] ingredients;
        
        public AddShaped(final IItemStack output, final IIngredient[][] ingredients) {
            super("Add Anvil Shaped Recipe");
            this.output = output;
            this.ingredients = ingredients;
        }
        
        public void apply() {
            AnvilRecipes.addSteelShapedRecipe(new ResourceLocation("crafttweaker", this.name), InputHelper.toStack(this.output), Anvil.toShapedAnvilObjects(this.ingredients));
        }
        
        protected String getRecipeInfo() {
            return this.output.getDisplayName();
        }
    }
    
    public static class AddShapeless extends BaseAction
    {
        private final IItemStack output;
        private final IIngredient[] ingredients;
        
        public AddShapeless(final IItemStack output, final IIngredient[] ingredients) {
            super("Add Anvil Shapeless Recipe");
            this.output = output;
            this.ingredients = ingredients;
        }
        
        public void apply() {
            AnvilRecipes.addSteelShapelessRecipe(new ResourceLocation("crafttweaker", this.name), InputHelper.toStack(this.output), InputHelper.toObjects(this.ingredients));
        }
        
        protected String getRecipeInfo() {
            return this.output.getDisplayName();
        }
    }
    
    public static class RemoveShaped extends BaseAction
    {
        private final IItemStack output;
        private final IIngredient[][] ingredients;
        
        protected RemoveShaped(final IItemStack output, final IIngredient[][] ingredients) {
            super("Remove Shaped Anvil");
            this.output = output;
            this.ingredients = ingredients;
        }
        
        public void apply() {
            if (this.ingredients != null) {
                final IRecipe removal = (IRecipe)new ShapedAnvilRecipe(new ResourceLocation("crafttweaker", this.name), InputHelper.toStack(this.output), Anvil.toShapedAnvilObjects(this.ingredients));
                final Iterator<IRecipe> iterator = AnvilCraftingManager.ANVIL_CRAFTING.iterator();
                while (iterator.hasNext()) {
                    final IRecipe recipe = iterator.next();
                    if (recipe.func_77571_b().func_77969_a(removal.func_77571_b()) && removal.func_192400_c().equals((Object)recipe.func_192400_c())) {
                        iterator.remove();
                    }
                }
            }
            else {
                final Iterator<IRecipe> iterator2 = AnvilCraftingManager.ANVIL_CRAFTING.iterator();
                while (iterator2.hasNext()) {
                    final IRecipe recipe2 = iterator2.next();
                    if (recipe2.func_77571_b().func_77969_a(InputHelper.toStack(this.output))) {
                        iterator2.remove();
                    }
                }
            }
        }
        
        protected String getRecipeInfo() {
            return this.output.getDisplayName();
        }
    }
    
    public static class RemoveShapeless extends BaseAction
    {
        private final IItemStack output;
        private final IIngredient[] ingredients;
        
        protected RemoveShapeless(final IItemStack output, final IIngredient[] ingredients) {
            super("Remove Shapeless Anvil");
            this.output = output;
            this.ingredients = ingredients;
        }
        
        public void apply() {
            if (this.ingredients != null) {
                final IRecipe removal = (IRecipe)new ShapelessAnvilRecipe(new ResourceLocation("crafttweaker", this.name), InputHelper.toStack(this.output), InputHelper.toObjects(this.ingredients));
                final Iterator<IRecipe> iterator = AnvilCraftingManager.ANVIL_CRAFTING.iterator();
                while (iterator.hasNext()) {
                    final IRecipe recipe = iterator.next();
                    if (recipe.func_77571_b().func_77969_a(removal.func_77571_b()) && removal.func_192400_c().equals((Object)recipe.func_192400_c())) {
                        iterator.remove();
                    }
                }
            }
            else {
                final Iterator<IRecipe> iterator2 = AnvilCraftingManager.ANVIL_CRAFTING.iterator();
                while (iterator2.hasNext()) {
                    final IRecipe recipe2 = iterator2.next();
                    if (recipe2.func_77571_b().func_77969_a(InputHelper.toStack(this.output))) {
                        iterator2.remove();
                    }
                }
            }
        }
        
        protected String getRecipeInfo() {
            return this.output.getDisplayName();
        }
    }
    
    public static class RemoveAll extends BaseAction
    {
        protected RemoveAll() {
            super("Remove All Anvil");
        }
        
        public void apply() {
            AnvilCraftingManager.ANVIL_CRAFTING.clear();
        }
        
        protected String getRecipeInfo() {
            return "all";
        }
    }
}
