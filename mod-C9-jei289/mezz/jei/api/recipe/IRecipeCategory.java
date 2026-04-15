// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe;

import java.util.Collections;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IDrawable;

public interface IRecipeCategory<T extends IRecipeWrapper>
{
    String getUid();
    
    String getTitle();
    
    String getModName();
    
    IDrawable getBackground();
    
    @Nullable
    default IDrawable getIcon() {
        return null;
    }
    
    default void drawExtras(final Minecraft minecraft) {
    }
    
    void setRecipe(final IRecipeLayout p0, final T p1, final IIngredients p2);
    
    default List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return Collections.emptyList();
    }
}
