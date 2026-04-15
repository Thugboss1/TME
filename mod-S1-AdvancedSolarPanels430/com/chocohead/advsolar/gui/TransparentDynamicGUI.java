// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.gui;

import net.minecraft.client.renderer.GlStateManager;
import ic2.core.gui.Image;
import ic2.core.gui.GuiElement;
import ic2.core.gui.dynamic.DynamicContainer;
import ic2.core.gui.dynamic.DynamicGui;
import ic2.core.gui.dynamic.GuiParser;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import ic2.core.ContainerBase;

public class TransparentDynamicGUI<T extends ContainerBase<? extends IInventory>> extends BackgroundlessDynamicGUI<T>
{
    public static <T extends IInventory> DynamicGui<ContainerBase<T>> create(final T base, final EntityPlayer player, final GuiParser.GuiNode guiNode) {
        return new TransparentDynamicGUI<ContainerBase<T>>(player, (ContainerBase<T>)DynamicContainer.create((IInventory)base, player, guiNode), guiNode);
    }
    
    protected TransparentDynamicGUI(final EntityPlayer player, final T container, final GuiParser.GuiNode guiNode) {
        super(player, container, guiNode);
    }
    
    @Override
    protected void drawElement(final GuiElement<?> element, final int mouseX, final int mouseY) {
        final boolean image;
        if (image = (element instanceof Image)) {
            GlStateManager.func_179147_l();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        }
        super.drawElement(element, mouseX, mouseY);
        if (image) {
            GlStateManager.func_179084_k();
        }
    }
}
