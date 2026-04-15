// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.thaumicjei.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.List;
import thaumcraft.client.gui.GuiResearchTable;
import mezz.jei.api.gui.IAdvancedGuiHandler;

public class ResearchTableAdvancedGuiHandler implements IAdvancedGuiHandler<GuiResearchTable>
{
    public Class<GuiResearchTable> getGuiContainerClass() {
        return GuiResearchTable.class;
    }
    
    @Nullable
    public List<Rectangle> getGuiExtraAreas(final GuiResearchTable guiContainer) {
        final List<Rectangle> rectangles = new ArrayList<Rectangle>();
        if (guiContainer.tempCatTotals.size() > 0) {
            rectangles.add(new Rectangle(guiContainer.getXSize() + guiContainer.getGuiLeft(), guiContainer.getGuiTop(), 64, 30 + 16 * guiContainer.tempCatTotals.size()));
        }
        if (guiContainer.cardChoices.size() == 3) {
            rectangles.add(new Rectangle(guiContainer.getXSize() + guiContainer.getGuiLeft(), guiContainer.getGuiTop(), 64, guiContainer.getYSize() - 75));
        }
        return rectangles;
    }
    
    @Nullable
    public Object getIngredientUnderMouse(final GuiResearchTable guiContainer, final int mouseX, final int mouseY) {
        return null;
    }
}
