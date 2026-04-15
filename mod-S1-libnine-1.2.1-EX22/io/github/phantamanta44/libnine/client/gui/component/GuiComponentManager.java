// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component;

import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.client.gui.GuiScreen;

public class GuiComponentManager
{
    private final GuiScreen gui;
    private final ArrayList<ComponentState> comps;
    
    public GuiComponentManager(final GuiScreen gui) {
        this.gui = gui;
        this.comps = new ArrayList<ComponentState>();
    }
    
    public void register(final GuiComponent comp) {
        comp.setGui(this.gui);
        this.comps.add(new ComponentState(comp));
    }
    
    public void draw(final float partialTicks, final int mX, final int mY) {
        this.comps.forEach(c -> c.drawAndUpdate(partialTicks, mX, mY));
        this.comps.forEach(c -> c.drawTooltip(partialTicks, mX, mY));
    }
    
    public boolean handleMouseClick(final int mX, final int mY, final int button) {
        boolean passThrough = true;
        for (final ComponentState comp : this.comps) {
            if (comp.handleMouseClick(mX, mY, button)) {
                passThrough = false;
            }
        }
        return passThrough;
    }
    
    public boolean handleMouseDrag(final int mX, final int mY, final int button, final long dragTime) {
        boolean passThrough = true;
        for (final ComponentState comp : this.comps) {
            if (comp.handleMouseDrag(mX, mY, button, dragTime)) {
                passThrough = false;
            }
        }
        return passThrough;
    }
    
    public boolean handleKeyTyped(final char typed, final int keyCode) {
        boolean passThrough = true;
        for (final ComponentState comp : this.comps) {
            if (comp.handleKeyTyped(typed, keyCode)) {
                passThrough = false;
            }
        }
        return passThrough;
    }
    
    private static class ComponentState
    {
        private final GuiComponent comp;
        private boolean mouseOver;
        
        ComponentState(final GuiComponent comp) {
            this.comp = comp;
            this.mouseOver = false;
        }
        
        void drawAndUpdate(final float partialTicks, final int mX, final int mY) {
            this.mouseOver = this.comp.isMouseOver(mX, mY);
            this.comp.render(partialTicks, mX, mY, this.mouseOver);
        }
        
        void drawTooltip(final float partialTicks, final int mX, final int mY) {
            if (this.mouseOver) {
                this.comp.renderTooltip(partialTicks, mX, mY);
            }
        }
        
        boolean handleMouseClick(final int mX, final int mY, final int button) {
            return this.comp.onClick(mX, mY, button, this.mouseOver);
        }
        
        boolean handleMouseDrag(final int mX, final int mY, final int button, final long dragTime) {
            return this.comp.onDrag(mX, mY, button, dragTime, this.mouseOver);
        }
        
        boolean handleKeyTyped(final char typed, final int keyCode) {
            return this.comp.onKeyPress(keyCode, typed);
        }
    }
}
