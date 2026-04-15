// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import java.util.List;
import javax.annotation.Nullable;

public interface IGuiIngredient<T>
{
    @Nullable
    T getDisplayedIngredient();
    
    List<T> getAllIngredients();
    
    boolean isInput();
    
    void drawHighlight(final Minecraft p0, final Color p1, final int p2, final int p3);
}
