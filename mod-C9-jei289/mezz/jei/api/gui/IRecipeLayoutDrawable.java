// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;

public interface IRecipeLayoutDrawable extends IRecipeLayout
{
    void setPosition(final int p0, final int p1);
    
    void drawRecipe(final Minecraft p0, final int p1, final int p2);
    
    void drawOverlays(final Minecraft p0, final int p1, final int p2);
    
    boolean isMouseOver(final int p0, final int p1);
    
    @Nullable
    Object getIngredientUnderMouse(final int p0, final int p1);
    
    @Deprecated
    void draw(final Minecraft p0, final int p1, final int p2);
}
