// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.gui.content.scrollarea;

import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.Gui;

public abstract class ScrollAreaEntry extends Gui
{
    public int x;
    public int y;
    public final ScrollArea parent;
    
    public ScrollAreaEntry(final ScrollArea parent) {
        this.x = 0;
        this.y = 0;
        this.parent = parent;
    }
    
    public abstract void renderEntry();
    
    public void render() {
        if (this.isVisible()) {
            this.renderEntry();
        }
    }
    
    public abstract int getHeight();
    
    public int getWidth() {
        return this.parent.width;
    }
    
    public boolean isHovered() {
        final int mx = MouseInput.getMouseX();
        final int my = MouseInput.getMouseY();
        return this.x <= mx && this.y <= my && this.x + this.parent.width >= mx && this.y + this.getHeight() >= my;
    }
    
    public boolean isVisible() {
        return this.parent.y < this.y + this.getHeight() && this.parent.y + this.parent.height > this.y;
    }
}
