// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.assemblicator;

import java.util.ArrayList;
import java.util.List;
import mekanism.common.util.RecipeUtils;
import mekanism.common.util.StackUtils;
import mekanism.common.util.MekanismUtils;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class RecipeFormula
{
    public NonNullList<ItemStack> input;
    public IRecipe recipe;
    private InventoryCrafting dummy;
    
    public RecipeFormula(final World world, final NonNullList<ItemStack> inv) {
        this(world, inv, 0);
    }
    
    public RecipeFormula(final World world, final NonNullList<ItemStack> inv, final int start) {
        this.input = (NonNullList<ItemStack>)NonNullList.func_191197_a(9, (Object)ItemStack.field_190927_a);
        this.dummy = MekanismUtils.getDummyCraftingInv();
        for (int i = 0; i < 9; ++i) {
            this.input.set(i, (Object)StackUtils.size((ItemStack)inv.get(start + i), 1));
        }
        this.resetToRecipe();
        this.recipe = RecipeUtils.getRecipeFromGrid(this.dummy, world);
    }
    
    private void resetToRecipe() {
        for (int i = 0; i < 9; ++i) {
            this.dummy.func_70299_a(i, (ItemStack)this.input.get(i));
        }
    }
    
    public boolean matches(final World world, final NonNullList<ItemStack> newInput, final int start) {
        for (int i = 0; i < 9; ++i) {
            this.dummy.func_70299_a(i, (ItemStack)newInput.get(start + i));
        }
        return this.recipe.func_77569_a(this.dummy, world);
    }
    
    public boolean isIngredientInPos(final World world, final ItemStack stack, final int i) {
        this.resetToRecipe();
        this.dummy.func_70299_a(i, stack);
        return this.recipe.func_77569_a(this.dummy, world);
    }
    
    public boolean isIngredient(final World world, final ItemStack stack) {
        for (int i = 0; i < 9; ++i) {
            this.dummy.func_70299_a(i, stack);
            if (this.recipe.func_77569_a(this.dummy, world)) {
                return true;
            }
            this.dummy.func_70299_a(i, (ItemStack)this.input.get(i));
        }
        return false;
    }
    
    public List<Integer> getIngredientIndices(final World world, final ItemStack stack) {
        final List<Integer> ret = new ArrayList<Integer>();
        for (int i = 0; i < 9; ++i) {
            this.dummy.func_70299_a(i, stack);
            if (this.recipe.func_77569_a(this.dummy, world)) {
                ret.add(i);
            }
            this.dummy.func_70299_a(i, (ItemStack)this.input.get(i));
        }
        return ret;
    }
    
    public boolean isValidFormula(final World world) {
        return this.getRecipe(world) != null;
    }
    
    public IRecipe getRecipe(final World world) {
        return this.recipe;
    }
    
    public boolean isFormulaEqual(final World world, final RecipeFormula formula) {
        return formula.getRecipe(world) == this.getRecipe(world);
    }
}
