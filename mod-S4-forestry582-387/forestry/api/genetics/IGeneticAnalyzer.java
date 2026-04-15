// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.client.gui.GuiScreen;
import forestry.api.gui.IGuiElement;

public interface IGeneticAnalyzer extends IGuiElement
{
    IGeneticAnalyzerProvider getProvider();
    
    boolean isVisible();
    
    void setVisible(final boolean p0);
    
    void init();
    
    void update();
    
    void drawTooltip(final GuiScreen p0, final int p1, final int p2);
    
    IGuiElement getItemElement();
    
    void updateSelected();
    
    void setSelectedSlot(final int p0);
    
    int getSelected();
}
