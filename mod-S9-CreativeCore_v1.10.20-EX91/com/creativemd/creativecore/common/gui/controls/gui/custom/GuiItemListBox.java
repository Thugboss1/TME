// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui.custom;

import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.client.avatar.Avatar;
import com.creativemd.creativecore.common.gui.controls.gui.GuiAvatarLabel;
import com.creativemd.creativecore.client.avatar.AvatarItemStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import com.creativemd.creativecore.common.gui.controls.gui.GuiListBox;

public class GuiItemListBox extends GuiListBox
{
    public List<ItemStack> stacks;
    public boolean centered;
    
    public GuiItemListBox(final String name, final int x, final int y, final int width, final int height, final List<ItemStack> stacks, final List<String> lines, final boolean centered) {
        super(name, x, y, width, height, lines);
        this.stacks = stacks;
        this.centered = centered;
        this.reloadControls();
    }
    
    public GuiItemListBox(final String name, final int x, final int y, final int width, final int height, final List<ItemStack> stacks, final List<String> lines) {
        this(name, x, y, width, height, stacks, lines, true);
    }
    
    @Override
    public void clear() {
        this.stacks.clear();
        super.clear();
        this.reloadControls();
    }
    
    public void add(final String input, final ItemStack stack) {
        this.stacks.add(stack);
        this.lines.add(input);
        this.reloadControls();
    }
    
    public ItemStack getSelectedStack() {
        if (this.selected >= 0 && this.selected < this.stacks.size()) {
            return this.stacks.get(this.selected);
        }
        return null;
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
                final GuiAvatarLabel label = new GuiAvatarLabel((String)this.lines.get(i), 3, 1 + i * 20, color, new AvatarItemStack(this.stacks.get(i))) {
                    @Override
                    public void onClicked(final int x, final int y, final int button) {
                        if (GuiItemListBox.this.selected != -1 && GuiItemListBox.this.selected < GuiItemListBox.this.controls.size()) {
                            GuiItemListBox.this.controls.get(GuiItemListBox.this.selected).color = 14737632;
                        }
                        GuiItemListBox.this.selected = index;
                        GuiItemListBox.this.controls.get(GuiItemListBox.this.selected).color = 16777000;
                        GuiItemListBox.this.onSelectionChange();
                    }
                };
                if (this.centered) {
                    label.width = this.width - 20;
                }
                label.height = 20;
                this.controls.add(label);
            }
        }
        this.refreshControls();
    }
}
