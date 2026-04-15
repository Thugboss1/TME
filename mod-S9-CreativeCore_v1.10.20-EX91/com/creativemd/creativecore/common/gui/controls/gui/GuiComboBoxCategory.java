// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.GuiControl;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import com.creativemd.creativecore.common.gui.CoreControl;
import java.util.Iterator;
import com.creativemd.creativecore.common.utils.type.Pair;
import com.creativemd.creativecore.common.utils.type.PairList;

public class GuiComboBoxCategory<T> extends GuiLabel
{
    public GuiComboBoxExtensionCategory<T> extension;
    public PairList<String, PairList<String, T>> elements;
    public int index;
    
    public GuiComboBoxCategory(final String name, final int x, final int y, final int width, final PairList<String, PairList<String, T>> elements) {
        super(name, x, y, width, 14, -1);
        this.elements = elements;
        if (!this.select(0)) {
            this.caption = "";
            this.index = -1;
        }
    }
    
    public Pair<String, T> getSelected() {
        if (this.index == -1) {
            return null;
        }
        int currentIndex = 0;
        for (final Pair<String, PairList<String, T>> pair : this.elements) {
            if (this.index < currentIndex + pair.value.size()) {
                return (Pair)pair.value.get(this.index - currentIndex);
            }
            currentIndex += pair.value.size();
        }
        return null;
    }
    
    public boolean select(final int index) {
        int currentIndex = 0;
        if (index == -1) {
            return false;
        }
        for (final Pair<String, PairList<String, T>> pair : this.elements) {
            if (index < currentIndex + pair.value.size()) {
                this.caption = CoreControl.translate((String)pair.value.get(index - currentIndex).key);
                this.index = index;
                this.raiseEvent(new GuiControlChangedEvent(this));
                return true;
            }
            currentIndex += pair.value.size();
        }
        return false;
    }
    
    @Override
    public boolean hasBorder() {
        return true;
    }
    
    @Override
    public boolean hasBackground() {
        return true;
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        if (this.extension == null) {
            this.openBox();
        }
        else {
            this.closeBox();
        }
        GuiControl.playSound(SoundEvents.field_187909_gi);
        return true;
    }
    
    public void openBox() {
        this.extension = this.createBox();
        this.getGui().controls.add(this.extension);
        this.extension.parent = this.getGui();
        this.extension.moveControlToTop();
        this.extension.onOpened();
        this.getGui().refreshControls();
        this.extension.rotation = this.rotation;
        this.extension.posX = this.getPixelOffsetX() - this.getGui().getPixelOffsetX() - this.getContentOffset();
        this.extension.posY = this.getPixelOffsetY() - this.getGui().getPixelOffsetY() - this.getContentOffset() + this.height;
        if (this.extension.posY + this.extension.height > this.getParent().height && this.posY >= this.extension.height) {
            final GuiComboBoxExtensionCategory<T> extension = this.extension;
            extension.posY -= this.height + this.extension.height;
        }
    }
    
    protected GuiComboBoxExtensionCategory<T> createBox() {
        return new GuiComboBoxExtensionCategory<T>(this.name + "extension", this, this.posX, this.posY + this.height, this.width - this.getContentOffset() * 2, 100);
    }
    
    public void closeBox() {
        if (this.extension != null) {
            this.getGui().controls.remove(this.extension);
            this.extension = null;
        }
    }
}
