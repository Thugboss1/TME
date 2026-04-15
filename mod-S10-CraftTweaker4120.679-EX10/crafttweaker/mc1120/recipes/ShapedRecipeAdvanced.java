// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.recipes;

import crafttweaker.api.recipes.ICraftingRecipe;
import net.minecraft.util.NonNullList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import crafttweaker.api.recipes.ICraftingInventory;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.recipes.ShapedRecipe;
import crafttweaker.api.recipes.IMTRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Deprecated
public class ShapedRecipeAdvanced extends IForgeRegistryEntry.Impl<IRecipe> implements IRecipe, IMTRecipe
{
    private final ShapedRecipe recipe;
    
    public ShapedRecipeAdvanced(final ShapedRecipe recipe) {
        this.recipe = recipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return this.recipe.matches(MCCraftingInventory.get(inventory));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        return CraftTweakerMC.getItemStack(this.recipe.getCraftingResult(MCCraftingInventory.get(inventory))).func_77946_l();
    }
    
    public boolean func_194133_a(final int x, final int y) {
        return x >= this.recipe.getWidth() && y >= this.recipe.getHeight();
    }
    
    public ItemStack func_77571_b() {
        return CraftTweakerMC.getItemStack(this.recipe.getOutput());
    }
    
    public NonNullList<ItemStack> func_179532_b(final InventoryCrafting inv) {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    public ICraftingRecipe getRecipe() {
        return this.recipe;
    }
}
