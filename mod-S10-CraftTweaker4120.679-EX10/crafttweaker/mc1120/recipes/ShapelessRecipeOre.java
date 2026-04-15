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
import net.minecraft.util.ResourceLocation;
import crafttweaker.api.recipes.ShapelessRecipe;
import crafttweaker.api.recipes.IMTRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;

@Deprecated
public class ShapelessRecipeOre extends ShapelessOreRecipe implements IMTRecipe
{
    private final ShapelessRecipe recipe;
    
    public ShapelessRecipeOre(final ResourceLocation group, final Object[] ingredients, final ShapelessRecipe recipe) {
        super(group, CraftTweakerMC.getItemStack(recipe.getOutput()), ingredients);
        this.recipe = recipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return this.recipe.matches(MCCraftingInventory.get(inventory));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        return CraftTweakerMC.getItemStack(this.recipe.getCraftingResult(MCCraftingInventory.get(inventory))).func_77946_l();
    }
    
    public ICraftingRecipe getRecipe() {
        return this.recipe;
    }
}
