// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.item.ItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.IAction;

public class ActionAddFurnaceRecipe implements IAction
{
    private final IIngredient ingredient;
    private final ItemStack[] input;
    private final ItemStack output;
    private final double xp;
    
    public ActionAddFurnaceRecipe(final IIngredient ingredient, final ItemStack[] input, final ItemStack output, final double xp) {
        this.ingredient = ingredient;
        this.input = input;
        this.output = output;
        this.xp = xp;
    }
    
    @Override
    public void apply() {
        for (final ItemStack inputStack : this.input) {
            FurnaceRecipes.func_77602_a().func_151394_a(inputStack, this.output, (float)this.xp);
        }
    }
    
    @Override
    public String describe() {
        return "Adding furnace recipe for " + this.ingredient;
    }
}
