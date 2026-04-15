// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.isolator;

import binnie.genetics.item.GeneticsItems;
import forestry.core.fluids.Fluids;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class IsolatorRecipeWrapper implements IRecipeWrapper
{
    private static final FluidStack ETHANOL;
    private static final ItemStack EMPTY_SEQUENCE;
    private static final ItemStack ENZYME;
    private final ItemStack input;
    private final ItemStack output;
    
    public IsolatorRecipeWrapper(final ItemStack input, final ItemStack output) {
        this.input = input;
        this.output = output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> inputs = new ArrayList<ItemStack>();
        inputs.add(this.input);
        inputs.add(IsolatorRecipeWrapper.EMPTY_SEQUENCE);
        inputs.add(IsolatorRecipeWrapper.ENZYME);
        ingredients.setInputs((Class)ItemStack.class, (List)inputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
        ingredients.setInput((Class)FluidStack.class, (Object)IsolatorRecipeWrapper.ETHANOL);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final float loss = 0.05f;
        final String lossString = String.format("Loss: %.0f%%", loss * 100.0f);
        minecraft.field_71466_p.func_78276_b(lossString, 42, 0, Color.gray.getRGB());
    }
    
    static {
        ETHANOL = Fluids.BIO_ETHANOL.getFluid(10);
        EMPTY_SEQUENCE = GeneticsItems.EmptySequencer.get(1);
        ENZYME = GeneticsItems.Enzyme.get(1);
    }
}
