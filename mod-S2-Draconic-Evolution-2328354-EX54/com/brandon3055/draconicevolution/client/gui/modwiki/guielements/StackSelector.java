// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.guielements;

import java.io.IOException;
import java.util.Iterator;
import com.brandon3055.brandonscore.lib.StackReference;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.gui.modulargui_old.IModularGui;
import com.brandon3055.brandonscore.client.gui.modulargui_old.modularelements.MGuiStackIcon;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.lib.IMGuiListener;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;

public class StackSelector extends MGuiElementBase
{
    public IMGuiListener listener;
    private List<MGuiStackIcon> selection;
    
    public StackSelector(final IModularGui modularGui, final int xPos, final int yPos, final int xSize, final int ySize) {
        super(modularGui, xPos, yPos, xSize, ySize);
        this.selection = new ArrayList<MGuiStackIcon>();
    }
    
    public void renderBackgroundLayer(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        this.drawBorderedRect((double)this.xPos, (double)this.yPos, (double)this.xSize, (double)this.ySize, 1.0, -9408400, -16777216);
        super.renderBackgroundLayer(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public void setListener(final IMGuiListener listener) {
        this.listener = listener;
    }
    
    public void setStacks(final List<ItemStack> stacks) {
        this.toRemove.addAll(this.selection);
        final int cols = (int)Math.floor(this.xSize / 19.0);
        int index = 0;
        for (final ItemStack stack : stacks) {
            if (!stack.func_190926_b()) {
                final int x = index % cols;
                final int y = index / cols;
                final MGuiStackIcon stackIcon = new MGuiStackIcon(this.modularGui, this.xPos + 2 + x * 19, this.yPos + 2 + y * 19, 18, 18, new StackReference(stack));
                this.addChild((MGuiElementBase)stackIcon);
                this.selection.add(stackIcon);
                ++index;
            }
        }
    }
    
    public boolean mouseClicked(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        for (final MGuiElementBase element : this.childElements) {
            if (element.isMouseOver(mouseX, mouseY)) {
                if (this.selection.contains(element)) {
                    if (this.listener != null) {
                        this.listener.onMGuiEvent("SELECTOR_PICK", element);
                    }
                    return true;
                }
                if (element.isEnabled() && element.mouseClicked(mouseX, mouseY, mouseButton)) {
                    return true;
                }
                continue;
            }
        }
        return this.isMouseOver(mouseX, mouseY);
    }
}
