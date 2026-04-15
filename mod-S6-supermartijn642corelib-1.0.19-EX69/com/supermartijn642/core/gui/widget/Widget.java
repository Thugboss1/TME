// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui.widget;

import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.ChatType;
import net.minecraft.client.gui.chat.NarratorChatListener;

public abstract class Widget
{
    public int x;
    public int y;
    public int width;
    public int height;
    public boolean active;
    public boolean hovered;
    public boolean wasHovered;
    protected long nextNarration;
    public float blitOffset;
    
    public Widget(final int x, final int y, final int width, final int height) {
        this.active = true;
        this.hovered = false;
        this.wasHovered = false;
        this.nextNarration = Long.MAX_VALUE;
        this.blitOffset = 0.0f;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public void narrate() {
        if (this.wasHovered != this.hovered) {
            this.nextNarration = (this.hovered ? (System.currentTimeMillis() + 750L) : Long.MAX_VALUE);
        }
        if (this.active && this.hovered && System.currentTimeMillis() > this.nextNarration) {
            final ITextComponent message = this.getNarrationMessage();
            if (message != null) {
                NarratorChatListener.field_193643_a.func_192576_a(ChatType.GAME_INFO, message);
                this.nextNarration = Long.MAX_VALUE;
            }
        }
    }
    
    protected abstract ITextComponent getNarrationMessage();
    
    public void setActive(final boolean active) {
        this.active = active;
    }
    
    public abstract void render(final int p0, final int p1, final float p2);
    
    public boolean isHovered() {
        return this.hovered;
    }
    
    public void mouseClicked(final int mouseX, final int mouseY, final int button) {
    }
    
    public void mouseReleased(final int mouseX, final int mouseY, final int button) {
    }
    
    public void mouseScrolled(final int mouseX, final int mouseY, final double scroll) {
    }
    
    public void keyPressed(final int keyCode) {
    }
    
    public void keyReleased(final int keyCode) {
    }
    
    public void charTyped(final char c) {
    }
}
