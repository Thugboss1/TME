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
import crafttweaker.api.recipes.ShapedRecipe;
import crafttweaker.api.recipes.IMTRecipe;
import net.minecraftforge.oredict.ShapedOreRecipe;

@Deprecated
public class ShapedRecipeOre extends ShapedOreRecipe implements IMTRecipe
{
    private final ShapedRecipe recipe;
    
    public ShapedRecipeOre(final ResourceLocation name, final Object[] contents, final ShapedRecipe recipe) {
        super(name, CraftTweakerMC.getItemStack(recipe.getOutput()), contents);
        this.recipe = recipe;
    }
    
    public boolean func_77569_a(final InventoryCrafting inventory, final World world) {
        return this.recipe.matches(MCCraftingInventory.get(inventory));
    }
    
    public ItemStack func_77572_b(final InventoryCrafting inventory) {
        if (this.recipe != null && this.recipe.getCraftingResult(MCCraftingInventory.get(inventory)) != null) {
            return CraftTweakerMC.getItemStack(this.recipe.getCraftingResult(MCCraftingInventory.get(inventory))).func_77946_l();
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_77571_b() {
        return CraftTweakerMC.getItemStack(this.recipe.getOutput());
    }
    
    public ICraftingRecipe getRecipe() {
        return this.recipe;
    }
}
