// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.layout;

import codechicken.nei.widget.Button;
import codechicken.nei.VisibilityData;
import net.minecraft.client.gui.inventory.GuiContainer;

public abstract class LayoutStyle
{
    public abstract void init();
    
    public abstract void reset();
    
    public abstract void layout(final GuiContainer p0, final VisibilityData p1);
    
    public abstract String getName();
    
    public void drawBackground(final GuiContainer gui) {
    }
    
    public abstract void drawButton(final Button p0, final int p1, final int p2);
    
    public abstract void drawSubsetTag(final String p0, final int p1, final int p2, final int p3, final int p4, final int p5, final boolean p6);
}
