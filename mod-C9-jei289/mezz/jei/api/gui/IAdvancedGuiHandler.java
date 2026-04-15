// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.gui;

import javax.annotation.Nullable;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;

public interface IAdvancedGuiHandler<T extends GuiContainer>
{
    Class<T> getGuiContainerClass();
    
    @Nullable
    default List<Rectangle> getGuiExtraAreas(final T guiContainer) {
        return null;
    }
    
    @Nullable
    default Object getIngredientUnderMouse(final T guiContainer, final int mouseX, final int mouseY) {
        return null;
    }
}
