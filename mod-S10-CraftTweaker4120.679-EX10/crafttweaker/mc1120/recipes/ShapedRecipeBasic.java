// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.recipes.ICraftingRecipe;
import crafttweaker.api.item.IItemStack;
import net.minecraft.item.ItemStack;
import crafttweaker.api.recipes.ICraftingInventory;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import crafttweaker.api.recipes.ShapedRecipe;
import crafttweaker.api.recipes.IMTRecipe;
import net.minecraft.item.crafting.ShapedRecipes;

@Deprecated
public class ShapedRecipeBasic extends ShapedRecipes implements IMTRecipe
{
    private final ShapedRecipe recipe;
    
    public ShapedRecipeBasic(final String name, final NonNullList<Ingredient> basicInputs, final ShapedRecipe recipe) {
        super(name, recipe.getWidth(), recipe.getHeight(), (NonNullList)basicInputs, CraftTweakerMC.getItemStack(recipe.getOutput()));
        this.recipe = recipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return this.recipe.matches(MCCraftingInventory.get(inventory));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        final IItemStack result = this.recipe.getCraftingResult(MCCraftingInventory.get(inventory));
        if (result == null) {
            return ItemStack.field_190927_a;
        }
        return CraftTweakerMC.getItemStack(result).func_77946_l();
    }
    
    public ICraftingRecipe getRecipe() {
        return this.recipe;
    }
}
