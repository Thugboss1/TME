// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.integration.jei.category;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import thelm.packagedauto.api.IRecipeInfo;
import mezz.jei.api.recipe.IRecipeWrapper;

public class PackageProcessingWrapper implements IRecipeWrapper
{
    public final IRecipeInfo recipe;
    
    public PackageProcessingWrapper(final IRecipeInfo recipe) {
        this.recipe = recipe;
    }
    
    public void getIngredients(final IIngredients ingredients) {
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final FontRenderer font = minecraft.field_71466_p;
        final String s = this.recipe.getRecipeType().getLocalizedName();
        font.func_78276_b(s, recipeWidth / 2 - font.func_78256_a(s) / 2, 0, 4210752);
    }
}
