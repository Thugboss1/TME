// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.furnace;

import net.minecraft.client.gui.FontRenderer;
import java.awt.Color;
import mezz.jei.util.Translator;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Collections;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class SmeltingRecipe implements IRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    
    public SmeltingRecipe(final List<ItemStack> inputs, final ItemStack output) {
        this.inputs = Collections.singletonList(inputs);
        this.output = output;
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, this.inputs);
        ingredients.setOutput(VanillaTypes.ITEM, this.output);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final FurnaceRecipes furnaceRecipes = FurnaceRecipes.func_77602_a();
        final float experience = furnaceRecipes.func_151398_b(this.output);
        if (experience > 0.0f) {
            final String experienceString = Translator.translateToLocalFormatted("gui.jei.category.smelting.experience", experience);
            final FontRenderer fontRenderer = minecraft.field_71466_p;
            final int stringWidth = fontRenderer.func_78256_a(experienceString);
            fontRenderer.func_78276_b(experienceString, recipeWidth - stringWidth, 0, Color.gray.getRGB());
        }
    }
}
