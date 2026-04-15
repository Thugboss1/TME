// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import java.util.Iterator;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.CoreControl;
import com.mojang.realmsclient.gui.ChatFormatting;
import com.creativemd.creativecore.common.utils.type.PairList;
import net.minecraft.util.math.Vec3d;
import com.creativemd.creativecore.common.utils.type.Pair;

public class GuiComboBoxExtensionCategory<T> extends GuiScrollBox
{
    public GuiComboBoxCategory<T> comboBox;
    public Pair<String, T> selected;
    
    public GuiComboBoxExtensionCategory(final String name, final GuiComboBoxCategory<T> comboBox, final int x, final int y, final int width, final int height) {
        super(name, x, y, width, height);
        this.comboBox = comboBox;
        this.selected = comboBox.getSelected();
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
    
    public void reloadControls() {
        this.controls.clear();
        int index = 0;
        int height = 0;
        for (final Pair<String, PairList<String, T>> category : this.comboBox.elements) {
            if (category.key != null && !category.key.isEmpty()) {
                this.controls.add(new GuiLabel(category.key, ChatFormatting.UNDERLINE + "" + ChatFormatting.ITALIC + CoreControl.translate(category.key), 0, height));
                height += 15;
            }
            for (final Pair<String, T> pair : category.value) {
                int color = 14737632;
                if (pair == this.selected) {
                    color = 16777000;
                }
                final int itemIndex = index;
                final GuiClickableLabel label = new GuiClickableLabel((String)pair.key, CoreControl.translate(pair.key), 0, height, this.width - this.scrollbarWidth - 2 - this.getContentOffset() * 2, 8, color) {
                    @Override
                    public int getColor() {
                        if (this.isMouseOver() && this.color != 16777000) {
                            return ColorUtils.RGBAToInt(new Color(255, 255, 100));
                        }
                        return this.color;
                    }
                    
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        GuiComboBoxExtensionCategory.this.onSelectionChange(itemIndex);
                    }
                };
                this.controls.add(label);
                ++index;
                height += 15;
            }
        }
        this.refreshControls();
    }
    
    public void onSelectionChange(final int index) {
        if (index != -1) {
            this.comboBox.select(index);
        }
        this.comboBox.closeBox();
    }
    
    @Override
    public boolean canOverlap() {
        return true;
    }
}
