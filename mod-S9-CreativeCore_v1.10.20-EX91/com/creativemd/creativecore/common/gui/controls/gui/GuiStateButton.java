// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;

public class GuiStateButton extends GuiButton
{
    public String[] states;
    
    public GuiStateButton(final String name, final String caption, final int x, final int y, final int width, final int height, final String... states) {
        super(name, x, y, width, height);
        this.caption = caption;
        this.states = states;
    }
    
    public GuiStateButton(final String name, final int index, final int x, final int y, final int width, final int height, final String... states) {
        this(name, states[index], x, y, width, height, states);
    }
    
    public GuiStateButton(final String name, final String caption, final int x, final int y, final int width, final String... states) {
        this(name, caption, x, y, width, 14, states);
    }
    
    public GuiStateButton(final String name, final int index, final int x, final int y, final int width, final String... states) {
        this(name, states[index], x, y, width, 14, states);
    }
    
    public GuiStateButton(final String name, final String caption, final int x, final int y, final String... states) {
        this(name, caption, x, y, GuiRenderHelper.instance.getStringWidth(caption), states);
    }
    
    public GuiStateButton(final String name, final int index, final int x, final int y, final String... states) {
        this(name, states[index], x, y, GuiRenderHelper.instance.getStringWidth(states[index]), states);
    }
    
    public void setState(final int index) {
        this.caption = this.states[index];
    }
    
    public int getState() {
        for (int i = 0; i < this.states.length; ++i) {
            if (this.states[i].equals(this.caption)) {
                return i;
            }
        }
        return -1;
    }
    
    public void previousState() {
        int state = this.getState();
        if (--state < 0) {
            state = this.states.length - 1;
        }
        if (state >= this.states.length) {
            state = 0;
        }
        this.setState(state);
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public void nextState() {
        int state = this.getState();
        if (++state < 0) {
            state = this.states.length - 1;
        }
        if (state >= this.states.length) {
            state = 0;
        }
        this.setState(state);
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    @Override
    public void onClicked(final int x, final int y, final int button) {
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        if (super.mousePressed(posX, posY, button)) {
            if (button == 1) {
                this.previousState();
            }
            else {
                this.nextState();
            }
            return true;
        }
        return false;
    }
}
