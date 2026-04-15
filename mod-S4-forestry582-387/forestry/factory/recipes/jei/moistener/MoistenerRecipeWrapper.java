// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.moistener;

import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.recipes.IMoistenerRecipe;
import forestry.core.recipes.jei.ForestryRecipeWrapper;

public class MoistenerRecipeWrapper extends ForestryRecipeWrapper<IMoistenerRecipe>
{
    private final MoistenerFuel fuel;
    
    public MoistenerRecipeWrapper(final IMoistenerRecipe recipe, final MoistenerFuel fuel) {
        super(recipe);
        this.fuel = fuel;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final IMoistenerRecipe recipe = this.getRecipe();
        final List<ItemStack> itemStackInputs = new ArrayList<ItemStack>();
        itemStackInputs.add(recipe.getResource());
        final ItemStack fuelItem = this.fuel.getItem();
        itemStackInputs.add(fuelItem);
        ingredients.setInputs(VanillaTypes.ITEM, (List)itemStackInputs);
        final List<ItemStack> itemStackOutputs = new ArrayList<ItemStack>();
        itemStackOutputs.add(recipe.getProduct());
        final ItemStack fuelProduct = this.fuel.getProduct();
        itemStackOutputs.add(fuelProduct);
        ingredients.setOutputs(VanillaTypes.ITEM, (List)itemStackOutputs);
        ingredients.setInput(VanillaTypes.FLUID, (Object)new FluidStack(FluidRegistry.WATER, recipe.getTimePerItem() / 4));
    }
    
    public MoistenerFuel getFuel() {
        return this.fuel;
    }
}
