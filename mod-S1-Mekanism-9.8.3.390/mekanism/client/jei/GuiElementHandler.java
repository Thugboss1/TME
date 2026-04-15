// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei;

import mekanism.client.gui.element.GuiElement;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiContainer;
import mekanism.client.gui.GuiMekanism;
import mezz.jei.api.gui.IAdvancedGuiHandler;

public class GuiElementHandler implements IAdvancedGuiHandler
{
    public Class getGuiContainerClass() {
        return GuiMekanism.class;
    }
    
    public List<Rectangle> getGuiExtraAreas(final GuiContainer gui) {
        if (gui instanceof GuiMekanism) {
            final GuiMekanism guiMek = (GuiMekanism)gui;
            return guiMek.getGuiElements().stream().map(element -> element.getBounds(guiMek.field_147003_i, guiMek.field_147009_r).toRectangle()).collect((Collector<? super Object, ?, List<Rectangle>>)Collectors.toList());
        }
        return null;
    }
    
    public Object getIngredientUnderMouse(final GuiContainer guiContainer, final int mouseX, final int mouseY) {
        return null;
    }
}
