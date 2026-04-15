// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.GuiControl;
import java.util.ArrayList;
import java.util.List;

public class GuiListBox extends GuiScrollBox
{
    protected List<String> lines;
    public int selected;
    
    public GuiListBox(final String name, final int x, final int y, final int width, final int height, final List<String> lines) {
        super(name, x, y, width, height);
        this.lines = new ArrayList<String>();
        this.selected = -1;
        this.lines = lines;
        this.reloadControls();
    }
    
    public String getSelected() {
        if (this.selected != -1) {
            return this.get(this.selected);
        }
        return "";
    }
    
    public void clear() {
        this.lines.clear();
        this.selected = -1;
        this.maxScroll = 0;
        this.scrolled.setStart(0.0);
        this.reloadControls();
    }
    
    public int size() {
        return this.lines.size();
    }
    
    public String get(final int id) {
        return this.lines.get(id);
    }
    
    public void add(final String input) {
        this.lines.add(input);
        this.reloadControls();
    }
    
    public void remove(final int id) {
        this.lines.remove(id);
        this.reloadControls();
    }
    
    public void onLineClicked(final GuiControl control) {
        final int index = this.controls.indexOf(control);
        if (index != -1) {
            if (this.selected != -1 && this.selected < this.controls.size()) {
                this.controls.get(this.selected).color = 14737632;
            }
            this.selected = index;
            this.controls.get(this.selected).color = 16777000;
            this.onSelectionChange();
        }
    }
    
    public void reloadControls() {
        this.controls.clear();
        for (int i = 0; i < this.lines.size(); ++i) {
            int color = 14737632;
            if (i == this.selected) {
                color = 16777000;
            }
            final GuiClickableLabel label = new GuiClickableLabel((String)this.lines.get(i), 0, i * 15, this.width - this.scrollbarWidth - 2 - this.getContentOffset() * 2, 8, color) {
                @Override
                public int getColor() {
                    if (this.isMouseOver() && this.color != 16777000) {
                        return ColorUtils.RGBAToInt(new Color(255, 255, 100));
                    }
                    return this.color;
                }
                
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    GuiListBox.this.onLineClicked(this);
                }
            };
            this.controls.add(label);
        }
        this.refreshControls();
    }
    
    public void onSelectionChange() {
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
}
