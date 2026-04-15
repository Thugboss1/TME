// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.premade;

import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.gui.controls.gui.GuiButton;
import com.creativemd.creativecore.common.gui.controls.gui.GuiLabel;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.container.SubGui;

public class SubGuiDialog extends SubGui
{
    public String[] buttons;
    public String[] lines;
    
    public SubGuiDialog(final String[] lines, final String[] buttons) {
        super("dialog", Math.max(GuiRenderHelper.instance.getStringWidth(lines) + 20, buttons.length * 30 + 20), lines.length * 20 + 40);
        this.lines = lines;
        this.buttons = buttons;
    }
    
    @Override
    public void createControls() {
        int height = 5;
        for (int i = 0; i < this.lines.length; ++i) {
            this.controls.add(new GuiLabel(this.lines[i], 0, height, this.width - this.getContentOffset() * 2, GuiRenderHelper.instance.getFontHeight(), -1));
            height += 20;
        }
        int buttonWidth = 0;
        final GuiButton[] createdButtons = new GuiButton[this.buttons.length];
        for (int j = 0; j < this.buttons.length; ++j) {
            final GuiButton button = new GuiButton(this.buttons[j], 0, height + 5) {
                @Override
                public void onClicked(final int x, final int y, final int button) {
                    final NBTTagCompound nbt = new NBTTagCompound();
                    nbt.func_74778_a("clicked", this.caption);
                    SubGuiDialog.this.closeLayer(nbt);
                }
            };
            buttonWidth += button.width + 2;
            createdButtons[j] = button;
            this.controls.add(button);
        }
        int x = this.width / 2 - buttonWidth / 2 + 1;
        for (int k = 0; k < createdButtons.length; ++k) {
            createdButtons[k].posX = x;
            x += createdButtons[k].width + 2;
        }
    }
    
    public void saveData(final NBTTagCompound nbt) {
        nbt.func_74757_a("dialog", true);
        nbt.func_74778_a("text", String.join("\n", (CharSequence[])this.lines));
        nbt.func_74768_a("count", this.buttons.length);
        for (int i = 0; i < this.buttons.length; ++i) {
            nbt.func_74778_a("b" + i, this.buttons[i]);
        }
    }
    
    @Override
    public void closeLayer(final NBTTagCompound nbt, final boolean isPacket) {
        this.saveData(nbt);
        super.closeLayer(nbt, isPacket);
    }
}
