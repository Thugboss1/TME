// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.lumbermill;

import net.minecraftforge.fluids.FluidRegistry;
import java.util.List;
import java.util.Arrays;
import binnie.extratrees.items.ExtraTreeItems;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class LumbermillRecipeWrapper implements IRecipeWrapper
{
    private static final FluidStack WATER;
    private final ItemStack inputLog;
    private final ItemStack outputPlanks;
    
    public LumbermillRecipeWrapper(final ItemStack inputLog, final ItemStack outputPlanks) {
        this.inputLog = inputLog;
        this.outputPlanks = outputPlanks;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.inputLog);
        ingredients.setInput((Class)FluidStack.class, (Object)LumbermillRecipeWrapper.WATER);
        ingredients.setOutputs((Class)ItemStack.class, (List)Arrays.asList(ExtraTreeItems.Bark.get(2), this.outputPlanks, ExtraTreeItems.SAWDUST.get(2)));
    }
    
    static {
        WATER = new FluidStack(FluidRegistry.WATER, 300);
    }
}
