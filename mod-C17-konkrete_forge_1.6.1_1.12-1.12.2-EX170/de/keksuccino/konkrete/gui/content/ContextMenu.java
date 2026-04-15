// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content;

import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import de.keksuccino.konkrete.input.MouseInput;
import de.keksuccino.konkrete.rendering.RenderUtils;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.List;

public class ContextMenu implements IMenu
{
    protected int width;
    protected int buttonHeight;
    protected int x;
    protected int y;
    protected List<AdvancedButton> content;
    protected List<ContextMenu> children;
    protected ContextMenu parent;
    protected AdvancedButton parentButton;
    protected boolean opened;
    protected boolean hovered;
    protected boolean autoclose;
    protected boolean autoalignment;
    protected int space;
    protected boolean alwaysOnTop;
    protected boolean up;
    protected boolean left;
    protected int lastHeight;
    public float menuScale;
    protected boolean autocloseChilds;
    
    public ContextMenu(final int width, final int buttonHeight, final int space) {
        this.x = 0;
        this.y = 0;
        this.content = new ArrayList<AdvancedButton>();
        this.children = new ArrayList<ContextMenu>();
        this.opened = false;
        this.hovered = false;
        this.autoclose = false;
        this.autoalignment = true;
        this.alwaysOnTop = false;
        this.up = false;
        this.left = false;
        this.lastHeight = 0;
        this.menuScale = 1.0f;
        this.autocloseChilds = true;
        this.width = width;
        this.buttonHeight = buttonHeight;
        this.space = space;
    }
    
    public void render(final int mouseX, final int mouseY, final int screenWidth, final int screenHeight) {
        this.updateHovered(mouseX, mouseY);
        final float ticks = Minecraft.func_71410_x().func_184121_ak();
        int stackedHeight = 0;
        if (this.opened) {
            if (this.alwaysOnTop) {
                RenderUtils.setZLevelPre(400);
            }
            for (final AdvancedButton b : this.content) {
                b.setHandleClick(true);
                b.field_146120_f = this.getScaledWidth();
                b.field_146121_g = this.getScaledButtonHeight();
                b.labelScale = this.menuScale;
                if (this.parent != null) {
                    this.buttonHeight = this.parent.buttonHeight;
                    if (this.parent.left) {
                        this.left = true;
                        this.x = this.parent.x - this.parent.getScaledWidth() - this.getScaledWidth() - 2;
                    }
                    else {
                        this.x = this.parent.x + this.parent.getScaledWidth() + 2;
                    }
                    if (this.autoalignment && this.x + this.getScaledWidth() > screenWidth) {
                        this.x = this.parent.x - this.getScaledWidth() - 2;
                        this.left = true;
                    }
                    b.field_146128_h = this.x;
                    if (!this.autoalignment) {
                        if (this.up) {
                            b.field_146129_i = this.y + stackedHeight - this.lastHeight + this.getScaledButtonHeight() + this.space;
                        }
                        else {
                            b.field_146129_i = this.y + stackedHeight;
                        }
                    }
                    else {
                        b.field_146129_i = this.y + stackedHeight;
                    }
                }
                else {
                    if (this.left) {
                        b.field_146128_h = this.x - this.getScaledWidth();
                    }
                    else {
                        b.field_146128_h = this.x;
                    }
                    if (!this.autoalignment) {
                        if (this.up) {
                            b.field_146129_i = this.y + stackedHeight - this.lastHeight;
                        }
                        else {
                            b.field_146129_i = this.y + stackedHeight;
                        }
                    }
                    else {
                        b.field_146129_i = this.y + stackedHeight;
                    }
                }
                b.func_191745_a(Minecraft.func_71410_x(), mouseX, mouseY, ticks);
                stackedHeight += this.getScaledButtonHeight() + this.space;
            }
            for (final ContextMenu m : this.children) {
                m.render(mouseX, mouseY, screenWidth, screenHeight);
            }
            if (this.alwaysOnTop) {
                RenderUtils.setZLevelPost();
            }
            if (this.autoclose && !this.isHovered() && !this.isChildHovered() && !this.isParentButtonHovered() && (MouseInput.isLeftMouseDown() || MouseInput.isRightMouseDown()) && (this.parent == null || this.parentButton != null)) {
                this.opened = false;
            }
        }
    }
    
    public void render(final int mouseX, final int mouseY) {
        final GuiScreen c = Minecraft.func_71410_x().field_71462_r;
        if (c != null) {
            this.render(mouseX, mouseY, c.field_146294_l, c.field_146295_m);
        }
    }
    
    public int getScaledWidth() {
        return (int)(this.width * this.menuScale);
    }
    
    private int getScaledButtonHeight() {
        return (int)(this.buttonHeight * this.menuScale);
    }
    
    private boolean isChildHovered() {
        for (final ContextMenu m : this.children) {
            if (m.isOpen() && (m.isHovered() || m.isChildHovered())) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isParentButtonHovered() {
        return this.parentButton != null && this.parentButton.func_146115_a();
    }
    
    public void setParentButton(final AdvancedButton parent) {
        this.parentButton = parent;
    }
    
    public AdvancedButton getParentButton() {
        return this.parentButton;
    }
    
    private void updateHovered(final int mouseX, final int mouseY) {
        for (final AdvancedButton b : this.content) {
            if (mouseX >= b.field_146128_h && mouseX <= b.field_146128_h + b.field_146120_f && mouseY >= b.field_146129_i && mouseY <= b.field_146129_i + b.field_146121_g) {
                this.hovered = true;
                return;
            }
        }
        this.hovered = false;
    }
    
    public boolean isLeftClicked() {
        for (final AdvancedButton b : this.content) {
            if (b.func_146115_a() && MouseInput.isLeftMouseDown()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isHovered() {
        return this.isOpen() && this.hovered;
    }
    
    @Override
    public boolean isOpen() {
        return this.opened;
    }
    
    public void setAutoclose(final boolean b) {
        this.autoclose = b;
    }
    
    @Override
    public void setUseable(final boolean b) {
        for (final AdvancedButton bt : this.content) {
            bt.setUseable(b);
        }
        if (!b) {
            this.opened = false;
        }
    }
    
    @Override
    public boolean isUseable() {
        return this.content != null && !this.content.isEmpty() && this.content.get(0).isUseable();
    }
    
    public void openMenuAt(final int x, final int y, final int screenWidth, final int screenHeight) {
        if (this.parent != null) {
            this.autoalignment = this.parent.autoalignment;
            this.autocloseChilds = this.parent.autocloseChilds;
        }
        for (final ContextMenu m : this.children) {
            m.closeMenu();
            if (this.autocloseChilds) {
                m.autoclose = true;
            }
            m.menuScale = this.menuScale;
        }
        this.x = x;
        this.y = y;
        this.lastHeight = (this.getScaledButtonHeight() + this.space) * this.content.size();
        if (this.autoalignment) {
            if (this.y + this.lastHeight > screenHeight) {
                final int i = this.y + this.lastHeight - screenHeight;
                this.y -= i;
            }
            if (this.parent == null || this.parent.parent == null) {
                if (this.x + this.getScaledWidth() > screenWidth) {
                    this.left = true;
                }
                else {
                    this.left = false;
                }
            }
            else {
                this.left = this.parent.left;
            }
        }
        else if (this.parent != null) {
            this.left = this.parent.left;
            this.up = this.parent.up;
        }
        this.opened = true;
    }
    
    public void openMenuAt(final int x, final int y) {
        final GuiScreen c = Minecraft.func_71410_x().field_71462_r;
        if (c != null) {
            this.openMenuAt(x, y, c.field_146294_l, c.field_146295_m);
        }
    }
    
    @Override
    public void closeMenu() {
        this.opened = false;
        for (final ContextMenu m : this.children) {
            m.closeMenu();
        }
    }
    
    public void closeChilds() {
        for (final ContextMenu m : this.children) {
            m.closeMenu();
        }
    }
    
    public void addContent(final AdvancedButton button) {
        button.ignoreBlockedInput = true;
        this.content.add(button);
    }
    
    public void setWidth(final int width) {
        this.width = width;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getLastHeight() {
        return this.lastHeight;
    }
    
    public boolean isRenderedLeft() {
        return this.left;
    }
    
    public boolean isRenderedUp() {
        return this.up;
    }
    
    public void addChild(final ContextMenu menu) {
        if (!this.children.contains(menu)) {
            this.children.add(menu);
            menu.parent = this;
        }
    }
    
    public void removeChild(final ContextMenu menu) {
        if (this.children.contains(menu)) {
            this.children.remove(menu);
            menu.parent = null;
        }
    }
    
    public void setAutoAlignment(final boolean autoalign) {
        this.autoalignment = autoalign;
    }
    
    public void setAlignment(final boolean up, final boolean left) {
        this.up = up;
        this.left = left;
    }
    
    public void setAlwaysOnTop(final boolean b) {
        this.alwaysOnTop = b;
    }
    
    public void setButtonHeight(final int height) {
        this.buttonHeight = height;
    }
    
    public void autoCloseChilds(final boolean autoclose) {
        this.autocloseChilds = autoclose;
    }
}
