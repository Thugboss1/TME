// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import java.util.Collections;
import java.awt.Rectangle;
import java.util.Collection;

public interface IGlobalGuiHandler
{
    default Collection<Rectangle> getGuiExtraAreas() {
        return (Collection<Rectangle>)Collections.emptyList();
    }
    
    @Nullable
    default Object getIngredientUnderMouse(final int mouseX, final int mouseY) {
        return null;
    }
}
