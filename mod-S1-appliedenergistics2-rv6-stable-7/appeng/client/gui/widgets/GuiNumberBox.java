// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.widgets;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiTextField;

public class GuiNumberBox extends GuiTextField
{
    private final Class type;
    
    public GuiNumberBox(final FontRenderer fontRenderer, final int x, final int y, final int width, final int height, final Class type) {
        super(0, fontRenderer, x, y, width, height);
        this.type = type;
    }
    
    public void func_146191_b(final String selectedText) {
        final String original = this.func_146179_b();
        super.func_146191_b(selectedText);
        try {
            if (this.type == Integer.TYPE || this.type == Integer.class) {
                Integer.parseInt(this.func_146179_b());
            }
            else if (this.type == Long.TYPE || this.type == Long.class) {
                Long.parseLong(this.func_146179_b());
            }
            else if (this.type == Double.TYPE || this.type == Double.class) {
                Double.parseDouble(this.func_146179_b());
            }
        }
        catch (final NumberFormatException e) {
            this.func_146180_a(original);
        }
    }
}
