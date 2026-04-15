// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei.machine.other;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.InfuseStorage;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import java.util.Arrays;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Collections;
import mekanism.common.recipe.inputs.InfusionInput;
import mezz.jei.api.ingredients.IIngredients;
import mekanism.client.jei.machine.MekanismRecipeWrapper;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;

public class MetallurgicInfuserRecipeWrapper<RECIPE extends MetallurgicInfuserRecipe> extends MekanismRecipeWrapper<RECIPE>
{
    public MetallurgicInfuserRecipeWrapper(final RECIPE recipe) {
        super(recipe);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<ItemStack> inputStacks = Collections.singletonList(((InfusionInput)this.recipe.recipeInput).inputStack);
        final List<ItemStack> infuseStacks = MetallurgicInfuserRecipeCategory.getInfuseStacks(((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this.recipe).getInput().infuse.getType());
        ingredients.setInput(VanillaTypes.ITEM, (Object)((InfusionInput)this.recipe.recipeInput).inputStack);
        ingredients.setInputLists(VanillaTypes.ITEM, (List)Arrays.asList(inputStacks, infuseStacks));
        ingredients.setOutput(VanillaTypes.ITEM, (Object)((ItemStackOutput)this.recipe.recipeOutput).output);
    }
    
    public void drawInfo(final Minecraft mc, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (mc.field_71462_r != null) {
            mc.field_71446_o.func_110577_a(TextureMap.field_110575_b);
            mc.field_71462_r.func_175175_a(2, 2, ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this.recipe).getInput().infuse.getType().sprite, 4, 52);
        }
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (mouseX >= 2 && mouseX < 6 && mouseY >= 2 && mouseY < 54) {
            final InfuseStorage infuse = ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this.recipe).getInput().infuse;
            return Collections.singletonList(infuse.getType().getLocalizedName() + ": " + infuse.getAmount());
        }
        return Collections.emptyList();
    }
}
