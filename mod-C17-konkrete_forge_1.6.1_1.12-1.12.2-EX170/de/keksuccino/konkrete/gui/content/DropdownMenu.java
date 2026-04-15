// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.gui.GuiButton;
import java.util.Iterator;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.List;

public class DropdownMenu implements IMenu
{
    private int width;
    private int height;
    private int x;
    private int y;
    private List<AdvancedButton> content;
    private AdvancedButton dropdown;
    private boolean opened;
    private boolean hovered;
    private boolean autoclose;
    private int space;
    
    public DropdownMenu(final String label, final int width, final int height, final int x, final int y, final int space) {
        this.content = new ArrayList<AdvancedButton>();
        this.opened = false;
        this.hovered = false;
        this.autoclose = false;
        this.width = width;
        this.height = height;
        this.x = x;
        this.y = y;
        this.space = space;
        this.dropdown = new AdvancedButton(0, 0, 0, 0, label, true, press -> this.toggleMenu());
    }
    
    public void render(final int mouseX, final int mouseY) {
        final float ticks = Minecraft.func_71410_x().func_184121_ak();
        this.updateHovered(mouseX, mouseY);
        this.dropdown.field_146121_g = this.height;
        this.dropdown.field_146120_f = this.width;
        this.dropdown.field_146128_h = this.x;
        this.dropdown.field_146129_i = this.y;
        this.dropdown.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, ticks);
        int stackedHeight = this.height + this.space;
        if (this.opened) {
            for (final AdvancedButton b : this.content) {
                b.setHandleClick(true);
                b.field_146120_f = this.width;
                b.field_146128_h = this.x;
                b.field_146129_i = this.y + stackedHeight;
                b.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, ticks);
                stackedHeight += b.field_146121_g + this.space;
            }
        }
        if (this.autoclose && !this.isHovered() && (MouseInput.isLeftMouseDown() || MouseInput.isRightMouseDown())) {
            this.opened = false;
        }
    }
    
    private void updateHovered(final int mouseX, final int mouseY) {
        if (mouseX >= this.dropdown.field_146128_h && mouseX <= this.dropdown.field_146128_h + this.dropdown.field_146120_f && mouseY >= this.dropdown.field_146129_i && mouseY <= this.dropdown.field_146129_i + this.dropdown.field_146121_g) {
            this.hovered = true;
            return;
        }
        for (final AdvancedButton b : this.content) {
            if (mouseX >= b.field_146128_h && mouseX <= b.field_146128_h + b.field_146120_f && mouseY >= b.field_146129_i && mouseY <= b.field_146129_i + b.field_146121_g) {
                this.hovered = true;
                return;
            }
        }
        this.hovered = false;
    }
    
    public boolean isHovered() {
        return this.isOpen() && this.hovered;
    }
    
    @Override
    public void setUseable(final boolean b) {
        this.dropdown.setUseable(b);
        for (final AdvancedButton bt : this.content) {
            bt.setUseable(b);
        }
        if (!b) {
            this.opened = false;
        }
    }
    
    @Override
    public boolean isUseable() {
        return this.dropdown != null && this.dropdown.isUseable();
    }
    
    public void setAutoclose(final boolean b) {
        this.autoclose = b;
    }
    
    @Override
    public boolean isOpen() {
        return this.opened;
    }
    
    public void openMenu() {
        this.opened = true;
    }
    
    @Override
    public void closeMenu() {
        this.opened = false;
    }
    
    private void toggleMenu() {
        if (this.opened) {
            this.opened = false;
        }
        else {
            this.opened = true;
        }
    }
    
    public void addContent(final AdvancedButton button) {
        this.content.add(button);
    }
    
    public void setLabel(final String text) {
        this.dropdown.field_146126_j = text;
    }
    
    public AdvancedButton getDropdownParent() {
        return this.dropdown;
    }
}
