// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiButton;

public class GuiNpcButton extends GuiButton
{
    protected String[] display;
    private int displayValue;
    public int field_146127_k;
    
    public GuiNpcButton(final int i, final int j, final int k, final String s) {
        super(i, j, k, I18n.func_74838_a(s));
        this.displayValue = 0;
        this.field_146127_k = i;
    }
    
    public GuiNpcButton(final int i, final int j, final int k, final String[] display, final int val) {
        this(i, j, k, display[val]);
        this.display = display;
        this.displayValue = val;
    }
    
    public GuiNpcButton(final int i, final int j, final int k, final int l, final int m, final String string) {
        super(i, j, k, l, m, I18n.func_74838_a(string));
        this.displayValue = 0;
        this.field_146127_k = i;
    }
    
    public GuiNpcButton(final int i, final int j, final int k, final int l, final int m, final String string, final boolean enabled) {
        this(i, j, k, l, m, string);
        this.field_146124_l = enabled;
    }
    
    public GuiNpcButton(final int i, final int j, final int k, final int l, final int m, final String[] display, final int val) {
        this(i, j, k, l, m, (display.length == 0) ? "" : display[val % display.length]);
        this.display = display;
        this.displayValue = ((display.length == 0) ? 0 : (val % display.length));
    }
    
    public GuiNpcButton(final int i, final int j, final int k, final int l, final int m, final int val, final String... display) {
        this(i, j, k, l, m, (display.length == 0) ? "" : display[val % display.length]);
        this.display = display;
        this.displayValue = ((display.length == 0) ? 0 : (val % display.length));
    }
    
    public void setDisplayText(final String text) {
        this.field_146126_j = I18n.func_74838_a(text);
    }
    
    public int getValue() {
        return this.displayValue;
    }
    
    public void setEnabled(final boolean bo) {
        this.field_146124_l = bo;
    }
    
    public void setVisible(final boolean b) {
        this.field_146125_m = b;
    }
    
    public boolean getVisible() {
        return this.field_146125_m;
    }
    
    public void setDisplay(final int value) {
        this.displayValue = value;
        this.setDisplayText(this.display[value]);
    }
    
    public void setTextColor(final int color) {
        this.packedFGColour = color;
    }
    
    public boolean func_146116_c(final Minecraft minecraft, final int i, final int j) {
        final boolean bo = super.func_146116_c(minecraft, i, j);
        if (bo && this.display != null && this.display.length != 0) {
            this.displayValue = (this.displayValue + 1) % this.display.length;
            this.setDisplayText(this.display[this.displayValue]);
        }
        return bo;
    }
    
    public int getWidth() {
        return this.field_146120_f;
    }
    
    public boolean contains(final int x, final int y) {
        return x >= this.field_146128_h && y >= this.field_146129_i && x < this.field_146128_h + this.field_146120_f && y < this.field_146129_i + this.field_146121_g;
    }
}
