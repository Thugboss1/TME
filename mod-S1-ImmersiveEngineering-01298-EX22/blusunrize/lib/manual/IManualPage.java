// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.lib.manual;

import net.minecraft.item.ItemStack;
import net.minecraft.client.gui.GuiButton;
import java.util.List;
import blusunrize.lib.manual.gui.GuiManual;

public interface IManualPage
{
    ManualInstance getManualHelper();
    
    void initPage(final GuiManual p0, final int p1, final int p2, final List<GuiButton> p3);
    
    void renderPage(final GuiManual p0, final int p1, final int p2, final int p3, final int p4);
    
    void buttonPressed(final GuiManual p0, final GuiButton p1);
    
    void mouseDragged(final int p0, final int p1, final int p2, final int p3, final int p4, final int p5, final int p6, final int p7, final int p8);
    
    boolean listForSearch(final String p0);
    
    void recalculateCraftingRecipes();
    
    default ItemStack[] getProvidedRecipes() {
        return new ItemStack[0];
    }
    
    default ItemStack getHighlightedStack() {
        return ItemStack.field_190927_a;
    }
}
