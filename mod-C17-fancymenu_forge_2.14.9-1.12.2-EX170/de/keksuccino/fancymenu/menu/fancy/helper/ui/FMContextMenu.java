// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import de.keksuccino.konkrete.rendering.RenderUtils;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.konkrete.gui.content.ContextMenu;

public class FMContextMenu extends ContextMenu
{
    protected boolean resetParentButtonOnClose;
    protected int cachedScreenWidth;
    protected int cachedScreenHeight;
    protected List<Integer> separators;
    
    public FMContextMenu() {
        super(20, 20, 0);
        this.resetParentButtonOnClose = false;
        this.cachedScreenWidth = 0;
        this.cachedScreenHeight = 0;
        this.separators = new ArrayList<Integer>();
    }
    
    public void addContent(final AdvancedButton button) {
        super.addContent(button);
        final Color c = new Color(0, 0, 0, 0);
        button.setBackgroundColor(UIBase.getButtonIdleColor(), UIBase.getButtonHoverColor(), c, c, 0);
        button.ignoreBlockedInput = true;
        button.ignoreLeftMouseDownClickBlock = true;
    }
    
    public void addSeparator() {
        final int i = this.content.size();
        if (!this.separators.contains(i)) {
            this.separators.add(i);
        }
    }
    
    public void openMenuAt(final int x, final int y, int screenWidth, int screenHeight) {
        for (final AdvancedButton b : this.content) {
            b.setLabelShadow(false);
        }
        this.cachedScreenWidth = screenWidth;
        this.cachedScreenHeight = screenHeight;
        if (this.parent != null && this.parent instanceof FMContextMenu) {
            screenWidth = ((FMContextMenu)this.parent).cachedScreenWidth;
            screenHeight = ((FMContextMenu)this.parent).cachedScreenHeight;
        }
        int i = 20;
        for (final AdvancedButton b2 : this.content) {
            int sw = Minecraft.func_71410_x().field_71466_p.func_78256_a(b2.field_146126_j) + 12;
            if (b2.field_146120_f > sw) {
                sw = b2.field_146120_f;
            }
            if (sw > i) {
                i = sw;
            }
        }
        this.width = i;
        super.openMenuAt(x, y, screenWidth, screenHeight);
    }
    
    public void render(final int mouseX, final int mouseY, int screenWidth, int screenHeight) {
        if (this.parent != null && this.parent instanceof FMContextMenu) {
            screenWidth = ((FMContextMenu)this.parent).cachedScreenWidth;
            screenHeight = ((FMContextMenu)this.parent).cachedScreenHeight;
        }
        super.render(mouseX, mouseY, screenWidth, screenHeight);
        if (this.opened) {
            if (this.alwaysOnTop) {
                RenderUtils.setZLevelPre(400);
                this.renderBorder();
                this.renderSeparators();
                RenderUtils.setZLevelPost();
            }
            else {
                this.renderBorder();
                this.renderSeparators();
            }
        }
        else if (this.resetParentButtonOnClose) {
            this.parentButton = null;
        }
    }
    
    protected void renderSeparators() {
        if (!this.content.isEmpty()) {
            for (final Integer i : this.separators) {
                if (this.content.size() >= i + 1) {
                    final AdvancedButton b = this.content.get(i);
                    final Color c = new Color(UIBase.getButtonBorderIdleColor().getRed(), UIBase.getButtonBorderIdleColor().getGreen(), UIBase.getButtonBorderIdleColor().getBlue(), 100);
                    UIBase.func_73734_a(b.field_146128_h, b.field_146129_i, b.field_146128_h + this.width, b.field_146129_i + 1, c.getRGB());
                }
            }
        }
    }
    
    protected void renderBorder() {
        if (!this.content.isEmpty()) {
            final AdvancedButton b = this.content.get(0);
            UIBase.func_73734_a(b.field_146128_h, b.field_146129_i, b.field_146128_h + this.width, b.field_146129_i + 1, UIBase.getButtonBorderIdleColor().getRGB());
            UIBase.func_73734_a(b.field_146128_h, b.field_146129_i + 1, b.field_146128_h + 1, b.field_146129_i + this.lastHeight, UIBase.getButtonBorderIdleColor().getRGB());
            UIBase.func_73734_a(b.field_146128_h + 1, b.field_146129_i + this.lastHeight - 1, b.field_146128_h + this.width, b.field_146129_i + this.lastHeight, UIBase.getButtonBorderIdleColor().getRGB());
            UIBase.func_73734_a(b.field_146128_h + this.width - 1, b.field_146129_i + 1, b.field_146128_h + this.width, b.field_146129_i + this.lastHeight - 1, UIBase.getButtonBorderIdleColor().getRGB());
        }
    }
    
    public List<AdvancedButton> getContent() {
        return this.content;
    }
    
    public void resetParentButtonOnClose(final boolean reset) {
        this.resetParentButtonOnClose = reset;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public boolean isHovered() {
        for (final ContextMenu c : this.children) {
            if (c.isHovered()) {
                return true;
            }
        }
        return super.isHovered();
    }
}
