// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.entry;

import java.util.Iterator;
import net.minecraft.client.audio.SoundHandler;
import java.util.function.Consumer;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.widget.AdvancedButton;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollarea.ScrollArea;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.UIBase;

public abstract class ScrollAreaEntry extends UIBase
{
    public ScrollArea parent;
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    public AdvancedButton buttonBase;
    protected Color backgroundColorIdle;
    protected Color backgroundColorHover;
    protected boolean focusable;
    protected boolean focused;
    protected boolean playClickSound;
    public boolean unfocusOtherEntriesOnFocus;
    public boolean focusOnClick;
    public int index;
    
    public ScrollAreaEntry(final ScrollArea parent, final int width, final int height) {
        this.backgroundColorIdle = ScrollAreaEntry.AREA_BACKGROUND_COLOR;
        this.backgroundColorHover = ScrollAreaEntry.ENTRY_COLOR_FOCUSED;
        this.focusable = true;
        this.focused = false;
        this.playClickSound = true;
        this.unfocusOtherEntriesOnFocus = true;
        this.focusOnClick = true;
        this.index = 0;
        this.parent = parent;
        this.width = width;
        this.height = height;
        this.buttonBase = new AdvancedButton(0, 0, 0, 0, "", true, button -> {
            if (this.focusOnClick) {
                this.setFocused(true);
            }
            this.onClick(this);
            return;
        }) {
            @Override
            public void playDownSound(final SoundHandler p_93665_) {
                if (ScrollAreaEntry.this.playClickSound) {
                    super.playDownSound(p_93665_);
                }
            }
            
            @Override
            public void render(final int p_93658_, final int p_93659_, final float p_93660_) {
                if (ScrollAreaEntry.this.parent.isMouseInteractingWithGrabbers() || !ScrollAreaEntry.this.parent.isMouseInsideArea()) {
                    this.field_146123_n = false;
                }
                super.render(p_93658_, p_93659_, p_93660_);
            }
            
            @Override
            public boolean isHovered() {
                return !ScrollAreaEntry.this.parent.isMouseInteractingWithGrabbers() && ScrollAreaEntry.this.parent.isMouseInsideArea() && super.isHovered();
            }
            
            @Override
            public void onClick(final double p_93371_, final double p_93372_) {
                if (ScrollAreaEntry.this.parent.isMouseInteractingWithGrabbers() || !ScrollAreaEntry.this.parent.isMouseInsideArea()) {
                    return;
                }
                super.onClick(p_93371_, p_93372_);
            }
        };
        this.updateEntry();
    }
    
    public void render(final int mouseX, final int mouseY, final float partial) {
        this.updateEntry();
        this.buttonBase.render(mouseX, mouseY, partial);
    }
    
    public abstract void onClick(final ScrollAreaEntry p0);
    
    public void updateEntry() {
        this.buttonBase.setX(this.x);
        this.buttonBase.setY(this.y);
        this.buttonBase.func_175211_a(this.width);
        this.buttonBase.setHeight(this.height);
        if (!this.isFocused()) {
            this.buttonBase.setBackgroundColor(this.backgroundColorIdle, this.backgroundColorHover, this.backgroundColorIdle, this.backgroundColorHover, 1);
        }
        else {
            this.buttonBase.setBackgroundColor(this.backgroundColorHover, this.backgroundColorHover, this.backgroundColorHover, this.backgroundColorHover, 1);
        }
    }
    
    public void setX(final int x) {
        this.x = x;
        this.updateEntry();
    }
    
    public int getX() {
        return this.x;
    }
    
    public void setY(final int y) {
        this.y = y;
        this.updateEntry();
    }
    
    public int getY() {
        return this.y;
    }
    
    public void setWidth(final int width) {
        this.width = width;
        this.updateEntry();
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public void setHeight(final int height) {
        this.height = height;
        this.updateEntry();
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public boolean isFocused() {
        return this.focusable && this.focused;
    }
    
    public void setFocused(final boolean focused) {
        if (this.focusable) {
            this.focused = focused;
            this.updateEntry();
            if (focused && this.unfocusOtherEntriesOnFocus) {
                for (final ScrollAreaEntry e : this.parent.getEntries()) {
                    if (e != this) {
                        e.setFocused(false);
                    }
                }
            }
        }
    }
    
    public boolean isFocusable() {
        return this.focusable;
    }
    
    public void setFocusable(final boolean focusable) {
        if (!(this.focusable = focusable)) {
            this.focused = false;
        }
    }
    
    public void setPlayClickSound(final boolean playClickSound) {
        this.playClickSound = playClickSound;
    }
    
    public boolean isPlayClickSound() {
        return this.playClickSound;
    }
    
    public Color getBackgroundColorIdle() {
        return this.backgroundColorIdle;
    }
    
    public void setBackgroundColorIdle(final Color backgroundColorIdle) {
        this.backgroundColorIdle = backgroundColorIdle;
        this.updateEntry();
    }
    
    public Color getBackgroundColorHover() {
        return this.backgroundColorHover;
    }
    
    public void setBackgroundColorHover(final Color backgroundColorHover) {
        this.backgroundColorHover = backgroundColorHover;
        this.updateEntry();
    }
    
    public void setTooltip(final String... tooltipLines) {
        this.buttonBase.setDescription(tooltipLines);
    }
}
