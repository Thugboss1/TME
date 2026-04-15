// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.plugins.jei;

import net.minecraft.client.gui.inventory.GuiContainer;
import javax.annotation.Nullable;
import cofh.core.util.Rectangle4i;
import java.util.Iterator;
import cofh.core.gui.element.tab.TabBase;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.List;
import cofh.core.gui.GuiContainerCore;
import mezz.jei.api.gui.IAdvancedGuiHandler;

public class SlotMover implements IAdvancedGuiHandler<GuiContainerCore>
{
    public Class<GuiContainerCore> getGuiContainerClass() {
        return GuiContainerCore.class;
    }
    
    public List<Rectangle> getGuiExtraAreas(final GuiContainerCore guiContainer) {
        final List<Rectangle> tabBoxes = new ArrayList<Rectangle>();
        for (final TabBase tab : guiContainer.tabs) {
            final Rectangle4i rect = tab.getBounds();
            tabBoxes.add(new Rectangle(rect.x, rect.y, rect.w, rect.h));
        }
        return tabBoxes;
    }
    
    @Nullable
    public Object getIngredientUnderMouse(final GuiContainerCore guiContainer, final int mouseX, final int mouseY) {
        return null;
    }
}
