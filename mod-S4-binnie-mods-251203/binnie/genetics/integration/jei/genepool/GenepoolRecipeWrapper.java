// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.genepool;

import binnie.genetics.item.GeneticsItems;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.ArrayList;
import mezz.jei.api.ingredients.IIngredients;
import forestry.core.fluids.Fluids;
import binnie.genetics.item.GeneticLiquid;
import binnie.genetics.machine.genepool.GenepoolLogic;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class GenepoolRecipeWrapper implements IRecipeWrapper
{
    private static final ItemStack ENZYME;
    private final ItemStack input;
    private final FluidStack dnaOutput;
    private final FluidStack ethanolInput;
    
    public GenepoolRecipeWrapper(final ItemStack input) {
        this.input = input;
        final int dnaAmount = GenepoolLogic.getDNAAmount(input);
        this.dnaOutput = GeneticLiquid.RawDNA.get(dnaAmount);
        this.ethanolInput = Fluids.BIO_ETHANOL.getFluid(Math.round(dnaAmount * 1.2f));
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> inputs = new ArrayList<ItemStack>();
        inputs.add(GenepoolRecipeWrapper.ENZYME);
        inputs.add(this.input);
        ingredients.setInputs((Class)ItemStack.class, (List)inputs);
        ingredients.setInput((Class)FluidStack.class, (Object)this.ethanolInput);
        ingredients.setOutput((Class)FluidStack.class, (Object)this.dnaOutput);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final float usedEnzyme = 0.25f;
        final String usedString = String.format("%.2f", usedEnzyme);
        minecraft.field_71466_p.func_78276_b(usedString, 22, 20, Color.gray.getRGB());
    }
    
    static {
        ENZYME = GeneticsItems.Enzyme.get(1);
    }
}
