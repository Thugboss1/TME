// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.client.gui.component;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import appeng.client.gui.widgets.MEGuiTextField;
import io.github.phantamanta44.threng.util.ISearchHost;
import net.minecraft.client.gui.GuiPageButtonList;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;

public class GuiComponentSearchBar extends GuiComponent implements GuiPageButtonList.GuiResponder
{
    private final ISearchHost searchHost;
    private final MEGuiTextField textField;
    
    public GuiComponentSearchBar(final int x, final int y, final int width, final int height, final ISearchHost searchHost) {
        super(x, y, width, height);
        this.searchHost = searchHost;
        (this.textField = new MEGuiTextField(Minecraft.func_71410_x().field_71466_p, x, y, width, height)).func_146185_a(false);
        this.textField.func_146203_f(25);
        this.textField.func_146193_g(16777215);
        this.textField.func_175207_a((GuiPageButtonList.GuiResponder)this);
    }
    
    public void render(final float partialTicks, final int mX, final int mY, final boolean mouseOver) {
        this.textField.func_146194_f();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        if (mouseOver) {
            if (button == 1) {
                this.textField.func_146180_a("");
                this.searchHost.setSearchQuery(null);
            }
            else {
                this.textField.func_146192_a(mX, mY, button);
            }
            return true;
        }
        return false;
    }
    
    public boolean onKeyPress(final int keyCode, final char typed) {
        if (keyCode == 15 && !this.textField.func_146206_l()) {
            this.textField.func_146195_b(true);
            return true;
        }
        return this.textField.func_146201_a(typed, keyCode);
    }
    
    public void func_175321_a(final int id, final boolean value) {
    }
    
    public void func_175320_a(final int id, final float value) {
    }
    
    public void func_175319_a(final int id, String value) {
        value = value.trim().toLowerCase();
        this.searchHost.setSearchQuery(value.isEmpty() ? null : value);
    }
}
