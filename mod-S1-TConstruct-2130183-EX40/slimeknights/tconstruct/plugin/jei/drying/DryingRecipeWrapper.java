// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.drying;

import java.awt.Color;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import com.google.common.collect.ImmutableList;
import slimeknights.tconstruct.library.DryingRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DryingRecipeWrapper implements IRecipeWrapper
{
    protected final List<List<ItemStack>> input;
    protected final List<ItemStack> output;
    protected final int time;
    
    public DryingRecipeWrapper(final DryingRecipe recipe) {
        this.input = (List<List<ItemStack>>)ImmutableList.of((Object)recipe.input.getInputs());
        this.output = (List<ItemStack>)ImmutableList.of((Object)recipe.getResult());
        this.time = recipe.getTime();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.input);
        ingredients.setOutputs((Class)ItemStack.class, (List)this.output);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        String minStr = "";
        String secStr = "";
        final int minutes = this.time / 20 / 60;
        if (minutes > 0) {
            minStr = String.valueOf(minutes) + "m";
        }
        final int seconds = this.time / 20 % 60;
        if (seconds > 0) {
            if (minutes > 0) {
                secStr += " ";
            }
            secStr = secStr + String.valueOf(seconds) + "s";
        }
        final String timeStr = minStr + secStr;
        final int x = 80 - minecraft.field_71466_p.func_78256_a(timeStr) / 2;
        minecraft.field_71466_p.func_78276_b(timeStr, x, 5, Color.gray.getRGB());
    }
}
