// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.incubator;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.awt.Color;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.ingredients.IIngredients;
import binnie.genetics.machine.incubator.IIncubatorRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

public class IncubatorRecipeWrapper implements IRecipeWrapper
{
    private final IIncubatorRecipe recipe;
    
    public IncubatorRecipeWrapper(final IIncubatorRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)this.recipe.getInput());
        final FluidStack fluidOutput = this.recipe.getOutput();
        if (fluidOutput != null) {
            ingredients.setOutput((Class)FluidStack.class, (Object)fluidOutput);
        }
        ingredients.setInput((Class)ItemStack.class, (Object)this.recipe.getInputStack());
        final ItemStack output = this.recipe.getExpectedOutput();
        if (!output.func_190926_b()) {
            ingredients.setOutput((Class)ItemStack.class, (Object)output);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final float loss = this.recipe.getLossChance();
        if (loss > 0.0f) {
            minecraft.field_71466_p.func_78276_b("Item", 24, 0, Color.gray.getRGB());
            final String lossString = String.format("Loss: %.0f%%", loss * 100.0f);
            minecraft.field_71466_p.func_78276_b(lossString, 24, 10, Color.gray.getRGB());
        }
    }
}
