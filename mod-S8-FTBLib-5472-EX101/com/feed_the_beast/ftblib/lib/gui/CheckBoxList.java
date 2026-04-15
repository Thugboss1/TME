// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.ArrayList;
import java.util.List;

public class CheckBoxList extends Button
{
    public final boolean radioButtons;
    private final List<CheckBoxEntry> entries;
    
    public CheckBoxList(final GuiBase gui, final boolean radiobutton) {
        super(gui);
        this.setSize(10, 2);
        this.radioButtons = radiobutton;
        this.entries = new ArrayList<CheckBoxEntry>();
    }
    
    public int getValueCount() {
        return 2;
    }
    
    @Override
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    public void drawCheckboxBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        theme.drawCheckboxBackground(x, y, w, h, this.radioButtons);
    }
    
    public void getCheckboxIcon(final Theme theme, final int x, final int y, final int w, final int h, final int index, final int value) {
        theme.drawCheckbox(x, y, w, h, WidgetType.mouseOver(this.isMouseOver()), value != 0, this.radioButtons);
    }
    
    public void addBox(final CheckBoxEntry checkBox) {
        checkBox.checkBoxList = this;
        this.entries.add(checkBox);
        this.setWidth(Math.max(this.width, this.getGui().getTheme().getStringWidth(checkBox.name)));
        this.setHeight(this.height + 11);
    }
    
    public CheckBoxEntry addBox(final String name) {
        final CheckBoxEntry entry = new CheckBoxEntry(name);
        this.addBox(entry);
        return entry;
    }
    
    @Override
    public void onClicked(final MouseButton button) {
        final int y = this.getMouseY() - this.getY();
        if (y % 11 == 10) {
            return;
        }
        final int i = y / 11;
        if (i >= 0 && i < this.entries.size()) {
            this.entries.get(i).onClicked(button, i);
        }
    }
    
    @Override
    public void addMouseOverText(final List<String> list) {
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        this.drawBackground(theme, x, y, w, h);
        for (int i = 0; i < this.entries.size(); ++i) {
            final CheckBoxEntry entry = this.entries.get(i);
            final int ey = y + i * 11 + 1;
            this.drawCheckboxBackground(theme, x, ey, 10, 10);
            this.getCheckboxIcon(theme, x + 1, ey + 1, 8, 8, i, entry.value);
            theme.drawString(entry.name, x + 12, ey + 1);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }
    
    public static class CheckBoxEntry
    {
        public String name;
        public int value;
        private CheckBoxList checkBoxList;
        
        public CheckBoxEntry(final String n) {
            this.value = 0;
            this.name = n;
        }
        
        public void onClicked(final MouseButton button, final int index) {
            this.select((this.value + 1) % this.checkBoxList.getValueCount());
            GuiHelper.playClickSound();
        }
        
        public void addMouseOverText(final List<String> list) {
        }
        
        public CheckBoxEntry select(final int v) {
            if (this.checkBoxList.radioButtons) {
                if (v <= 0) {
                    return this;
                }
                for (final CheckBoxEntry entry : this.checkBoxList.entries) {
                    final boolean old1 = entry.value > 0;
                    entry.value = 0;
                    if (old1) {
                        entry.onValueChanged();
                    }
                }
            }
            final int old2 = this.value;
            this.value = v;
            if (old2 != this.value) {
                this.onValueChanged();
            }
            return this;
        }
        
        public void onValueChanged() {
        }
    }
}
