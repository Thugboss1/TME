// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.gui;

import java.util.Iterator;
import ic2.core.gui.GuiElement;
import net.minecraft.client.renderer.GlStateManager;
import ic2.core.gui.dynamic.DynamicContainer;
import ic2.core.gui.dynamic.GuiParser;
import net.minecraft.entity.player.EntityPlayer;
import ic2.core.gui.dynamic.DynamicGui;
import net.minecraft.inventory.IInventory;
import ic2.core.ContainerBase;

public class BackgroundlessDynamicGUI<T extends ContainerBase<? extends IInventory>> extends DynamicGui<T>
{
    public static <T extends IInventory> DynamicGui<ContainerBase<T>> create(final T base, final EntityPlayer player, final GuiParser.GuiNode guiNode) {
        return new BackgroundlessDynamicGUI<ContainerBase<T>>(player, (ContainerBase<T>)DynamicContainer.create((IInventory)base, player, guiNode), guiNode);
    }
    
    protected BackgroundlessDynamicGUI(final EntityPlayer player, final T container, final GuiParser.GuiNode guiNode) {
        super(player, (ContainerBase)container, guiNode);
    }
    
    protected final void func_146976_a(final float partialTicks, int mouseX, int mouseY) {
        mouseX -= this.field_147003_i;
        mouseY -= this.field_147009_r;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (final GuiElement<?> element : this.elements) {
            if (element.isEnabled()) {
                this.drawElement(element, mouseX, mouseY);
            }
        }
    }
    
    protected void drawElement(final GuiElement<?> element, final int mouseX, final int mouseY) {
        element.drawBackground(mouseX, mouseY);
    }
    
    public int getLeft() {
        return this.field_147003_i;
    }
    
    public int getTop() {
        return this.field_147009_r;
    }
}
