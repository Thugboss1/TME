// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.timeline;

import java.util.ArrayList;
import java.util.List;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.GuiControl;

public class KeyControl<T> extends GuiControl implements Comparable<KeyControl>
{
    public TimelineChannel channel;
    public boolean modifiable;
    public int tick;
    public boolean selected;
    public T value;
    
    public KeyControl(final TimelineChannel channel, final int index, final int tick, final T value) {
        super("" + index + ".", 0, 0, 0, 0);
        this.modifiable = true;
        this.selected = false;
        this.channel = channel;
        this.rotation = 45.0f;
        this.tick = tick;
        this.value = value;
    }
    
    @Override
    public DisplayStyle getBorderDisplay(final DisplayStyle display) {
        if (!this.modifiable) {
            if (this.selected) {
                return new ColoredDisplayStyle(140, 140, 40);
            }
            return new ColoredDisplayStyle(200, 200, 100);
        }
        else {
            if (this.selected) {
                return new ColoredDisplayStyle(40, 40, 140);
            }
            if (this.isMouseOver()) {
                return new ColoredDisplayStyle(20, 20, 20);
            }
            return super.getBorderDisplay(display);
        }
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
    }
    
    @Override
    public boolean mousePressed(final int x, final int y, final int button) {
        return true;
    }
    
    @Override
    public List<String> getTooltip() {
        final List<String> tooltip = new ArrayList<String>();
        tooltip.add("" + this.value);
        return tooltip;
    }
    
    public void removeKey() {
        this.channel.removeKey(this);
        this.getParent().removeControl(this);
    }
    
    @Override
    public int compareTo(final KeyControl o) {
        return Integer.compare(this.tick, o.tick);
    }
}
