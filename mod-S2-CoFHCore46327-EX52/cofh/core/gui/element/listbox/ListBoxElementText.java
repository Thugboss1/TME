// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element.listbox;

import cofh.core.gui.element.ElementListBox;
import net.minecraft.client.Minecraft;

public class ListBoxElementText implements IListBoxElement
{
    private final String text;
    
    public ListBoxElementText(final String text) {
        this.text = text;
    }
    
    @Override
    public Object getValue() {
        return this.text;
    }
    
    @Override
    public int getHeight() {
        return 10;
    }
    
    @Override
    public int getWidth() {
        return Minecraft.func_71410_x().field_71466_p.func_78256_a(this.text);
    }
    
    @Override
    public void draw(final ElementListBox listBox, final int x, final int y, final int backColor, final int textColor) {
        listBox.getFontRenderer().func_175063_a(this.text, (float)x, (float)y, textColor);
    }
}
