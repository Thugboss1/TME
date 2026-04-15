// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.scroll.scrollbar;

import org.apache.logging.log4j.LogManager;
import java.util.Iterator;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.RenderSystem;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import java.awt.Color;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;

public class ScrollBar extends AbstractGui
{
    private static final Logger LOGGER;
    protected final ScrollBarDirection direction;
    public int grabberWidth;
    public int grabberHeight;
    public int scrollAreaStartX;
    public int scrollAreaStartY;
    public int scrollAreaEndX;
    public int scrollAreaEndY;
    public Color idleBarColor;
    public Color hoverBarColor;
    public ResourceLocation idleBarTexture;
    public ResourceLocation hoverBarTexture;
    public boolean active;
    protected boolean allowScrollWheel;
    protected float grabberScrollSpeed;
    protected float wheelScrollSpeed;
    protected float scroll;
    protected boolean leftMouseDown;
    protected int lastGrabberX;
    protected int lastGrabberY;
    protected boolean grabbed;
    protected int grabbedAtX;
    protected int grabbedAtY;
    protected float grabbedAtScroll;
    protected volatile long lastTick;
    protected List<Consumer<ScrollBar>> scrollListeners;
    
    public ScrollBar(final ScrollBarDirection direction, final int grabberWidth, final int grabberHeight, final int scrollAreaStartX, final int scrollAreaStartY, final int scrollAreaEndX, final int scrollAreaEndY, final Color idleBarColor, final Color hoverBarColor) {
        this(direction, grabberWidth, grabberHeight, scrollAreaStartX, scrollAreaStartY, scrollAreaEndX, scrollAreaEndY);
        this.idleBarColor = idleBarColor;
        this.hoverBarColor = hoverBarColor;
    }
    
    public ScrollBar(final ScrollBarDirection direction, final int grabberWidth, final int grabberHeight, final int scrollAreaStartX, final int scrollAreaStartY, final int scrollAreaEndX, final int scrollAreaEndY, final ResourceLocation idleBarTexture, final ResourceLocation hoverBarTexture) {
        this(direction, grabberWidth, grabberHeight, scrollAreaStartX, scrollAreaStartY, scrollAreaEndX, scrollAreaEndY);
        this.idleBarTexture = idleBarTexture;
        this.hoverBarTexture = hoverBarTexture;
    }
    
    protected ScrollBar(final ScrollBarDirection direction, final int grabberWidth, final int grabberHeight, final int scrollAreaStartX, final int scrollAreaStartY, final int scrollAreaEndX, final int scrollAreaEndY) {
        this.active = true;
        this.allowScrollWheel = false;
        this.grabberScrollSpeed = 1.0f;
        this.wheelScrollSpeed = 1.0f;
        this.scroll = 0.0f;
        this.leftMouseDown = false;
        this.lastGrabberX = 0;
        this.lastGrabberY = 0;
        this.grabbed = false;
        this.grabbedAtX = 0;
        this.grabbedAtY = 0;
        this.grabbedAtScroll = 0.0f;
        this.scrollListeners = new ArrayList<Consumer<ScrollBar>>();
        this.direction = direction;
        this.grabberWidth = grabberWidth;
        this.grabberHeight = grabberHeight;
        this.scrollAreaStartX = scrollAreaStartX;
        this.scrollAreaStartY = scrollAreaStartY;
        this.scrollAreaEndX = scrollAreaEndX;
        this.scrollAreaEndY = scrollAreaEndY;
    }
    
    public void render() {
        int x = this.scrollAreaEndX - this.grabberWidth;
        int y = this.scrollAreaEndY - this.grabberHeight;
        if (this.direction == ScrollBarDirection.VERTICAL) {
            final int usableAreaHeight = this.scrollAreaEndY - this.scrollAreaStartY - this.grabberHeight;
            y = this.scrollAreaStartY + (int)(usableAreaHeight * this.scroll);
        }
        else {
            final int usableAreaWidth = this.scrollAreaEndX - this.scrollAreaStartX - this.grabberWidth;
            x = this.scrollAreaStartX + (int)(usableAreaWidth * this.scroll);
        }
        this.lastGrabberX = x;
        this.lastGrabberY = y;
        RenderSystem.func_179147_l();
        RenderSystem.color4f(1.0f, 1.0f, 1.0f, 1.0f);
        if (this.isGrabberHovered() || this.isGrabberGrabbed()) {
            if (this.hoverBarTexture != null) {
                Minecraft.func_71410_x().func_110434_K().func_110577_a(this.hoverBarTexture);
                AbstractGui.blit(x, y, 0.0f, 0.0f, this.grabberWidth, this.grabberHeight, (float)this.grabberWidth, (float)this.grabberHeight);
            }
            else if (this.hoverBarColor != null) {
                AbstractGui.fill(x, y, x + this.grabberWidth, y + this.grabberHeight, this.hoverBarColor.getRGB());
            }
        }
        else if (this.idleBarTexture != null) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a(this.idleBarTexture);
            AbstractGui.blit(x, y, 0.0f, 0.0f, this.grabberWidth, this.grabberHeight, (float)this.grabberWidth, (float)this.grabberHeight);
        }
        else if (this.idleBarColor != null) {
            AbstractGui.fill(x, y, x + this.grabberWidth, y + this.grabberHeight, this.idleBarColor.getRGB());
        }
        this.handleGrabberScrolling();
        ScrollBarHandler.handleScrollBar(this);
    }
    
    protected void handleGrabberScrolling() {
        if (!this.active) {
            return;
        }
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        if (this.isGrabberHovered() && MouseInput.isLeftMouseDown()) {
            if (!this.grabbed && !this.leftMouseDown) {
                this.grabbed = true;
                this.grabbedAtX = mouseX;
                this.grabbedAtY = mouseY;
                this.grabbedAtScroll = this.scroll;
            }
        }
        else if (!MouseInput.isLeftMouseDown()) {
            this.grabbed = false;
        }
        this.leftMouseDown = MouseInput.isLeftMouseDown();
        if (this.grabbed) {
            final int usableAreaWidth = this.scrollAreaEndX - this.scrollAreaStartX - this.grabberWidth;
            final int usableAreaHeight = this.scrollAreaEndY - this.scrollAreaStartY - this.grabberHeight;
            final int diffX = (int)((Math.max(mouseX, this.grabbedAtX) - (float)Math.min(mouseX, this.grabbedAtX)) * this.grabberScrollSpeed);
            final int diffY = (int)((Math.max(mouseY, this.grabbedAtY) - (float)Math.min(mouseY, this.grabbedAtY)) * this.grabberScrollSpeed);
            float scrollOffset;
            if (this.direction == ScrollBarDirection.VERTICAL) {
                scrollOffset = diffY / (float)usableAreaHeight;
                if (mouseY < this.grabbedAtY) {
                    scrollOffset = -scrollOffset;
                }
            }
            else {
                scrollOffset = diffX / (float)usableAreaWidth;
                if (mouseX < this.grabbedAtX) {
                    scrollOffset = -scrollOffset;
                }
            }
            this.setScroll(this.grabbedAtScroll + scrollOffset);
        }
    }
    
    protected void handleWheelScrolling(final MouseInput.MouseData e) {
        if (this.active && this.allowScrollWheel && this.isMouseInsideScrollArea(true) && !this.grabbed) {
            float scrollOffset = 0.1f * this.wheelScrollSpeed;
            final int i = e.deltaZ / 120;
            if (i > 0) {
                scrollOffset = -scrollOffset;
            }
            this.setScroll(this.getScroll() + scrollOffset);
        }
    }
    
    public boolean isGrabberHovered() {
        if (!this.active) {
            return false;
        }
        final int x = this.lastGrabberX;
        final int y = this.lastGrabberY;
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        return mouseX >= x && mouseX <= x + this.grabberWidth && mouseY >= y && mouseY <= y + this.grabberHeight;
    }
    
    public boolean isGrabberGrabbed() {
        return this.active && this.grabbed;
    }
    
    public boolean isMouseInsideScrollArea(final boolean ignoreGrabber) {
        if (!this.active) {
            return false;
        }
        if (!ignoreGrabber && (this.isGrabberGrabbed() || this.isGrabberHovered())) {
            return false;
        }
        final int x = this.scrollAreaStartX;
        final int y = this.scrollAreaStartY;
        final int width = this.scrollAreaEndX - this.scrollAreaStartX;
        final int height = this.scrollAreaEndY - this.scrollAreaStartY;
        final int mouseX = MouseInput.getMouseX();
        final int mouseY = MouseInput.getMouseY();
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
    
    public float getScroll() {
        return this.scroll;
    }
    
    public void setScroll(final float scroll) {
        this.setScroll(scroll, true);
    }
    
    public void setScroll(final float scroll, final boolean informScrollListeners) {
        this.scroll = Math.min(1.0f, Math.max(0.0f, scroll));
        if (informScrollListeners) {
            for (final Consumer<ScrollBar> listener : this.scrollListeners) {
                listener.accept(this);
            }
        }
    }
    
    public float getGrabberScrollSpeed() {
        return this.grabberScrollSpeed;
    }
    
    public void setGrabberScrollSpeed(final float speed) {
        this.grabberScrollSpeed = Math.max(0.0f, speed);
    }
    
    public float getWheelScrollSpeed() {
        return this.wheelScrollSpeed;
    }
    
    public void setWheelScrollSpeed(final float speed) {
        this.wheelScrollSpeed = Math.max(0.0f, speed);
    }
    
    public boolean isScrollWheelAllowed() {
        return this.allowScrollWheel;
    }
    
    public void setScrollWheelAllowed(final boolean allowed) {
        this.allowScrollWheel = allowed;
    }
    
    public ScrollBarDirection getDirection() {
        return this.direction;
    }
    
    public void registerScrollListener(final Consumer<ScrollBar> listener) {
        this.scrollListeners.add(listener);
    }
    
    static {
        LOGGER = LogManager.getLogger();
    }
    
    public enum ScrollBarDirection
    {
        HORIZONTAL, 
        VERTICAL;
    }
}
