// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine;

import mekanism.common.recipe.machines.MachineRecipe;
import net.minecraft.client.gui.FontRenderer;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.inputs.ItemStackInput;
import mezz.jei.api.ingredients.VanillaTypes;
import mekanism.common.recipe.outputs.ChanceOutput;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.common.recipe.machines.ChanceMachineRecipe;

public class ChanceMachineRecipeWrapper<RECIPE extends ChanceMachineRecipe<RECIPE>> extends MekanismRecipeWrapper<RECIPE>
{
    public ChanceMachineRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final ChanceOutput output = ((MachineRecipe<INPUT, ChanceOutput, RECIPE>)this.recipe).getOutput();
        ingredients.setInput(VanillaTypes.ITEM, (Object)((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this.recipe).getInput().ingredient);
        ingredients.setOutputs(VanillaTypes.ITEM, (List)Arrays.asList(output.primaryOutput, output.secondaryOutput));
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final ChanceOutput output = ((MachineRecipe<INPUT, ChanceOutput, RECIPE>)this.recipe).getOutput();
        if (output.hasSecondary()) {
            final FontRenderer fontRendererObj = minecraft.field_71466_p;
            fontRendererObj.func_175065_a(Math.round(output.secondaryChance * 100.0) + "%", 104.0f, 41.0f, 4210752, false);
        }
    }
}
