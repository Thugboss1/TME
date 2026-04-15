// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import net.minecraft.util.math.Vec3d;
import java.util.List;

public class GuiComboBoxExtension extends GuiListBox
{
    public GuiComboBox comboBox;
    
    public GuiComboBoxExtension(final String name, final GuiComboBox comboBox, final int x, final int y, final int width, final int height, final List<String> lines) {
        super(name, x, y, width, height, lines);
        this.comboBox = comboBox;
        this.selected = comboBox.index;
        this.reloadControls();
    }
    
    @Override
    public Vec3d getCenterOffset() {
        return new Vec3d((double)(this.width / 2), (double)(-this.comboBox.height / 2), 0.0);
    }
    
    @Override
    public void onLoseFocus() {
        if (!this.comboBox.isMouseOver() && !this.isMouseOver()) {
            this.comboBox.closeBox();
        }
    }
    
    @Override
    public void onSelectionChange() {
        if (this.selected != -1 && this.selected < this.lines.size()) {
            this.comboBox.caption = this.lines.get(this.selected);
            this.comboBox.index = this.selected;
            this.comboBox.raiseEvent(new GuiControlChangedEvent(this.comboBox));
        }
        this.comboBox.closeBox();
    }
    
    @Override
    public boolean canOverlap() {
        return true;
    }
}
