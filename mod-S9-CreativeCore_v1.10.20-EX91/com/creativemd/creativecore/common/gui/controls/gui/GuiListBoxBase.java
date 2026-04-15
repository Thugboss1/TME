// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.Iterator;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import java.util.ArrayList;
import java.util.List;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiListBoxBase<T extends GuiControl> extends GuiScrollBox
{
    protected List<T> content;
    protected List<GuiButtonRemove> removeButtons;
    public final boolean modifiable;
    public int space;
    
    public GuiListBoxBase(final String name, final int x, final int y, final int width, final int height, final boolean modifiable, final List<T> entries) {
        super(name, x, y, width, height);
        this.space = 2;
        this.content = entries;
        this.modifiable = modifiable;
        if (modifiable) {
            this.removeButtons = new ArrayList<GuiButtonRemove>();
        }
        for (int i = 0; i < entries.size(); ++i) {
            this.addControl(entries.get(i));
            if (modifiable) {
                final GuiButtonRemove button = new GuiButtonRemove(i);
                this.addControl(button);
                this.removeButtons.add(button);
            }
        }
        this.reloadPositions();
    }
    
    public void reloadPositions() {
        int y = this.space / 2;
        for (int i = 0; i < this.content.size(); ++i) {
            final GuiControl control = this.content.get(i);
            if (this.modifiable) {
                final GuiButtonRemove button = this.removeButtons.get(i);
                button.index = i;
                button.posY = y + 3;
            }
            control.posY = y;
            y += control.height + this.space;
        }
    }
    
    public void remove(final int index) {
        this.removeControl(this.content.get(index));
        this.content.remove(index);
        if (this.modifiable) {
            this.removeControl(this.removeButtons.get(index));
            this.removeButtons.remove(index);
        }
        this.reloadPositions();
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public void clear() {
        for (int i = 0; i < this.content.size(); ++i) {
            this.removeControl(this.content.get(i));
            if (this.modifiable) {
                this.removeControl(this.removeButtons.get(i));
            }
        }
        this.content.clear();
        if (this.modifiable) {
            this.removeButtons.clear();
        }
    }
    
    public void addAll(final List<T> entries) {
        for (final T entry : entries) {
            this.content.add(entry);
            this.addControl(entry);
            if (this.modifiable) {
                final GuiButtonRemove button = new GuiButtonRemove(this.content.size() - 1);
                this.addControl(button);
                this.removeButtons.add(button);
            }
        }
        this.reloadPositions();
    }
    
    public void add(final T entry) {
        this.content.add(entry);
        this.addControl(entry);
        if (this.modifiable) {
            final GuiButtonRemove button = new GuiButtonRemove(this.content.size() - 1);
            this.addControl(button);
            this.removeButtons.add(button);
        }
        if (this.content.size() == 1) {
            this.reloadPositions();
        }
        else {
            final GuiControl before = this.content.get(this.content.size() - 2);
            entry.posY = before.posY + before.height + this.space;
            if (this.modifiable) {
                this.removeButtons.get(this.removeButtons.size() - 1).posY = before.posY + before.height + this.space + 3;
            }
        }
        this.raiseEvent(new GuiControlChangedEvent(this));
    }
    
    public boolean isEmpty() {
        return this.content.isEmpty();
    }
    
    public int size() {
        return this.content.size();
    }
    
    public T get(final int index) {
        return this.content.get(index);
    }
    
    public class GuiButtonRemove extends GuiButton
    {
        public int index;
        
        public GuiButtonRemove(final int index) {
            super("x", GuiListBoxBase.this.width - 25, 0, 8, 8);
            this.index = index;
        }
        
        @Override
        public void onClicked(final int x, final int y, final int button) {
            GuiListBoxBase.this.remove(this.index);
        }
    }
}
