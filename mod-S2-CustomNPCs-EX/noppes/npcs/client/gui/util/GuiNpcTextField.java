// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;

public class GuiNpcTextField extends GuiTextField
{
    public boolean enabled;
    public boolean inMenu;
    public boolean numbersOnly;
    private ITextfieldListener listener;
    public int min;
    public int max;
    public int def;
    private static GuiNpcTextField activeTextfield;
    public boolean canEdit;
    private final int[] allowedSpecialChars;
    
    public GuiNpcTextField(final int id, final GuiScreen parent, final FontRenderer fontRenderer, final int i, final int j, final int k, final int l, final String s) {
        super(id, fontRenderer, i, j, k, l);
        this.enabled = true;
        this.inMenu = true;
        this.numbersOnly = false;
        this.min = 0;
        this.max = Integer.MAX_VALUE;
        this.def = 0;
        this.canEdit = true;
        this.allowedSpecialChars = new int[] { 14, 211, 203, 205 };
        this.func_146203_f(500);
        this.func_146180_a((s == null) ? "" : s);
        if (parent instanceof ITextfieldListener) {
            this.listener = (ITextfieldListener)parent;
        }
    }
    
    public static boolean isActive() {
        return GuiNpcTextField.activeTextfield != null;
    }
    
    public GuiNpcTextField(final int id, final GuiScreen parent, final int i, final int j, final int k, final int l, final String s) {
        this(id, parent, Minecraft.func_71410_x().field_71466_p, i, j, k, l, s);
    }
    
    private boolean charAllowed(final char c, final int i) {
        if (!this.numbersOnly || Character.isDigit(c) || (c == '-' && this.func_146179_b().length() == 0)) {
            return true;
        }
        for (final int j : this.allowedSpecialChars) {
            if (j == i) {
                return true;
            }
        }
        return false;
    }
    
    public boolean func_146201_a(final char c, final int i) {
        return this.charAllowed(c, i) && this.canEdit && super.func_146201_a(c, i);
    }
    
    public boolean isEmpty() {
        return this.func_146179_b().trim().length() == 0;
    }
    
    public int getInteger() {
        return Integer.parseInt(this.func_146179_b());
    }
    
    public boolean isInteger() {
        try {
            Integer.parseInt(this.func_146179_b());
            return true;
        }
        catch (final NumberFormatException e) {
            return false;
        }
    }
    
    public boolean func_146192_a(final int i, final int j, final int k) {
        if (!this.canEdit) {
            return false;
        }
        final boolean wasFocused = this.func_146206_l();
        final boolean clicked = super.func_146192_a(i, j, k);
        if (wasFocused != this.func_146206_l() && wasFocused) {
            this.unFocused();
        }
        if (this.func_146206_l()) {
            GuiNpcTextField.activeTextfield = this;
        }
        return clicked;
    }
    
    public void unFocused() {
        if (this.numbersOnly) {
            if (this.isEmpty() || !this.isInteger()) {
                this.func_146180_a(this.def + "");
            }
            else if (this.getInteger() < this.min) {
                this.func_146180_a(this.min + "");
            }
            else if (this.getInteger() > this.max) {
                this.func_146180_a(this.max + "");
            }
        }
        if (this.listener != null) {
            this.listener.unFocused(this);
        }
        if (this == GuiNpcTextField.activeTextfield) {
            GuiNpcTextField.activeTextfield = null;
        }
    }
    
    public void func_146194_f() {
        if (this.enabled) {
            super.func_146194_f();
        }
    }
    
    public void setMinMaxDefault(final int i, final int j, final int k) {
        this.min = i;
        this.max = j;
        this.def = k;
    }
    
    public static void unfocus() {
        final GuiNpcTextField prev = GuiNpcTextField.activeTextfield;
        GuiNpcTextField.activeTextfield = null;
        if (prev != null) {
            prev.unFocused();
        }
    }
    
    public void drawTextBox(final int mousX, final int mousY) {
        this.func_146194_f();
    }
    
    public GuiNpcTextField setNumbersOnly() {
        this.numbersOnly = true;
        return this;
    }
    
    static {
        GuiNpcTextField.activeTextfield = null;
    }
}
