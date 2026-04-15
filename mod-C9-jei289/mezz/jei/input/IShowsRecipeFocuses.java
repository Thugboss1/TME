// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import javax.annotation.Nullable;

public interface IShowsRecipeFocuses
{
    @Nullable
    IClickedIngredient<?> getIngredientUnderMouse(final int p0, final int p1);
    
    boolean canSetFocusWithMouse();
}
