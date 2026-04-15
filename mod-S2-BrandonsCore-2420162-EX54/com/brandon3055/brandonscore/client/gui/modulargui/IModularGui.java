// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui;

import java.awt.Rectangle;
import java.util.List;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import org.apache.commons.lang3.NotImplementedException;
import com.brandon3055.brandonscore.api.IJEIClearance;
import com.brandon3055.brandonscore.client.gui.modulargui.lib.IMouseOver;
import net.minecraft.client.gui.GuiScreen;

public interface IModularGui<T extends GuiScreen> extends IMouseOver, IJEIClearance
{
    void addElements(final GuiElementManager p0);
    
    T getScreen();
    
    int xSize();
    
    int ySize();
    
    default void setUISize(final int xSize, final int ySize) {
        throw new NotImplementedException("setUISize has not been implemented in " + this.getClass().getName());
    }
    
    int guiLeft();
    
    int guiTop();
    
    GuiElementManager getManager();
    
    void setZLevel(final int p0);
    
    int getZLevel();
    
    default MGuiElementBase addElement(final MGuiElementBase element) {
        return this.getManager().add(element);
    }
    
    default boolean isMouseOver(final int mouseX, final int mouseY) {
        return GuiHelper.isInRect(this.guiLeft(), this.guiTop(), this.xSize(), this.ySize(), mouseX, mouseY);
    }
    
    default List<Rectangle> getGuiExtraAreas() {
        return this.getManager().getJeiExclusions();
    }
}
