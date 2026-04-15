// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.widget;

import codechicken.lib.gui.GuiDraw;

public class Label extends Widget
{
    boolean centered;
    int colour;
    public String text;
    
    public Label(final String s, final boolean center, final int color) {
        this.text = s;
        this.centered = center;
        this.colour = color;
    }
    
    public Label(final String s, final boolean center) {
        this(s, center, -1);
    }
    
    @Override
    public void draw(final int mousex, final int mousey) {
        if (this.centered) {
            GuiDraw.drawStringC(this.text, this.x, this.y, this.colour);
        }
        else {
            GuiDraw.drawString(this.text, this.x, this.y, this.colour);
        }
    }
}
