// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import org.lwjgl.input.Mouse;

public abstract class GuiButtonHold extends GuiButton
{
    public static final int toWait = 500;
    public long wait;
    
    public GuiButtonHold(final String caption, final int x, final int y) {
        super(caption, x, y);
        this.wait = 0L;
    }
    
    public GuiButtonHold(final String caption, final int x, final int y, final int width) {
        super(caption, caption, x, y, width);
        this.wait = 0L;
    }
    
    public GuiButtonHold(final String name, final String caption, final int x, final int y, final int width) {
        super(name, caption, x, y, width);
        this.wait = 0L;
    }
    
    public GuiButtonHold(final String name, final String caption, final int x, final int y, final int width, final int height) {
        super(name, caption, x, y, width, height);
        this.wait = 0L;
    }
    
    public GuiButtonHold(final String caption, final int x, final int y, final int width, final int height) {
        super(caption, caption, x, y, width, height);
        this.wait = 0L;
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        this.wait = System.currentTimeMillis();
        return super.mousePressed(x, y, button);
    }
    
    @Override
    public void mouseMove(final int x, final int y, final int button) {
        if (this.isMouseOver(x, y) && this.wait > 0L) {
            if (Mouse.isButtonDown(button)) {
                if (System.currentTimeMillis() - this.wait >= 500L) {
                    this.onClicked(x, y, button);
                }
            }
            else {
                this.wait = 0L;
            }
        }
        else {
            this.wait = 0L;
        }
    }
}
