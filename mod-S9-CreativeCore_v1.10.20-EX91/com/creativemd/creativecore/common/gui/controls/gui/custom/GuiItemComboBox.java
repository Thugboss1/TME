// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.custom;

import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import com.creativemd.creativecore.client.avatar.Avatar;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAvatarLabel;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBoxExtension;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.creativemd.creativecore.common.gui.controls.gui.GuiComboBox;

public class GuiItemComboBox extends GuiComboBox
{
    public List<ItemStack> stacks;
    
    public GuiItemComboBox(final String name, final int x, final int y, final int width, final List<String> lines, final List<ItemStack> stacks) {
        super(name, x, y, width, lines);
        this.stacks = stacks;
    }
    
    @Override
    protected GuiComboBoxExtension createBox() {
        return new GuiItemComboBoxExtension(this.name + "extension", this, this.posX, this.posY + this.height, this.width - this.getContentOffset() * 2, 100, this.lines, this.stacks);
    }
    
    public static class GuiItemComboBoxExtension extends GuiComboBoxExtension
    {
        public List<ItemStack> stacks;
        
        public GuiItemComboBoxExtension(final String name, final GuiItemComboBox comboBox, final int x, final int y, final int width, final int height, final List<String> lines, final List<ItemStack> stacks) {
            super(name, comboBox, x, y, width, height, lines);
            this.stacks = stacks;
            this.reloadControls();
        }
        
        @Override
        public void reloadControls() {
            this.controls.clear();
            if (this.stacks != null && this.stacks.size() == this.lines.size()) {
                for (int i = 0; i < this.lines.size(); ++i) {
                    int color = 14737632;
                    if (i == this.selected) {
                        color = 16777000;
                    }
                    final int index = i;
                    final GuiAvatarLabel label = new GuiAvatarLabel((String)this.lines.get(i), (String)this.lines.get(i), 3, 1 + i * 20, color, new AvatarItemStack(this.stacks.get(i)), false) {
                        @Override
                        public void onClicked(final int x, final int y, final int button) {
                            GuiItemComboBoxExtension.this.selected = index;
                            GuiItemComboBoxExtension.this.onSelectionChange();
                        }
                        
                        @Override
                        public int getColor() {
                            if (GuiItemComboBoxExtension.this.selected == index || !this.isMouseOver()) {
                                return this.color;
                            }
                            return ColorUtils.RGBAToInt(255, 255, 100, 255);
                        }
                    };
                    label.width = this.width - 10;
                    label.height = 20;
                    this.controls.add(label);
                }
            }
            this.refreshControls();
        }
    }
}
