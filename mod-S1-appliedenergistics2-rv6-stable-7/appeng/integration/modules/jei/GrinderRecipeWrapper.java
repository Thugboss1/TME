// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import net.minecraft.client.gui.FontRenderer;
import java.awt.Color;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import java.util.List;
import java.util.function.Consumer;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredients;
import appeng.api.features.IGrinderRecipe;
import mezz.jei.api.recipe.IRecipeWrapper;

class GrinderRecipeWrapper implements IRecipeWrapper
{
    private final IGrinderRecipe recipe;
    
    GrinderRecipeWrapper(final IGrinderRecipe recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)ItemStack.class, (Object)this.recipe.getInput());
        final List<ItemStack> outputs = new ArrayList<ItemStack>(3);
        outputs.add(this.recipe.getOutput());
        this.recipe.getOptionalOutput().ifPresent(outputs::add);
        this.recipe.getSecondOptionalOutput().ifPresent(outputs::add);
        ingredients.setOutputs((Class)ItemStack.class, (List)outputs);
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final FontRenderer fr = Minecraft.func_71410_x().field_71466_p;
        int x = 118;
        final float scale = 0.85f;
        final float invScale = 1.1764705f;
        GlStateManager.func_179152_a(0.85f, 0.85f, 1.0f);
        if (this.recipe.getOptionalOutput() != null) {
            final String text = String.format("%d%%", (int)(this.recipe.getOptionalChance() * 100.0f));
            final float width = fr.func_78256_a(text) * 0.85f;
            final int xScaled = Math.round((x + (18.0f - width) / 2.0f) * 1.1764705f);
            fr.func_78276_b(text, xScaled, 76, Color.gray.getRGB());
            x += 18;
        }
        if (this.recipe.getSecondOptionalOutput() != null) {
            final String text = String.format("%d%%", (int)(this.recipe.getSecondOptionalChance() * 100.0f));
            final float width = fr.func_78256_a(text) * 0.85f;
            final int xScaled = Math.round((x + (18.0f - width) / 2.0f) * 1.1764705f);
            fr.func_78276_b(text, xScaled, 76, Color.gray.getRGB());
        }
        GlStateManager.func_179152_a(1.1764705f, 1.1764705f, 1.0f);
    }
}
