// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.recipes.ICraftingRecipe;
import net.minecraft.item.ItemStack;
import crafttweaker.api.recipes.ICraftingInventory;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import crafttweaker.api.recipes.ShapelessRecipe;
import crafttweaker.api.recipes.IMTRecipe;
import net.minecraft.item.crafting.ShapelessRecipes;

@Deprecated
public class ShapelessRecipeBasic extends ShapelessRecipes implements IMTRecipe
{
    private final ShapelessRecipe recipe;
    
    public ShapelessRecipeBasic(final String name, final NonNullList<Ingredient> ingredients, final ShapelessRecipe recipe) {
        super(name, CraftTweakerMC.getItemStack(recipe.getOutput()), (NonNullList)ingredients);
        this.recipe = recipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return this.recipe.matches(MCCraftingInventory.get(inventory));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        if (this.recipe.getCraftingResult(MCCraftingInventory.get(inventory)) != null) {
            return CraftTweakerMC.getItemStack(this.recipe.getCraftingResult(MCCraftingInventory.get(inventory))).func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    public ICraftingRecipe getRecipe() {
        return this.recipe;
    }
}
