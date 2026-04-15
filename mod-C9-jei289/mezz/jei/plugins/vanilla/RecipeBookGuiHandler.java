// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla;

import java.util.Iterator;
import net.minecraft.client.gui.recipebook.GuiRecipeBook;
import java.util.Collections;
import net.minecraft.client.gui.recipebook.GuiButtonRecipeTab;
import java.util.ArrayList;
import java.awt.Rectangle;
import java.util.List;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import net.minecraft.client.gui.recipebook.IRecipeShownListener;
import net.minecraft.client.gui.inventory.GuiContainer;

class RecipeBookGuiHandler<T extends GuiContainer & IRecipeShownListener> implements IAdvancedGuiHandler<T>
{
    private final Class<T> guiContainerClass;
    
    public RecipeBookGuiHandler(final Class<T> guiContainerClass) {
        this.guiContainerClass = guiContainerClass;
    }
    
    @Override
    public Class<T> getGuiContainerClass() {
        return this.guiContainerClass;
    }
    
    @Override
    public List<Rectangle> getGuiExtraAreas(final T guiContainer) {
        final GuiRecipeBook guiRecipeBook = guiContainer.func_194310_f();
        if (guiRecipeBook.func_191878_b()) {
            final List<Rectangle> areas = new ArrayList<Rectangle>();
            final int i = (guiRecipeBook.field_191904_o - 147) / 2 - guiRecipeBook.field_191903_n;
            final int j = (guiRecipeBook.field_191905_p - 166) / 2;
            areas.add(new Rectangle(i, j, 147, 166));
            for (final GuiButtonRecipeTab tab : guiRecipeBook.field_193018_j) {
                if (tab.field_146125_m) {
                    areas.add(new Rectangle(tab.field_146128_h, tab.field_146129_i, tab.field_146120_f, tab.field_146121_g));
                }
            }
            return areas;
        }
        return Collections.emptyList();
    }
}
