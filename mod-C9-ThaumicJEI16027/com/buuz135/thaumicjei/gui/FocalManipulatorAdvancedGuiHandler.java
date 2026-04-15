// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.List;
import thaumcraft.client.gui.GuiFocalManipulator;
import mezz.jei.api.gui.IAdvancedGuiHandler;

public class FocalManipulatorAdvancedGuiHandler implements IAdvancedGuiHandler<GuiFocalManipulator>
{
    public Class<GuiFocalManipulator> getGuiContainerClass() {
        return GuiFocalManipulator.class;
    }
    
    @Nullable
    public List<Rectangle> getGuiExtraAreas(final GuiFocalManipulator guiContainer) {
        final List<Rectangle> rectangles = new ArrayList<Rectangle>();
        rectangles.add(new Rectangle(guiContainer.getXSize() + guiContainer.getGuiLeft(), guiContainer.getGuiTop(), 130, guiContainer.getYSize()));
        return rectangles;
    }
    
    @Nullable
    public Object getIngredientUnderMouse(final GuiFocalManipulator guiContainer, final int mouseX, final int mouseY) {
        return null;
    }
}
