// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;

public interface IRecipeWrapper
{
    void getIngredients(final IIngredients p0);
    
    default void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
    }
    
    default List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
    
    default boolean handleClick(final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
