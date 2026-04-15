// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.polymeriser;

import binnie.genetics.item.GeneticLiquid;
import net.minecraftforge.fluids.FluidStack;
import binnie.genetics.machine.polymeriser.PolymeriserLogic;
import java.util.Arrays;
import net.minecraft.init.Items;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PolymeriserRecipeWrapper implements IRecipeWrapper
{
    private final ItemStack input;
    
    public PolymeriserRecipeWrapper(final ItemStack input) {
        this.input = input;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> inputs = new ArrayList<List<ItemStack>>();
        inputs.add(Collections.singletonList(this.input));
        inputs.add(Arrays.asList(new ItemStack(Items.field_151074_bl), null));
        ingredients.setInputLists((Class)ItemStack.class, (List)inputs);
        final int processCount = this.input.func_77952_i();
        final int dnaAmount = (int)(PolymeriserLogic.getDNAPerProcess(this.input) * processCount);
        final int bacteriaAmount = (int)(PolymeriserLogic.getBacteriaPerProcess(this.input) * processCount);
        ingredients.setInputs((Class)FluidStack.class, (List)Arrays.asList(GeneticLiquid.RawDNA.get(dnaAmount), GeneticLiquid.BacteriaPoly.get(bacteriaAmount)));
        final ItemStack output = this.input.func_77946_l();
        output.func_77964_b(0);
        ingredients.setOutput((Class)ItemStack.class, (Object)output);
    }
}
